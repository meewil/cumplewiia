package com.cumplewii.app.feature.shell

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Article
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.cumplewii.app.core.model.UserProfile
import com.cumplewii.app.ui.theme.WiCss
import com.cumplewii.app.ui.theme.WiText

@Composable
internal fun MenuRight(
    open: Boolean,
    profile: UserProfile?,
    role: String,
    onClose: () -> Unit,
    onNavigate: (WiPage) -> Unit,
    onLogout: () -> Unit,
) {
    Box(Modifier.fillMaxSize()) {
        AnimatedVisibility(
            visible = open,
            enter = fadeIn(tween(180)),
            exit = fadeOut(tween(180)),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(WiCss.black.copy(alpha = 0.10f))
                    .clickable(onClick = onClose),
            )
        }
        AnimatedVisibility(
            visible = open,
            modifier = Modifier.align(Alignment.CenterEnd),
            enter = fadeIn(tween(180)) + slideInHorizontally(tween(260)) { fullWidth -> fullWidth },
            exit = fadeOut(tween(180)) + slideOutHorizontally(tween(220)) { fullWidth -> fullWidth },
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(0.84f)
                    .clip(RoundedCornerShape(topStart = 28.dp, bottomStart = 28.dp))
                    .background(WiCss.bgSoft)
                    .border(1.dp, WiCss.goldSoft.copy(alpha = 0.46f), RoundedCornerShape(topStart = 28.dp, bottomStart = 28.dp)),
            ) {
                MenuContent(profile, role, onClose, onNavigate, onLogout)
            }
        }
    }
}

@Composable
private fun MenuContent(profile: UserProfile?, role: String, onClose: () -> Unit, onNavigate: (WiPage) -> Unit, onLogout: () -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().statusBarsPadding(),
        contentPadding = PaddingValues(start = 18.dp, top = 18.dp, end = 18.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item {
            MenuProfileHeader(profile, onClose)
        }

        item { MenuSection("CumpleWii") }
        items(
            listOf(
                WiRoute(WiPage.Precios, "Mi plan", "Free, Pro o Vip", Icons.Rounded.Star),
                WiRoute(WiPage.Beneficios, "Beneficios", "Velocidad, nube y privacidad", Icons.Rounded.RocketLaunch),
                WiRoute(WiPage.Precios, "Precios", "Planes Free, Pro y Vip", Icons.Rounded.Star),
                WiRoute(WiPage.Blog, "Blog", "Ideas, regalos y detalles", Icons.Rounded.Article),
                WiRoute(WiPage.Descubre, "Descubre", "Explora la experiencia", Icons.Rounded.Explore),
                WiRoute(WiPage.Mensajes, "Mensajes positivos", "Frases para felicitar bonito", Icons.Rounded.Favorite),
            ),
        ) { item ->
            MenuRoute(item, onNavigate, featured = item.title == "Mi plan" && (profile?.plan ?: "free") == "free")
        }

        item { MenuSection("Acerca") }
        items(
            listOf(
                WiPage.Acerca,
                WiPage.Terminos,
                WiPage.Privacidad,
                WiPage.Contacto,
                WiPage.Feedback,
            ).mapNotNull { page -> WiRoutes.about.firstOrNull { it.page == page } },
        ) { item ->
            MenuRoute(item, onNavigate)
        }
        item {
            Spacer(Modifier.height(4.dp))
            HorizontalDivider(color = WiCss.goldSoft.copy(alpha = 0.34f))
            LogoutButton(onLogout)
            Spacer(Modifier.height(18.dp))
        }
    }
}

@Composable
private fun MenuSection(title: String) {
    Text(title.uppercase(), style = WiText.label.copy(color = WiCss.secondary), modifier = Modifier.padding(top = 12.dp, start = 4.dp, bottom = 2.dp))
}

@Composable
private fun MenuRoute(route: WiRoute, onNavigate: (WiPage) -> Unit, featured: Boolean = route.page.isMain) {
    CardRoute(modifier = Modifier.fillMaxWidth(), onClick = { onNavigate(route.page) }, featured) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (featured) WiCss.gold.copy(alpha = 0.26f) else WiCss.cream.copy(alpha = 0.92f))
                    .border(1.dp, WiCss.goldSoft.copy(alpha = 0.42f), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(route.icon, null, tint = WiCss.primary, modifier = Modifier.size(19.dp))
            }
            Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                Text(route.title, style = WiText.h3.copy(fontSize = 15.sp), maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(route.subtitle, style = WiText.tiny, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
private fun MenuProfileHeader(profile: UserProfile?, onClose: () -> Unit) {
    val displayName = profile?.nombreCompleto?.ifBlank { profile.usuario }?.ifBlank { "CumpleWii" } ?: "CumpleWii"
    val userLine = profile?.usuario?.takeIf { it.isNotBlank() }?.let { "@$it" } ?: profile?.email.orEmpty()
    androidx.compose.material3.Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(containerColor = WiCss.cream.copy(alpha = 0.88f)),
        border = BorderStroke(1.dp, WiCss.goldSoft.copy(alpha = 0.58f)),
    ) {
        Column(Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                DrawerAvatar(profile)
                Column(Modifier.padding(start = 12.dp).weight(1f)) {
                    Text(displayName, style = WiText.h2.copy(fontSize = 20.sp), maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(userLine, style = WiText.small, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
                IconButton(
                    onClick = onClose,
                    modifier = Modifier.size(34.dp).clip(CircleShape).background(WiCss.white.copy(alpha = 0.62f)),
                ) {
                    Icon(Icons.Rounded.Close, contentDescription = "Cerrar", tint = WiCss.primary, modifier = Modifier.size(19.dp))
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 14.dp)) {
                ProfileChip(profile?.plan?.uppercase().orEmpty().ifBlank { "FREE" }, Icons.Rounded.Verified)
                ProfileChip(profile?.rol?.replaceFirstChar { it.titlecase() }.orEmpty().ifBlank { "Usuario" }, Icons.Rounded.AccountCircle)
            }
        }
    }
}

@Composable
private fun ProfileChip(text: String, icon: androidx.compose.ui.graphics.vector.ImageVector?) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(99.dp))
            .background(WiCss.gold.copy(alpha = 0.20f))
            .border(1.dp, WiCss.goldSoft.copy(alpha = 0.42f), RoundedCornerShape(99.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Icon(icon, null, tint = WiCss.primary, modifier = Modifier.size(14.dp))
            Spacer(Modifier.size(5.dp))
        }
        Text(text, style = WiText.tiny.copy(color = WiCss.primary, fontWeight = FontWeight.Bold))
    }
}

@Composable
private fun LogoutButton(onLogout: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(WiCss.white.copy(alpha = 0.34f))
            .border(1.dp, WiCss.goldSoft.copy(alpha = 0.34f), RoundedCornerShape(18.dp))
            .clickable(onClick = onLogout)
            .padding(horizontal = 14.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(38.dp).clip(CircleShape).background(WiCss.errorContainer.copy(alpha = 0.60f)), contentAlignment = Alignment.Center) {
            Icon(Icons.AutoMirrored.Rounded.Logout, null, tint = WiCss.error, modifier = Modifier.size(19.dp))
        }
        Text("Cerrar sesion", style = WiText.h3.copy(color = WiCss.error), modifier = Modifier.padding(start = 12.dp).weight(1f))
    }
}

@Composable
private fun DrawerAvatar(profile: UserProfile?) {
    val name = profile?.nombreCompleto?.takeIf { it.isNotBlank() } ?: profile?.usuario.orEmpty()
    val initials = name.trim().split(Regex("\\s+")).filter { it.isNotBlank() }.take(2).joinToString("") { it.first().uppercase() }.ifBlank { "CW" }
    Box(
        modifier = Modifier.size(52.dp).clip(CircleShape).background(WiCss.gold.copy(alpha = 0.22f)).border(1.5.dp, WiCss.goldSoft, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        if (!profile?.foto.isNullOrBlank()) {
            AsyncImage(profile?.foto, "Perfil", modifier = Modifier.fillMaxSize().clip(CircleShape), contentScale = ContentScale.Crop)
        } else {
            Text(initials, style = WiText.h3.copy(color = WiCss.primary))
        }
    }
}

@Composable
private fun CardRoute(modifier: Modifier = Modifier, onClick: () -> Unit, featured: Boolean = false, content: @Composable () -> Unit) {
    androidx.compose.material3.Card(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = if (featured) WiCss.white.copy(alpha = 0.46f) else Color.Transparent,
        ),
        border = BorderStroke(1.dp, if (featured) WiCss.goldSoft.copy(alpha = 0.36f) else Color.Transparent),
        content = { Column(Modifier.padding(horizontal = 10.dp, vertical = 10.dp)) { content() } },
    )
}
