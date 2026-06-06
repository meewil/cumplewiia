package com.cumplewii.app.feature.web

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.ContactSupport
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Feedback
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MailOutline
import androidx.compose.material.icons.rounded.OpenInNew
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Web
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cumplewii.app.R
import com.cumplewii.app.core.app.Wii
import com.cumplewii.app.feature.shell.WiPage
import com.cumplewii.app.ui.components.GlassCard
import com.cumplewii.app.ui.components.GoldPill
import com.cumplewii.app.ui.components.WiButton
import com.cumplewii.app.ui.components.WiInfoCard
import com.cumplewii.app.ui.components.WiSection
import com.cumplewii.app.ui.theme.WiCss
import com.cumplewii.app.ui.theme.WiText

private const val SUPPORT_EMAIL = "mailto:wilder.taype@hotmail.com"
private const val ISSUES_URL = "https://github.com/wtaype/CumpleWii/issues"
private const val CHATWIL_WEB_URL = "https://cumplewii.web.app"

private data class MarketingCard(
    val title: String,
    val body: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val accent: androidx.compose.ui.graphics.Color,
)

@Composable
internal fun OraPorMi() = ChatWil()

@Composable
internal fun ChatWil() {
    val uriHandler = LocalUriHandler.current
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item { HeroBanner("Soporte CumpleWii", "Ayuda clara para cuidar tus fechas.", "Estamos preparando una experiencia web para soporte, preguntas frecuentes y novedades de CumpleWii.") }
        item {
            WiInfoCard(
                "Acompanamiento activo",
                "Por ahora centralizamos ayuda por correo y web para mantener la app ligera, segura y enfocada en tus cumpleaños.",
                Icons.Rounded.ChatBubble,
            )
        }
        item {
            WiButton(
                text = "Abrir web",
                onClick = { uriHandler.openUri(CHATWIL_WEB_URL) },
                icon = Icons.Rounded.OpenInNew,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
internal fun Acerca(onNavigate: (WiPage) -> Unit = {}) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Image(
                painter = painterResource(R.drawable.idea_pastel),
                contentDescription = "Acerca de CumpleWii",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(248.dp)
                    .clip(RoundedCornerShape(30.dp)),
                contentScale = ContentScale.Crop,
            )
        }
        item {
            HeroBanner(
                badge = "Cumpleaños, cariño y memoria",
                title = "CumpleWii",
                body = "CumpleWii te ayuda a recordar cumpleaños, organizar fechas importantes y celebrar a tu gente a tiempo, con una experiencia rápida, cálida y privada.",
            )
        }
        item {
            StatsBand(
                listOf(
                    "Free" to "Plan inicial",
                    "100%" to "Privado",
                    "2" to "Avisos base",
                    "2026" to "App moderna",
                ),
            )
        }
        item {
            DualActionRow(
                primaryText = "Ver beneficios",
                primaryAction = { onNavigate(WiPage.Beneficios) },
                secondaryText = "Ver precios",
                secondaryAction = { onNavigate(WiPage.Precios) },
            )
        }
        item { WiSection("El propósito de CumpleWii", "Una herramienta simple para cuidar lo que importa.") }
        item {
            GlassCard(modifier = Modifier.fillMaxWidth(), intensity = 0.52f) {
                Text(
                    "CumpleWii nace para que ninguna fecha especial se pierda entre el trabajo, los mensajes y la prisa diaria. Guardas cumpleaños, relación, notas, ideas de regalo, foto y color; la app te ayuda a recordar con tiempo y con cariño.",
                    style = WiText.body,
                )
                Text(
                    "El foco es claro: cumpleaños personales, recordatorios locales, música de celebración, blog con ideas positivas y una experiencia premium en tonos oro/champagne.",
                    style = WiText.body,
                    modifier = Modifier.padding(top = 10.dp),
                )
                Text(
                    "La app usa Firebase para iniciar sesión, sincronizar tu perfil y guardar tus datos. No vendemos tu información y preferimos ser transparentes con cada función que activamos.",
                    style = WiText.body,
                    modifier = Modifier.padding(top = 10.dp),
                )
                Text(
                    "Con cariño, Wilder Taype",
                    style = WiText.h3.copy(color = WiCss.primary),
                    modifier = Modifier.padding(top = 14.dp),
                )
            }
        }
        item { WiSection("Por qué CumpleWii", "Beneficios pensados para una app útil y bonita.") }
        items(
            listOf(
                MarketingCard("Fechas bajo control", "Ordena cumpleaños por cercanía, busca rápido y abre detalles sin perder contexto.", Icons.Rounded.AutoStories, Color(0xFF2196F3)),
                MarketingCard("Recordatorios útiles", "Avisos base: dos días antes y el mismo día, pensados para actuar a tiempo.", Icons.Rounded.Favorite, Color(0xFF6C5700)),
                MarketingCard("Ideas y música", "Música de cumpleaños, favoritos y blog para inspirar regalos, mensajes y detalles.", Icons.Rounded.Lightbulb, Color(0xFF725C00)),
                MarketingCard("Diseño confiable", "Una interfaz luminosa, rápida y elegante para que registrarse se sienta seguro.", Icons.Rounded.Spa, Color(0xFFFF9800)),
            ),
        ) { card ->
            MarketingInfoCard(card)
        }
        item { WiSection("Cómo empezar", "Tres pasos sencillos para celebrar mejor.") }
        items(
            listOf(
                "1" to "Inicia sesión con Google o email y completa tu perfil.",
                "2" to "Agrega los cumpleaños importantes con nombre, fecha, relación y nota.",
                "3" to "Consulta Inicio, Cumples y Meses para saber qué viene y celebrar mejor.",
            ),
        ) { (step, text) ->
            StepCard(step, text)
        }
        item {
            DualActionRow(
                primaryText = "Ver Cumples",
                primaryAction = { onNavigate(WiPage.Biblia) },
                secondaryText = "Ir al blog",
                secondaryAction = { onNavigate(WiPage.Blog) },
            )
        }
        item {
            WiInfoCard(
                "Planes free, pro y vip",
                "La base actual es free. Pro y vip quedan preparados para más capacidad, temas premium y funciones avanzadas cuando las activemos.",
                Icons.Rounded.Web,
            )
        }
    }
}

@Composable
internal fun Privacidad(onNavigate: (WiPage) -> Unit = {}) {
    val uriHandler = LocalUriHandler.current
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            HeroBanner(
                badge = "Datos claros, uso responsable",
                title = "Politica de Privacidad",
                body = "CumpleWii guarda solo lo necesario para iniciar sesion, sincronizar tus cumpleaños, activar recordatorios y mejorar la experiencia.",
            )
        }
        item {
            StatsBand(
                listOf(
                    "0" to "Venta de datos",
                    "100%" to "Conexion cifrada",
                    "Local" to "Recordatorios",
                ),
            )
        }
        items(
            privacySections,
            key = { it.title },
        ) { section ->
            LegalCard(section)
        }
        item {
            DualActionRow(
                primaryText = "Escribir al equipo",
                primaryAction = { uriHandler.openUri(SUPPORT_EMAIL) },
                secondaryText = "Ver terminos",
                secondaryAction = { onNavigate(WiPage.Terminos) },
            )
        }
    }
}

@Composable
internal fun Feedback() {
    val uriHandler = LocalUriHandler.current
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            HeroBanner(
                badge = "Tu opinion nos importa",
                title = "Feedback",
                body = "CumpleWii crece gracias a tus ideas, tus reportes y lo que sientes al usar la app.",
            )
        }
        item { WiSection("Canales", "Elige la forma mas comoda de escribirnos.") }
        item {
            ActionCard(
                title = "GitHub Issues",
                body = "Reporta errores o pide nuevas funciones directamente en el repositorio.",
                icon = Icons.Rounded.Feedback,
                accent = WiCss.primary,
                cta = "Abrir GitHub",
                onClick = { uriHandler.openUri(ISSUES_URL) },
            )
        }
        item {
            ActionCard(
                title = "Correo directo",
                body = "Escribenos con tus comentarios, sugerencias o cualquier duda que tengas.",
                icon = Icons.Rounded.Email,
                accent = WiCss.info,
                cta = "Enviar correo",
                onClick = { uriHandler.openUri(SUPPORT_EMAIL) },
            )
        }
        item { WiSection("Categorias", "Asi puedes enfocar mejor tu mensaje.") }
        items(
            listOf(
                MarketingCard("Reportar un error", "Algo no funciona como deberia y quieres ayudarnos a corregirlo.", Icons.Rounded.Feedback, Color(0xFFBA1A1A)),
                MarketingCard("Sugerir una idea", "Tienes una mejora que haria CumpleWii mas util o mas bonito.", Icons.Rounded.Lightbulb, Color(0xFF6C5700)),
                MarketingCard("Dejar una opinion", "Quieres contarnos como ha sido tu experiencia con la app.", Icons.Rounded.Star, Color(0xFF2196F3)),
                MarketingCard("Contenido y datos", "Algo relacionado con musica, blog, privacidad, planes o datos guardados.", Icons.Rounded.Spa, Color(0xFF725C00)),
            ),
        ) { card ->
            MarketingInfoCard(card)
        }
    }
}

@Composable
internal fun Contacto() {
    val uriHandler = LocalUriHandler.current
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            HeroBanner(
                badge = "Estamos para ti",
                title = "Contacto",
                body = "Si tienes una duda, una sugerencia o solo quieres saludar, aqui tienes los caminos mas directos.",
            )
        }
        item { WiSection("Canales principales", "Compactos, claros y listos para usar.") }
        item {
            ActionCard(
                title = "Correo",
                body = "Escribenos a wilder.taype@hotmail.com y responderemos lo antes posible.",
                icon = Icons.Rounded.MailOutline,
                accent = WiCss.info,
                cta = "Abrir correo",
                onClick = { uriHandler.openUri(SUPPORT_EMAIL) },
            )
        }
        item {
            ActionCard(
                title = "GitHub Issues",
                body = "Ideal para mejoras, seguimiento tecnico y reportes detallados.",
                icon = Icons.Rounded.Public,
                accent = WiCss.primary,
                cta = "Abrir repositorio",
                onClick = { uriHandler.openUri(ISSUES_URL) },
            )
        }
        item { WiSection("Preguntas frecuentes", "Respuestas rapidas sobre soporte y uso.") }
        items(
            listOf(
                "Respondemos todos los mensajes" to "Si. Cada mensaje que recibimos se lee personalmente.",
                "CumpleWii sigue siendo gratis" to "Si. Buscamos mantener la app accesible para todos.",
                "Tus mensajes son confidenciales" to "Solo los revisa el equipo de CumpleWii; no se comparten con terceros.",
                "El formulario interno vendra despues" to "Por ahora preferimos correo y GitHub para mantener seguridad y simplicidad.",
            ),
        ) { (title, body) ->
            WiInfoCard(title, body, Icons.Rounded.ContactSupport)
        }
    }
}

@Composable
private fun HeroBanner(badge: String, title: String, body: String) {
    GlassCard(modifier = Modifier.fillMaxWidth(), intensity = 0.82f) {
        GoldPill(badge)
        Text(text = title, style = WiText.display, modifier = Modifier.padding(top = 10.dp))
        Text(text = body, style = WiText.body, modifier = Modifier.padding(top = 8.dp))
    }
}

@Composable
private fun StatsBand(stats: List<Pair<String, String>>) {
    GlassCard(modifier = Modifier.fillMaxWidth(), intensity = 0.56f) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            stats.chunked(2).forEach { rowStats ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    rowStats.forEach { (value, label) ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(20.dp))
                                .background(WiCss.white.copy(alpha = 0.34f))
                                .padding(horizontal = 14.dp, vertical = 16.dp),
                        ) {
                            Column {
                                Text(value, style = WiText.h2.copy(color = WiCss.primary))
                                Text(label, style = WiText.small, modifier = Modifier.padding(top = 4.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MarketingInfoCard(card: MarketingCard) {
    GlassCard(modifier = Modifier.fillMaxWidth(), intensity = 0.54f) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.Top) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(card.accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(card.icon, contentDescription = null, tint = card.accent)
            }
            Column(Modifier.weight(1f)) {
                Text(card.title, style = WiText.h3)
                Text(card.body, style = WiText.body, modifier = Modifier.padding(top = 6.dp))
            }
        }
    }
}

@Composable
private fun StepCard(step: String, body: String) {
    GlassCard(modifier = Modifier.fillMaxWidth(), intensity = 0.48f) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(Brush.linearGradient(listOf(WiCss.gold, WiCss.goldSoft))),
                contentAlignment = Alignment.Center,
            ) {
                Text(step, style = WiText.h3.copy(color = WiCss.black, fontWeight = FontWeight.Bold))
            }
            Text(body, style = WiText.body, modifier = Modifier.weight(1f))
        }
    }
}

@Composable
private fun ActionCard(
    title: String,
    body: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: androidx.compose.ui.graphics.Color,
    cta: String,
    onClick: () -> Unit,
) {
    GlassCard(modifier = Modifier.fillMaxWidth(), intensity = 0.56f, onClick = onClick) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, contentDescription = null, tint = accent)
            }
            Column(Modifier.weight(1f)) {
                Text(title, style = WiText.h3)
                Text(body, style = WiText.body, modifier = Modifier.padding(top = 6.dp))
            }
            StatusChip(cta, accent)
        }
    }
}

@Composable
private fun DualActionRow(
    primaryText: String,
    primaryAction: () -> Unit,
    secondaryText: String,
    secondaryAction: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        WiButton(
            text = primaryText,
            onClick = primaryAction,
            icon = Icons.Rounded.ArrowForward,
            modifier = Modifier.fillMaxWidth(),
        )
        WiButton(
            text = secondaryText,
            onClick = secondaryAction,
            icon = Icons.Rounded.OpenInNew,
            modifier = Modifier.fillMaxWidth(),
            outlined = true,
        )
    }
}

@Composable
private fun StatusChip(text: String, color: androidx.compose.ui.graphics.Color) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(color.copy(alpha = 0.12f))
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(text, style = WiText.tiny.copy(color = color, fontWeight = FontWeight.Bold))
        Icon(Icons.Rounded.ArrowForward, contentDescription = null, tint = color, modifier = Modifier.size(14.dp))
    }
}

private data class LegalSectionData(
    val title: String,
    val body: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val accent: androidx.compose.ui.graphics.Color,
)

@Composable
private fun LegalCard(section: LegalSectionData) {
    GlassCard(modifier = Modifier.fillMaxWidth(), intensity = 0.52f) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.Top) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(section.accent.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(section.icon, contentDescription = null, tint = section.accent)
            }
            Column(Modifier.weight(1f)) {
                Text(section.title, style = WiText.h3)
                Text(section.body, style = WiText.body, modifier = Modifier.padding(top = 6.dp))
            }
        }
    }
}

private val privacySections = listOf(
    LegalSectionData(
        "Informacion que recopilamos",
        "Pedimos lo necesario para la app: cuenta, perfil, plan, cumpleaños guardados, notas, favoritos, feedback y token de notificaciones si lo autorizas.",
        Icons.Rounded.Info,
        Color(0xFF2196F3),
    ),
    LegalSectionData(
        "Como usamos tu informacion",
        "La usamos para autenticarte, sincronizar tus datos, calcular avisos, aplicar limites por plan y mejorar estabilidad.",
        Icons.Rounded.Insights,
        Color(0xFF725C00),
    ),
    LegalSectionData(
        "Publicidad y servicios externos",
        "Usamos Firebase y servicios de Google para autenticacion, Firestore, Cloud Messaging y analisis tecnico cuando corresponda.",
        Icons.Rounded.Public,
        Color(0xFF6C5700),
    ),
    LegalSectionData(
        "Compartir informacion con terceros",
        "No vendemos ni alquilamos tus datos. Solo compartimos informacion con proveedores necesarios para operar CumpleWii.",
        Icons.Rounded.Groups,
        Color(0xFFFF9800),
    ),
    LegalSectionData(
        "Tus derechos",
        "Puedes pedir acceso, correccion o eliminacion de tu informacion escribiendo al equipo. Queremos que tengas control real sobre tus datos.",
        Icons.Rounded.Lock,
        Color(0xFF725C00),
    ),
    LegalSectionData(
        "Seguridad",
        "Usamos conexiones cifradas y proveedores con estandares modernos de seguridad para cuidar tus sesiones y datos sincronizados.",
        Icons.Rounded.PrivacyTip,
        Color(0xFF2196F3),
    ),
)
