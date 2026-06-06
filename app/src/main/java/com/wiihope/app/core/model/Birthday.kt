package com.cumplewii.app.core.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentSnapshot
import java.text.Normalizer
import java.time.LocalDate
import java.time.MonthDay
import java.time.temporal.ChronoUnit

data class Birthday(
    val id: String = "",
    val ownerUid: String = "",
    val userId: String = "",
    val usuario: String = "",
    val email: String = "",
    val nombre: String = "",
    val iniciales: String = "",
    val relacion: String = "amigo",
    val dia: Int = 1,
    val mes: Int = 1,
    val anio: Int? = null,
    val telefono: String = "",
    val nota: String = "",
    val foto: String = "",
    val avatar: String = "",
    val avatarCover: String = "",
    val avatarColor: String = "#FFDA34",
    val avatarColorNombre: String = "Oro",
    val ideasRegalo: String = "",
    val pin: Boolean = false,
    val activo: Boolean = true,
    val ultimoAviso: String = "",
    val creado: Timestamp = Timestamp.now(),
    val actualizado: Timestamp = Timestamp.now(),
) {
    val fechaTexto: String get() = "${dia.toString().padStart(2, '0')}/${mes.toString().padStart(2, '0')}${anio?.let { "/$it" } ?: ""}"
    val avatarUrl: String get() = avatar.ifBlank { foto }
    val inicialesShow: String get() = iniciales.ifBlank { buildInitials(nombre) }

    fun ageOn(date: LocalDate = LocalDate.now()): Int? =
        anio?.let { birthYear ->
            var age = date.year - birthYear
            if (nextDate(date).year == date.year && MonthDay.of(mes, dia).isAfter(MonthDay.from(date))) age--
            age.coerceAtLeast(0)
        }

    fun nextDate(from: LocalDate = LocalDate.now()): LocalDate {
        val safeDay = safeDayFor(from.year)
        var next = LocalDate.of(from.year, mes, safeDay)
        if (next.isBefore(from)) {
            next = LocalDate.of(from.year + 1, mes, safeDayFor(from.year + 1))
        }
        return next
    }

    fun daysUntil(from: LocalDate = LocalDate.now()): Long = ChronoUnit.DAYS.between(from, nextDate(from))

    fun countdownText(from: LocalDate = LocalDate.now()): String = when (val days = daysUntil(from)) {
        0L -> "Hoy"
        1L -> "Manana"
        else -> "Faltan $days dias"
    }

    private fun safeDayFor(year: Int): Int =
        if (mes == 2 && dia == 29 && !java.time.Year.isLeap(year.toLong())) 28 else dia.coerceIn(1, MonthDay.of(mes.coerceIn(1, 12), 1).month.length(java.time.Year.isLeap(year.toLong())))

    fun toFirestore() = mapOf(
        "userId" to userId.ifBlank { ownerUid },
        "usuario" to usuario,
        "email" to email.lowercase().trim(),
        "nombre" to nombre.trim(),
        "iniciales" to inicialesShow,
        "relacion" to relacion.trim().ifBlank { "amigo" },
        "dia" to dia,
        "mes" to mes,
        "anio" to anio,
        "fechaTexto" to fechaTexto,
        "telefono" to telefono.trim(),
        "nota" to nota.trim(),
        "avatar" to avatarUrl.trim(),
        "avatarCover" to avatarCoverKey(),
        "avatarColor" to avatarColor,
        "avatarColorNombre" to avatarColorNombre,
        "ideasRegalo" to ideasRegalo.trim(),
        "pin" to pin,
        "activo" to activo,
        "recordatorios" to mapOf(
            "dosDiasAntes" to true,
            "mismoDia" to true,
            "horaDosDiasAntes" to "09:00",
            "horaMismoDia" to "08:00",
        ),
        "ultimoAviso" to ultimoAviso,
        "creado" to creado,
        "actualizado" to Timestamp.now(),
    )

    companion object {
        fun fromFirestore(doc: DocumentSnapshot): Birthday {
            val data = doc.data.orEmpty()
            val name = data["nombre"] as? String ?: ""
            val legacyFavorite = data["favorito"] as? Boolean ?: false
            val avatar = data["avatar"] as? String ?: data["foto"] as? String ?: ""
            val colorPair = colorForName(name)
            val colorHex = data["avatarColor"] as? String ?: colorPair.first
            val colorName = data["avatarColorNombre"] as? String ?: colorPair.second
            val cover = data["avatarCover"] as? String ?: coverFor(name, colorName)
            return Birthday(
                id = doc.id,
                ownerUid = data["ownerUid"] as? String ?: "",
                userId = data["userId"] as? String ?: data["ownerUid"] as? String ?: "",
                usuario = data["usuario"] as? String ?: "",
                email = data["email"] as? String ?: "",
                nombre = name,
                iniciales = data["iniciales"] as? String ?: buildInitials(name),
                relacion = data["relacion"] as? String ?: "amigo",
                dia = (data["dia"] as? Long)?.toInt() ?: data["dia"] as? Int ?: 1,
                mes = (data["mes"] as? Long)?.toInt() ?: data["mes"] as? Int ?: 1,
                anio = (data["anio"] as? Long)?.toInt() ?: data["anio"] as? Int,
                telefono = data["telefono"] as? String ?: "",
                nota = data["nota"] as? String ?: "",
                foto = avatar,
                avatar = avatar,
                avatarCover = cover,
                avatarColor = colorHex,
                avatarColorNombre = colorName,
                ideasRegalo = data["ideasRegalo"] as? String ?: "",
                pin = data["pin"] as? Boolean ?: legacyFavorite,
                activo = data["activo"] as? Boolean ?: true,
                ultimoAviso = data["ultimoAviso"] as? String ?: "",
                creado = data["creado"] as? Timestamp ?: Timestamp.now(),
                actualizado = data["actualizado"] as? Timestamp ?: Timestamp.now(),
            )
        }

        fun buildInitials(name: String): String =
            name.trim()
                .split(Regex("\\s+"))
                .filter { it.isNotBlank() }
                .take(2)
                .joinToString("") { it.first().uppercase() }
                .ifBlank { "CW" }

        fun colorForName(name: String): Pair<String, String> {
            val firstName = name.trim().split(Regex("\\s+")).firstOrNull().orEmpty()
            val clean = Normalizer.normalize(firstName.lowercase(), Normalizer.Form.NFD)
                .replace(Regex("\\p{Mn}+"), "")
            val last = clean.lastOrNull()
            val previous = clean.dropLast(1).lastOrNull()
            val consonants = ('a'..'z').filterNot { it in listOf('a', 'e', 'i', 'o', 'u') }.toSet()
            return when {
                last == 'a' -> "#FF5C69" to "Dulce"
                last in consonants && previous == 'a' -> "#7000FF" to "Mora"
                last == 'o' || last == 'e' -> "#0EBEFF" to "Cielo"
                last in consonants && previous == 'e' -> "#29C72E" to "Paz"
                else -> "#FFDA34" to "Oro"
            }
        }

        fun coverFor(name: String, colorName: String): String {
            val normalized = Normalizer.normalize(name.lowercase().trim(), Normalizer.Form.NFD)
                .replace(Regex("\\p{Mn}+"), "")
            val key = "${colorName.lowercase()}|$normalized"
            val idx = (kotlin.math.abs(key.hashCode()) % 2) + 1
            val suffix = idx.toString().padStart(2, '0')
            val color = when (colorName.lowercase()) {
                "dulce" -> "dulce"
                "cielo" -> "cielo"
                "paz" -> "paz"
                "mora" -> "mora"
                "futuro" -> "futuro"
                else -> "oro"
            }
            return "cover_${color}_$suffix"
        }
    }
}

private fun Birthday.avatarCoverKey(): String {
    val existing = avatarCover.trim()
    if (existing.isNotBlank()) return existing
    return Birthday.coverFor(nombre, avatarColorNombre.ifBlank { "Oro" })
}
