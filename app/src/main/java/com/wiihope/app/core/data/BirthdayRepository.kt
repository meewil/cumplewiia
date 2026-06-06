package com.cumplewii.app.core.data

import com.cumplewii.app.core.model.Birthday
import com.cumplewii.app.core.model.UserProfile
import com.google.firebase.firestore.FirebaseFirestore
import java.text.Normalizer
import kotlinx.coroutines.tasks.await

class BirthdayRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance(),
) {
    suspend fun load(profile: UserProfile): List<Birthday> {
        val byUserId = firestore.collection("cumples")
            .whereEqualTo("userId", profile.uid)
            .get()
            .await()
            .documents
            .map(Birthday::fromFirestore)

        val legacy = firestore.collection("cumples")
            .whereEqualTo("ownerUid", profile.uid)
            .get()
            .await()
            .documents
            .map(Birthday::fromFirestore)

        return (byUserId + legacy)
            .distinctBy { it.id }
            .filter { it.activo }
            .sortedWith(compareBy<Birthday> { it.daysUntil() }.thenBy { it.nombre.lowercase() })
    }

    fun prepareForSave(profile: UserProfile, birthday: Birthday): Birthday {
        val collection = firestore.collection("cumples")
        val doc = if (birthday.id.isBlank()) {
            collection.document("${birthday.nombre.documentPrefix()}_${System.currentTimeMillis()}")
        } else {
            collection.document(birthday.id)
        }
        val color = Birthday.colorForName(birthday.nombre)
        return birthday.copy(
            id = doc.id,
            ownerUid = profile.uid,
            userId = profile.uid,
            usuario = profile.usuarioLimpio,
            email = profile.email,
            iniciales = Birthday.buildInitials(birthday.nombre),
            avatarColor = birthday.avatarColor.ifBlank { color.first },
            avatarColorNombre = birthday.avatarColorNombre.ifBlank { color.second },
        )
    }

    suspend fun save(profile: UserProfile, birthday: Birthday): Birthday {
        val prepared = prepareForSave(profile, birthday)
        savePrepared(prepared)
        return prepared
    }

    suspend fun savePrepared(birthday: Birthday) {
        require(birthday.id.isNotBlank()) { "Cumple sin id" }
        firestore.collection("cumples").document(birthday.id).set(birthday.toFirestore()).await()
    }

    suspend fun delete(birthday: Birthday) {
        require(birthday.id.isNotBlank()) { "Cumple sin id" }
        firestore.collection("cumples").document(birthday.id).delete().await()
    }

    private fun String.documentPrefix(): String {
        val firstName = trim().split(Regex("\\s+")).firstOrNull().orEmpty().ifBlank { "cumple" }
        val normalized = Normalizer.normalize(firstName.lowercase(), Normalizer.Form.NFD)
            .replace(Regex("\\p{Mn}+"), "")
            .replace(Regex("[^a-z0-9]+"), "")
        return normalized.ifBlank { "cumple" }
    }
}
