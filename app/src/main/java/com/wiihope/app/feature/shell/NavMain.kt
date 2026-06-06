package com.cumplewii.app.feature.shell

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cumplewii.app.ui.theme.WiCss
import com.cumplewii.app.ui.theme.WiText

@Composable
internal fun NavMain(selectedPage: WiPage, onSelected: (WiPage) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(WiCss.bgSoft.copy(alpha = 0.98f))
            .border(0.5.dp, WiCss.goldSoft.copy(alpha = 0.26f))
            .padding(horizontal = 10.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        val icons = listOf(
            Icons.Rounded.Cake,
            Icons.Rounded.Event,
            Icons.Rounded.CalendarMonth,
            Icons.Rounded.Headphones,
            Icons.Rounded.Settings,
        )
        WiPage.mainPages.forEachIndexed { index, page ->
            NavMainItem(
                label = page.label,
                icon = icons[index],
                selected = selectedPage == page,
                onClick = { onSelected(page) },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun NavMainItem(label: String, icon: ImageVector, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .height(56.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(if (selected) WiCss.primary.copy(alpha = 0.14f) else Color.Transparent)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
    ) {
        Box(
            modifier = Modifier
                .height(4.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(topStart = 3.dp, topEnd = 3.dp))
                .background(if (selected) WiCss.gold else Color.Transparent),
        )
        Icon(icon, contentDescription = label, tint = if (selected) WiCss.primary else WiCss.gray.copy(alpha = 0.72f), modifier = Modifier.padding(top = 11.dp).size(20.dp))
        Text(label, style = WiText.tiny.copy(color = if (selected) WiCss.primary else WiCss.gray, fontSize = 9.sp), maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}
