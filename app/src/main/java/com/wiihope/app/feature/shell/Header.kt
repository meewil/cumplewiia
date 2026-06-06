package com.cumplewii.app.feature.shell

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.cumplewii.app.core.app.Wii
import com.cumplewii.app.core.model.UserProfile
import com.cumplewii.app.ui.theme.WiCss
import com.cumplewii.app.ui.theme.WiText

@Composable
internal fun Header(
    profile: UserProfile?,
    onHome: () -> Unit,
    onStreak: () -> Unit,
    onNotifications: () -> Unit,
    onMenu: () -> Unit,
    streakCount: Int = 0,
    streakActive: Boolean = false,
    showBack: Boolean = false,
    onBack: () -> Unit = {},
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(WiCss.cream.copy(alpha = 0.98f))
            .statusBarsPadding()
            .height(54.dp)
            .border(0.5.dp, WiCss.goldSoft.copy(alpha = 0.22f))
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (showBack) {
            HeaderIcon(Icons.AutoMirrored.Rounded.ArrowBack, "Volver", onBack)
        } else {
            ProfileAvatar(profile, onHome)
        }
        Box(
            modifier = Modifier
                .weight(1f)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onHome,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.Cake, contentDescription = null, tint = WiCss.gold, modifier = Modifier.size(24.dp))
                Text(
                    Wii.app,
                    style = WiText.h2.copy(color = WiCss.primary, fontSize = 24.sp, fontWeight = FontWeight.Bold),
                    maxLines = 1,
                    modifier = Modifier.padding(start = 8.dp),
                )
            }
        }
        Spacer(Modifier.size(2.dp))
        HeaderIcon(
            Icons.Rounded.LocalFireDepartment,
            if (streakCount > 0) "Racha $streakCount" else "Racha",
            onStreak,
            tint = if (streakActive) WiCss.warning else WiCss.gray,
            badge = streakCount.takeIf { it > 0 }?.toString(),
        )
        HeaderIcon(Icons.Rounded.Notifications, "Notificaciones", onNotifications)
        HeaderIcon(Icons.Rounded.Menu, "Menu", onMenu)
    }
}

@Composable
private fun ProfileAvatar(profile: UserProfile?, onClick: () -> Unit) {
    val name = profile?.nombreCompleto?.takeIf { it.isNotBlank() } ?: profile?.usuario.orEmpty()
    val initials = name.trim().split(Regex("\\s+")).filter { it.isNotBlank() }.take(2).joinToString("") { it.first().uppercase() }.ifBlank { "CW" }
    Box(
        modifier = Modifier
            .size(34.dp)
            .clip(CircleShape)
            .background(WiCss.gold.copy(alpha = 0.25f))
            .border(1.5.dp, WiCss.goldSoft, CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        if (!profile?.foto.isNullOrBlank()) {
            AsyncImage(
                model = profile?.foto,
                contentDescription = "Perfil",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(34.dp).clip(CircleShape),
            )
        } else {
            Text(initials, style = WiText.tiny.copy(color = WiCss.primary, fontWeight = FontWeight.Bold, fontSize = 11.sp))
        }
    }
}

@Composable
private fun HeaderIcon(icon: ImageVector, label: String, onClick: () -> Unit, tint: Color = WiCss.primary, badge: String? = null) {
    IconButton(onClick = onClick, modifier = Modifier.size(34.dp)) {
        Box(contentAlignment = Alignment.TopEnd) {
            Icon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(20.dp))
            if (!badge.isNullOrBlank()) {
                Text(
                    badge,
                    color = WiCss.primary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    maxLines = 1,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 7.dp, y = (-3).dp),
                )
            }
        }
    }
}
