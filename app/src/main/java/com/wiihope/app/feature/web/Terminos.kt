package com.cumplewii.app.feature.web

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.ReportProblem
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.cumplewii.app.R
import com.cumplewii.app.ui.components.GlassCard
import com.cumplewii.app.feature.shell.WiPage
import com.cumplewii.app.ui.components.WiButton
import com.cumplewii.app.ui.components.WiHero
import com.cumplewii.app.ui.theme.WiCss
import com.cumplewii.app.ui.theme.WiText

private data class TermsSection(
    val title: String,
    val body: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val accent: androidx.compose.ui.graphics.Color,
)

@Composable
internal fun Terminos(onNavigate: (WiPage) -> Unit = {}) {
    val uriHandler = LocalUriHandler.current
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Image(
                painter = painterResource(R.drawable.idea_pastel),
                contentDescription = "Terminos de CumpleWii",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(30.dp)),
                contentScale = ContentScale.Crop,
            )
        }
        item {
            WiHero(
                "Terminos y Condiciones",
                "Reglas claras para usar CumpleWii, cuidar tus datos y mantener una experiencia amable para recordar cumpleaños.",
                Icons.Rounded.Description,
            )
        }
        items(termsSections, key = { it.title }) { section ->
            LegalSectionCard(section)
        }
        item {
            WiButton(
                text = "Escribir al equipo",
                onClick = { uriHandler.openUri("mailto:wilder.taype@hotmail.com") },
                icon = Icons.Rounded.Email,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        item {
            WiButton(
                text = "Ver privacidad",
                onClick = { onNavigate(WiPage.Privacidad) },
                icon = Icons.Rounded.Lock,
                modifier = Modifier.fillMaxWidth(),
                outlined = true,
            )
        }
    }
}

@Composable
private fun LegalSectionCard(section: TermsSection) {
    GlassCard(modifier = Modifier.fillMaxWidth(), intensity = 0.52f) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.Top) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .background(section.accent.copy(alpha = 0.14f), CircleShape),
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

private val termsSections = listOf(
    TermsSection(
        "Uso de la app",
        "CumpleWii es una app para guardar cumpleaños, organizar fechas, recibir recordatorios, escuchar musica de celebracion y consultar ideas utiles. Debe usarse con informacion real, respeto y sin spam.",
        Icons.Rounded.Groups,
        Color(0xFF2196F3),
    ),
    TermsSection(
        "Cuenta y sincronizacion",
        "Puedes iniciar sesion con Google o email. Sincronizamos tu perfil, cumpleaños, favoritos y ajustes con Firebase para que la app sea rapida y consistente.",
        Icons.Rounded.Security,
        Color(0xFF725C00),
    ),
    TermsSection(
        "Planes free, pro y vip",
        "El plan free esta disponible como base. Pro y vip quedan preparados para mas capacidad, temas premium y funciones avanzadas. Los limites pueden actualizarse con aviso razonable.",
        Icons.Rounded.Public,
        Color(0xFF6C5700),
    ),
    TermsSection(
        "Derechos y propiedad intelectual",
        "CumpleWii es un proyecto desarrollado por Wilder Taype. El diseño, codigo y funcionalidades pertenecen al proyecto; tus datos personales y contenido guardado siguen siendo tuyos.",
        Icons.Rounded.Gavel,
        Color(0xFFFF9800),
    ),
    TermsSection(
        "Limitacion de responsabilidad",
        "CumpleWii ayuda a recordar fechas, pero debes revisar que la informacion ingresada sea correcta. Los recordatorios pueden depender de permisos, bateria, conexion y configuracion del dispositivo.",
        Icons.Rounded.ReportProblem,
        Color(0xFFBA1A1A),
    ),
    TermsSection(
        "Cambios en los terminos",
        "Podemos actualizar funciones, texto legal y detalles del servicio con el tiempo. El uso continuado de CumpleWii despues de esos cambios implica aceptacion de la version vigente.",
        Icons.Rounded.Refresh,
        Color(0xFF2196F3),
    ),
)
