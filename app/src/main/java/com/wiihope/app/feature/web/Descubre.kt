package com.cumplewii.app.feature.web

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.OpenInNew
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.cumplewii.app.R
import com.cumplewii.app.feature.shell.WiPage
import com.cumplewii.app.ui.components.GlassCard
import com.cumplewii.app.ui.components.GoldPill
import com.cumplewii.app.ui.components.WiButton
import com.cumplewii.app.ui.components.WiInfoCard
import com.cumplewii.app.ui.components.WiSection
import com.cumplewii.app.ui.theme.WiCss
import com.cumplewii.app.ui.theme.WiText

private data class DiscoverCard(
    val title: String,
    val body: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
)

@Composable
internal fun Descubre(onNavigate: (WiPage) -> Unit = {}) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Image(
                painter = painterResource(R.drawable.idea_pastel),
                contentDescription = "Descubre CumpleWii",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .clip(RoundedCornerShape(30.dp)),
                contentScale = ContentScale.Crop,
            )
        }
        item {
            GlassCard(modifier = Modifier.fillMaxWidth(), intensity = 0.80f) {
                GoldPill("Explora CumpleWii")
                Text(
                    "Todo para celebrar mejor",
                    style = WiText.display.copy(color = WiCss.primary),
                    modifier = Modifier.padding(top = 10.dp),
                )
                Text(
                    "Descubre una app pensada para recordar cumpleanos, organizar fechas, escuchar musica de celebracion y encontrar ideas bonitas para tu gente especial.",
                    style = WiText.body,
                    modifier = Modifier.padding(top = 8.dp),
                    textAlign = TextAlign.Start,
                )
            }
        }
        item { WiSection("Explora la experiencia", "Una vista clara de lo que hace especial a CumpleWii.") }
        items(
            listOf(
                DiscoverCard("Inicio inteligente", "Mira cumpleanos de hoy, proximos eventos y resumen rapido sin perder tiempo.", Icons.Rounded.Explore),
                DiscoverCard("Cumples organizados", "Guarda nombre, relacion, fecha, notas, foto, color y detalles importantes.", Icons.Rounded.Groups),
                DiscoverCard("Calendario por meses", "Revisa cada mes, toca un dia con cumpleanos y mira solo lo que necesitas.", Icons.Rounded.AutoStories),
                DiscoverCard("Musica de cumpleanos", "Reproduce canciones, marca favoritas y acompana cada celebracion con ritmo.", Icons.Rounded.Headphones),
                DiscoverCard("Blog de ideas", "Encuentra ideas de regalos, mensajes, decoracion y detalles para sorprender.", Icons.Rounded.Campaign),
                DiscoverCard("Privacidad primero", "Tu cuenta, tus fechas y tus notas se guardan con transparencia y control.", Icons.Rounded.Favorite),
            ),
        ) { card ->
            WiInfoCard(card.title, card.body, card.icon)
        }
        item {
            WiButton(
                text = "Ir al blog",
                onClick = { onNavigate(WiPage.Blog) },
                icon = Icons.Rounded.OpenInNew,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        item {
            WiButton(
                text = "Ver Cumples",
                onClick = { onNavigate(WiPage.Biblia) },
                icon = Icons.Rounded.Explore,
                modifier = Modifier.fillMaxWidth(),
                outlined = true,
            )
        }
    }
}
