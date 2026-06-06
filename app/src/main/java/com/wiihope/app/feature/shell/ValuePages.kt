package com.cumplewii.app.feature.shell

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cumplewii.app.R
import com.cumplewii.app.ui.components.GlassCard
import com.cumplewii.app.ui.components.GoldPill
import com.cumplewii.app.ui.components.WiInfoCard
import com.cumplewii.app.ui.components.WiSection
import com.cumplewii.app.ui.theme.WiCss
import com.cumplewii.app.ui.theme.WiText

private data class Benefit(
    val title: String,
    val body: String,
    val icon: ImageVector,
    val accent: Color,
)

private data class MiniFeature(
    val title: String,
    val body: String,
    val icon: ImageVector,
    val accent: Color,
)

private data class Plan(
    val name: String,
    val price: String,
    val description: String,
    val features: List<String>,
    val accent: Color,
    val featured: Boolean = false,
)

private data class Mood(val label: String, val title: String, val message: String, val accent: Color)

@Composable
internal fun BeneficiosPage() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Image(
                painter = painterResource(R.drawable.pastel),
                contentDescription = "Beneficios CumpleWii",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .clip(RoundedCornerShape(30.dp)),
                contentScale = ContentScale.Crop,
            )
        }
        item {
            GlassCard(modifier = Modifier.fillMaxWidth(), intensity = 0.80f) {
                GoldPill("Beneficios CumpleWii")
                Text(
                    "Celebra mejor, sin correr",
                    style = WiText.display.copy(color = WiCss.primary),
                    modifier = Modifier.padding(top = 10.dp),
                )
                Text(
                    "CumpleWii junta recordatorios, notas, fotos, musica, colores y detalles en una experiencia rapida, bonita y privada.",
                    style = WiText.body,
                    modifier = Modifier.padding(top = 8.dp),
                )
            }
        }
        item { WiSection("Lo que ganas", "Beneficios claros para cuidar fechas importantes con menos esfuerzo.") }
        items(benefits.size) { index -> BenefitCard(benefits[index]) }
        item { WiSection("Pequenos detalles que se sienten premium", "Funciones simples que hacen que la app parezca viva.") }
        items(miniFeatures.size) { index -> MiniFeatureCard(miniFeatures[index]) }
    }
}

@Composable
internal fun PreciosPage() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(22.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            ValueHero(
                badge = "PLANES",
                title = "Precios claros para crecer",
                body = "Empieza gratis y sube cuando quieras mas capacidad, temas premium y funciones avanzadas.",
                icon = Icons.Rounded.Star,
            )
        }
        items(plans.size) { index -> PlanCard(plans[index]) }
    }
}

@Composable
internal fun CumpleMensajesPage() {
    var selected by remember { mutableStateOf(moods.first()) }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(22.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Card(
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                border = BorderStroke(1.dp, WiCss.goldSoft.copy(alpha = 0.70f)),
            ) {
                Column(
                    Modifier
                        .background(Brush.verticalGradient(listOf(WiCss.bgSoft, WiCss.bgBase)))
                        .padding(18.dp),
                ) {
                    GoldPill("Mensajes para felicitar")
                    Text(selected.title, style = WiText.h1.copy(color = WiCss.black), modifier = Modifier.padding(top = 10.dp))
                    Text(selected.message, style = WiText.body, modifier = Modifier.padding(top = 6.dp))
                    Text("Tip: copia el mensaje y personalizalo con un detalle real.", style = WiText.tiny, modifier = Modifier.padding(top = 12.dp))
                }
            }
        }
        item { MoodRows(selected = selected, onSelect = { selected = it }) }
        item {
            GentlePrompt(
                title = "Hazlo personal",
                body = "Agrega una nota en el cumple y recordaras lo que le gusta cuando llegue el dia.",
                icon = Icons.Rounded.Favorite,
            )
        }
    }
}

@Composable
private fun ValueHero(badge: String, title: String, body: String, icon: ImageVector) {
    GlassCard(modifier = Modifier.fillMaxWidth(), intensity = 0.82f) {
        Column {
            GoldPill(badge)
            Text(title, style = WiText.display.copy(color = WiCss.black), modifier = Modifier.padding(top = 10.dp))
            Text(body, style = WiText.body, modifier = Modifier.padding(top = 6.dp))
            Row(
                modifier = Modifier.padding(top = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(Modifier.size(44.dp).clip(CircleShape).background(WiCss.gold.copy(alpha = 0.18f)), contentAlignment = Alignment.Center) {
                    Icon(icon, null, tint = WiCss.primary, modifier = Modifier.size(22.dp))
                }
                Text("Diseno premium en tonos oro y champagne.", style = WiText.small, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
private fun BenefitCard(item: Benefit) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(1.dp, WiCss.goldSoft.copy(alpha = 0.60f)),
    ) {
        Row(
            Modifier
                .background(WiCss.white.copy(alpha = 0.25f))
                .padding(16.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(Modifier.size(46.dp).clip(CircleShape).background(item.accent.copy(alpha = 0.16f)), contentAlignment = Alignment.Center) {
                Icon(item.icon, null, tint = item.accent, modifier = Modifier.size(23.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(item.title, style = WiText.h2.copy(color = WiCss.black))
                Text(item.body, style = WiText.body, modifier = Modifier.padding(top = 6.dp))
            }
        }
    }
}

@Composable
private fun MiniFeatureCard(item: MiniFeature) {
    WiInfoCard(item.title, item.body, item.icon)
}

@Composable
private fun PlanCard(plan: Plan) {
    Card(
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(1.dp, (if (plan.featured) plan.accent else WiCss.goldSoft).copy(alpha = 0.62f)),
    ) {
        Column(Modifier.background(WiCss.white.copy(alpha = if (plan.featured) 0.40f else 0.24f)).padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(plan.name, style = WiText.h1.copy(color = WiCss.black))
                    Text(plan.description, style = WiText.body, modifier = Modifier.padding(top = 4.dp))
                }
                Text(plan.price, style = WiText.h2.copy(color = plan.accent, fontWeight = FontWeight.Bold))
            }
            Spacer(Modifier.height(12.dp))
            plan.features.forEach {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 8.dp)) {
                    Icon(Icons.Rounded.Check, null, tint = plan.accent, modifier = Modifier.size(18.dp))
                    Text(it, style = WiText.small.copy(color = WiCss.text500), modifier = Modifier.padding(start = 8.dp))
                }
            }
        }
    }
}

@Composable
private fun MoodRows(selected: Mood, onSelect: (Mood) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            moods.take(3).forEach { MoodChip(it, it == selected, Modifier.weight(1f), onSelect) }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            moods.drop(3).forEach { MoodChip(it, it == selected, Modifier.weight(1f), onSelect) }
        }
    }
}

@Composable
private fun MoodChip(item: Mood, selected: Boolean, modifier: Modifier, onSelect: (Mood) -> Unit) {
    Box(
        modifier = modifier
            .height(54.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(if (selected) item.accent.copy(alpha = 0.20f) else WiCss.white.copy(alpha = 0.26f))
            .border(1.dp, if (selected) item.accent.copy(alpha = 0.72f) else WiCss.goldSoft.copy(alpha = 0.24f), RoundedCornerShape(18.dp))
            .clickable { onSelect(item) },
        contentAlignment = Alignment.Center,
    ) {
        Text(
            item.label,
            style = WiText.tiny.copy(color = if (selected) item.accent else WiCss.text500, fontWeight = FontWeight.Bold),
            textAlign = TextAlign.Center,
            maxLines = 1,
        )
    }
}

@Composable
private fun GentlePrompt(title: String, body: String, icon: ImageVector) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = WiCss.white.copy(alpha = 0.26f)),
        border = BorderStroke(1.dp, WiCss.goldSoft.copy(alpha = 0.26f)),
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(48.dp).clip(CircleShape).background(WiCss.gold.copy(alpha = 0.18f)), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = WiCss.primary, modifier = Modifier.size(23.dp))
            }
            Column(Modifier.padding(start = 12.dp)) {
                Text(title, style = WiText.h2.copy(fontSize = 18.sp))
                Text(body, style = WiText.small.copy(color = WiCss.text500), maxLines = 3, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

private val benefits = listOf(
    Benefit(
        "Registro en segundos",
        "Guarda nombre, relacion, fecha y nota sin formularios pesados. Luego puedes completar foto, telefono, ideas y color.",
        Icons.Rounded.Cake,
        Color(0xFFFF5C69),
    ),
    Benefit(
        "Recordatorios utiles",
        "CumpleWii te ayuda a preparar el detalle antes del dia especial, con avisos claros y sin duplicados.",
        Icons.Rounded.NotificationsActive,
        Color(0xFF0EBEFF),
    ),
    Benefit(
        "Ideas para celebrar",
        "Ten a la mano notas, gustos, regalos, musica y mensajes para que cada saludo se sienta pensado.",
        Icons.Rounded.CardGiftcard,
        Color(0xFFFFDA34),
    ),
)

private val miniFeatures = listOf(
    MiniFeature("Inicio inteligente", "Resumen de hoy, proximos cumpleanos y estadisticas utiles sin navegar de mas.", Icons.Rounded.Search, Color(0xFF0EBEFF)),
    MiniFeature("Calendario por meses", "Toca un dia y mira solo los cumples de esa fecha, o revisa todo el mes.", Icons.Rounded.CalendarMonth, Color(0xFF29C72E)),
    MiniFeature("Covers y colores", "Avatares locales, temas Oro/Dulce/Cielo/Paz/Mora/Futuro y una identidad visual estable.", Icons.Rounded.Palette, Color(0xFF7000FF)),
    MiniFeature("Musica y favoritos", "Canciones de cumpleanos y favoritos para acompanar la celebracion.", Icons.Rounded.Headphones, Color(0xFFFF9800)),
    MiniFeature("Privacidad primero", "Tus fechas, notas y datos se guardan con transparencia y control.", Icons.Rounded.Lock, Color(0xFF21273B)),
    MiniFeature("Rapida y moderna", "Compose, Firebase y una experiencia pensada para sentirse ligera en Android.", Icons.Rounded.RocketLaunch, Color(0xFF725C00)),
)

private val plans = listOf(
    Plan("Free", "$0", "Todo lo basico para registrar y recordar.", listOf("Cumples base", "Avisos por defecto", "Tema Oro"), Color(0xFF8B9BB4)),
    Plan("Pro", "$4.99", "Mas capacidad y personalizacion.", listOf("Mas cumples", "Temas premium", "Soporte prioritario"), Color(0xFF0EBEFF), true),
    Plan("Vip", "$9.99", "El maximo nivel para celebrar mejor.", listOf("Multi-dispositivo", "Funciones futuras", "Soporte VIP"), Color(0xFF7000FF)),
)

private val moods = listOf(
    Mood("Feliz", "Feliz cumpleanos", "Que tu dia este lleno de alegria, salud y abrazos bonitos. Te quiero mucho.", Color(0xFF29C72E)),
    Mood("Cercano", "Un detalle para ti", "Hoy celebro que existas. Gracias por ser parte de mi vida.", Color(0xFF1978D7)),
    Mood("Formal", "Mis mejores deseos", "Te deseo un ano lleno de oportunidades, paz y nuevas metas. Feliz cumpleanos.", Color(0xFFFF9800)),
    Mood("Amigos", "Vamos a celebrarlo", "Feliz cumple. Hoy se vale comer rico, reir fuerte y agradecer por otro ano.", Color(0xFF7000FF)),
    Mood("Familia", "Te amo", "Feliz cumpleanos. Gracias por tu amor y por todo lo que haces. Te abrazo con el alma.", Color(0xFF725C00)),
    Mood("Corto", "Feliz cumple", "Feliz cumpleanos. Que se te cumpla todo lo bonito.", Color(0xFFFF5C69)),
)
