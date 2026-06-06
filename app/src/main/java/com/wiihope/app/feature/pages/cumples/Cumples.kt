package com.cumplewii.app.feature.pages.cumples

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Today
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.cumplewii.app.R
import com.cumplewii.app.core.model.Birthday
import com.cumplewii.app.feature.player.CumpleWiiUiState
import com.cumplewii.app.feature.player.CumpleWiiViewModel
import com.cumplewii.app.ui.components.EmptyState
import com.cumplewii.app.ui.components.GlassCard
import com.cumplewii.app.ui.components.GoldPill
import com.cumplewii.app.ui.components.WiButton
import com.cumplewii.app.ui.components.WiField
import com.cumplewii.app.ui.components.WiHero
import com.cumplewii.app.ui.components.saludar
import com.cumplewii.app.ui.components.wiDia
import com.cumplewii.app.ui.theme.WiCss
import com.cumplewii.app.ui.theme.WiText
import kotlinx.coroutines.delay
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.Month
import java.time.YearMonth
import java.time.Instant
import java.time.Duration
import java.time.Period
import java.time.ZoneOffset
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun InicioCumple(state: CumpleWiiUiState, viewModel: CumpleWiiViewModel, onOpenCumples: () -> Unit) {
    val today = LocalDate.now()
    val hasBirthdays = state.birthdays.isNotEmpty()
    val showDemo = !state.birthdaysLoading && !hasBirthdays
    var dismissedDemoNames by remember { mutableStateOf<Set<String>>(emptySet()) }
    var readingBirthday by remember { mutableStateOf<Birthday?>(null) }
    val homeBirthdays = if (hasBirthdays) {
        state.birthdays.sortedBy { it.daysUntil(today) }.take(4)
    } else if (showDemo) {
        demoHomeBirthdays(today).filterNot { it.nombre in dismissedDemoNames }
    } else {
        emptyList()
    }
    val todayCount = if (hasBirthdays) state.birthdays.count { it.daysUntil(today) == 0L } else 0
    val savedCount = if (hasBirthdays) state.birthdays.size else if (showDemo) 12 else 0
    val firstName = state.profile?.nombre?.trim()?.takeIf { it.isNotBlank() }
        ?: state.profile?.usuario?.trim()?.takeIf { it.isNotBlank() }
        ?: "amigo"
    val pinnedCount = if (hasBirthdays) state.birthdays.count { it.pin } else if (showDemo) 2 else 0
    val nextBirthday = if (hasBirthdays) {
        state.birthdays.minByOrNull { it.daysUntil(today) }
    } else {
        homeBirthdays.minByOrNull { it.daysUntil(today) }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, top = 22.dp, end = 20.dp, bottom = 108.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            GlassCard(Modifier.fillMaxWidth(), intensity = 0.78f, onClick = onOpenCumples) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            GoldPill(wiDia())
                            Text(
                                "${saludar()}, ${firstName.replaceFirstChar { it.uppercase() }}",
                                style = WiText.h1.copy(color = WiCss.text700),
                                modifier = Modifier.padding(top = 10.dp),
                            )
                            Text(
                                nextBirthday?.let { "Pr\u00f3ximo: ${it.nombre} - ${it.smartCountdownText(today).prettyCountdown()}" }
                                    ?: "Tu agenda de cumplea\u00f1os lista para empezar.",
                                style = WiText.body,
                                modifier = Modifier.padding(top = 4.dp),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        Box(
                            Modifier
                                .size(54.dp)
                                .clip(CircleShape)
                                .background(WiCss.gold.copy(alpha = 0.18f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.Rounded.Cake, null, tint = WiCss.primary, modifier = Modifier.size(30.dp))
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        QuickStatHome(todayCount.toString(), "hoy", Icons.Rounded.Today, WiCss.primary, Modifier.weight(1f))
                        QuickStatHome(savedCount.toString(), "cumples", Icons.Rounded.Cake, WiCss.primary, Modifier.weight(1f))
                        QuickStatHome(pinnedCount.toString(), "pins", Icons.Rounded.Favorite, WiCss.primary, Modifier.weight(1f))
                    }
                }
            }
        }

        item {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(top = 2.dp)) {
                Text("Pr\u00f3ximos cumplea\u00f1os", style = WiText.h3.copy(color = WiCss.text700), modifier = Modifier.weight(1f))
                Text(
                    "VER TODOS",
                    style = WiText.label.copy(color = WiCss.primary, fontWeight = FontWeight.Bold),
                    modifier = Modifier.clickable(onClick = onOpenCumples).padding(8.dp),
                )
            }
        }
        if (homeBirthdays.isEmpty() && !state.birthdaysLoading) {
            item {
                GlassCard(Modifier.fillMaxWidth(), intensity = 0.58f, onClick = onOpenCumples) {
                    Text("Empieza tu primer cumple", style = WiText.h3)
                    Text("Agrega nombre, fecha y una nota rapida. CumpleWii se encarga del resto.", style = WiText.small, modifier = Modifier.padding(top = 4.dp))
                }
            }
        } else {
            items(homeBirthdays, key = { it.id.ifBlank { it.nombre + it.fechaTexto + it.nota } }) { birthday ->
                HomeBirthdayCard(
                    birthday = birthday,
                    highlighted = birthday.daysUntil(today) == 0L,
                    showDismiss = !hasBirthdays,
                    onDismiss = { dismissedDemoNames = dismissedDemoNames + birthday.nombre },
                    onClick = { readingBirthday = birthday },
                )
            }
        }
    }

    readingBirthday?.let { birthday ->
        BirthdayReadSheet(birthday = birthday, onDismiss = { readingBirthday = null })
    }
}

private fun demoHomeBirthdays(today: LocalDate): List<Birthday> =
    listOf(
        Birthday(nombre = "Luc\u00eda", dia = today.dayOfMonth, mes = today.monthValue, nota = "Es momento de enviar un detalle", avatarColor = "#FF5C69", avatarColorNombre = "Dulce"),
        Birthday(nombre = "Mamá", dia = today.plusDays(3).dayOfMonth, mes = today.plusDays(3).monthValue, nota = "Preparar llamada y abrazo bonito", avatarColor = "#7000FF", avatarColorNombre = "Mora"),
        Birthday(nombre = "Carlos", dia = today.plusDays(40).dayOfMonth, mes = today.plusDays(40).monthValue, nota = "Buscar regalo con tiempo", avatarColor = "#0EBEFF", avatarColorNombre = "Cielo"),
    )

private fun monthShort(month: Int): String =
    Month.of(month.coerceIn(1, 12)).getDisplayName(TextStyle.SHORT, Locale("es")).replace(".", "")

@Composable
private fun QuickStatHome(
    value: String,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(WiCss.glassShape(0.35f))
            .background(WiCss.white.copy(alpha = 0.34f))
            .border(WiCss.glassBorder(0.35f), WiCss.glassShape(0.35f))
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(icon, null, tint = accent, modifier = Modifier.size(18.dp))
        Text(value, style = WiText.h3.copy(fontWeight = FontWeight.Bold), modifier = Modifier.padding(top = 4.dp), maxLines = 1)
        Text(label, style = WiText.tiny, maxLines = 1)
    }
}

@Composable
private fun ActionTileHome(
    title: String,
    body: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    accent: Color = WiCss.gold,
) {
    GlassCard(modifier, intensity = 0.58f, onClick = onClick) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(42.dp).clip(CircleShape).background(accent.copy(alpha = 0.18f)), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = accent, modifier = Modifier.size(22.dp))
            }
            Column(Modifier.weight(1f).padding(start = 12.dp)) {
                Text(title, style = WiText.h3, maxLines = 1)
                Text(body, style = WiText.tiny, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            Icon(Icons.Rounded.ChevronRight, null, tint = WiCss.secondary, modifier = Modifier.size(18.dp))
        }
    }
}

@Composable
private fun MetricCard(label: String, value: String, selected: Boolean, modifier: Modifier = Modifier, suffix: String? = null) {
    val shape = RoundedCornerShape(16.dp)
    val background = if (selected) {
        WiCss.gradGold
    } else {
        Brush.linearGradient(listOf(WiCss.white.copy(alpha = 0.40f), WiCss.bgSoft.copy(alpha = 0.55f)))
    }
    Card(
        modifier = modifier.height(96.dp),
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(1.dp, WiCss.goldSoft.copy(alpha = if (selected) 0.0f else 0.85f)),
    ) {
        Column(
            modifier = Modifier.fillMaxSize().background(background).padding(horizontal = 8.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(label.uppercase(), style = WiText.label.copy(color = WiCss.text500, fontWeight = FontWeight.Bold, fontSize = 10.sp), maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(value, style = WiText.display.copy(color = WiCss.primary, fontWeight = FontWeight.Bold, fontSize = 30.sp, lineHeight = 34.sp), maxLines = 1)
            if (suffix != null) Text(suffix, style = WiText.tiny.copy(color = WiCss.text500, fontSize = 9.sp), maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun AddBirthdayButton(onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().height(50.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(1.dp, WiCss.goldSoft.copy(alpha = 0.95f)),
    ) {
        Row(
            modifier = Modifier.fillMaxSize().background(WiCss.gradGold).padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Icon(Icons.Rounded.Add, contentDescription = null, tint = WiCss.black, modifier = Modifier.size(21.dp))
            Text("A\u00f1adir cumplea\u00f1os", style = WiText.h3.copy(color = WiCss.black, fontWeight = FontWeight.Bold), modifier = Modifier.padding(start = 8.dp))
        }
    }
}

@Composable
private fun HomeBirthdayCard(
    birthday: Birthday,
    highlighted: Boolean,
    showDismiss: Boolean = false,
    onDismiss: () -> Unit = {},
    onClick: () -> Unit = {},
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = WiCss.white.copy(alpha = if (highlighted) 0.46f else 0.30f)),
        border = BorderStroke(if (highlighted) 2.dp else 1.dp, if (highlighted) WiCss.gold else WiCss.goldSoft.copy(alpha = 0.85f)),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            CumpleAvatar(birthday)
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(birthday.nombre.ifBlank { "Sin nombre" }, style = WiText.h2.copy(color = WiCss.black), maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                    GoldPill(birthday.smartCountdownText())
                    if (showDismiss) {
                        IconButton(onClick = onDismiss, modifier = Modifier.size(28.dp).padding(start = 4.dp)) {
                            Icon(Icons.Rounded.Close, contentDescription = "Ocultar ejemplo", tint = WiCss.primary, modifier = Modifier.size(16.dp))
                        }
                    }
                }
                Text(
                    birthday.nota.ifBlank { if (birthday.daysUntil() == 0L) "Es momento de enviar un detalle" else "Fecha especial guardada" },
                    style = WiText.body.copy(color = WiCss.text500),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 3.dp),
                )
                Text("${birthday.dia} ${monthShort(birthday.mes)}", style = WiText.small.copy(color = WiCss.text300), modifier = Modifier.padding(top = 2.dp))
            }
        }
    }
}

@Composable
private fun CakeAvatar() {
    Box(
        modifier = Modifier
            .size(58.dp)
            .clip(CircleShape)
            .background(WiCss.bgSoft)
            .border(2.dp, WiCss.gold, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Box(Modifier.size(48.dp).clip(CircleShape).background(WiCss.gold.copy(alpha = 0.20f)), contentAlignment = Alignment.Center) {
            Icon(Icons.Rounded.Cake, contentDescription = null, tint = WiCss.primary, modifier = Modifier.size(27.dp))
        }
    }
}

@Composable
fun CumplesPage(state: CumpleWiiUiState, viewModel: CumpleWiiViewModel) {
    var query by remember { mutableStateOf("") }
    var editing by remember { mutableStateOf<Birthday?>(null) }
    var deleting by remember { mutableStateOf<Birthday?>(null) }
    var dismissedDemoNames by remember { mutableStateOf<Set<String>>(emptySet()) }
    val today = LocalDate.now()
    val filtered = state.birthdays
        .sortedBy { it.daysUntil(today) }
        .filter { it.nombre.contains(query, ignoreCase = true) || it.nota.contains(query, ignoreCase = true) }
    val showingDemo = !state.birthdaysLoading && state.birthdays.isEmpty() && query.isBlank()
    val demoBirthdays = demoCumples(today).filterNot { it.nombre in dismissedDemoNames }
    val visibleBirthdays = if (showingDemo) demoBirthdays else filtered

    Box(Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, top = 28.dp, end = 20.dp, bottom = 104.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            item {
                Column {
                    Text("Cumples", style = WiText.display.copy(color = WiCss.black))
                    Text("Organiza las fechas de tu gente especial.", style = WiText.body.copy(color = WiCss.text500), modifier = Modifier.padding(top = 4.dp))
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    BirthdaySearchField(query = query, onQueryChange = { query = it }, modifier = Modifier.weight(1f))
                    IconButton(
                        onClick = {
                            val now = LocalDate.now()
                            editing = Birthday(dia = now.dayOfMonth, mes = now.monthValue)
                        },
                        modifier = Modifier.size(56.dp).clip(RoundedCornerShape(18.dp)).background(WiCss.gradGold),
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = "Agregar cumplea\u00f1os", tint = WiCss.black, modifier = Modifier.size(28.dp))
                    }
                }
            }
            if (visibleBirthdays.isEmpty() && !state.birthdaysLoading) {
                item {
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        EmptyState(
                            message = if (query.isBlank()) "Crea tu primer cumplea\u00f1os." else "No encontramos resultados.",
                            icon = Icons.Rounded.Person,
                            actionText = "A\u00f1adir cumplea\u00f1os",
                            onAction = {
                                val now = LocalDate.now()
                                editing = Birthday(dia = now.dayOfMonth, mes = now.monthValue)
                            },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            } else {
                if (showingDemo) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            GoldPill("Ejemplos para empezar")
                            Spacer(Modifier.weight(1f))
                            if (demoBirthdays.isNotEmpty()) {
                                Text(
                                    "Limpiar ejemplos",
                                    style = WiText.small.copy(color = WiCss.primary, fontWeight = FontWeight.Bold),
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(999.dp))
                                        .background(WiCss.white.copy(alpha = 0.48f))
                                        .border(1.dp, WiCss.goldSoft.copy(alpha = 0.7f), RoundedCornerShape(999.dp))
                                        .clickable { dismissedDemoNames = demoCumples(today).map { it.nombre }.toSet() }
                                        .padding(horizontal = 12.dp, vertical = 7.dp),
                                )
                            }
                        }
                    }
                }
                items(visibleBirthdays, key = { it.id.ifBlank { it.nombre + it.fechaTexto + it.nota } }) { birthday ->
                    CumpleListCard(
                        birthday = birthday,
                        onOpenDetails = { editing = birthday },
                        onEdit = { editing = birthday },
                        onDelete = { if (birthday.id.isNotBlank()) deleting = birthday },
                        onTogglePin = { if (!showingDemo) viewModel.saveBirthday(birthday.copy(pin = !birthday.pin)) },
                        isDemo = showingDemo,
                    )
                }
                item {
                    AddContactPlaceholder(onClick = {
                        val now = LocalDate.now()
                        editing = Birthday(dia = now.dayOfMonth, mes = now.monthValue)
                    })
                }
            }
        }
    }

    if (editing != null) {
        BirthdaySheet(
            birthday = editing ?: Birthday(),
            onDismiss = { editing = null },
            onSave = {
                viewModel.saveBirthday(it)
                editing = null
            },
        )
    }

    deleting?.let { birthday ->
        DeleteBirthdayDialog(
            birthday = birthday,
            onDismiss = { deleting = null },
            onConfirm = {
                viewModel.deleteBirthday(birthday)
                deleting = null
            },
        )
    }

}

@Composable
fun MesesPage(state: CumpleWiiUiState, viewModel: CumpleWiiViewModel) {
    val today = LocalDate.now()
    var visibleMonth by remember { mutableStateOf(YearMonth.now()) }
    var selectedDay by remember { mutableStateOf<Int?>(null) }
    var editing by remember { mutableStateOf<Birthday?>(null) }
    val monthBirthdays = state.birthdays
        .filter { it.mes == visibleMonth.monthValue }
        .sortedWith(compareBy<Birthday> { it.dia }.thenBy { it.nombre.lowercase() })
    val selectedBirthdays = selectedDay?.let { day -> monthBirthdays.filter { it.dia == day } } ?: monthBirthdays
    val monthName = visibleMonth.month.getDisplayName(TextStyle.FULL, Locale("es")).replaceFirstChar { it.uppercase() }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, top = 28.dp, end = 20.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item {
            Column {
                Text("Meses", style = WiText.display.copy(color = WiCss.black))
                Text("Mira tus cumpleaños por calendario.", style = WiText.body.copy(color = WiCss.text500), modifier = Modifier.padding(top = 4.dp))
            }
        }
        item {
            MonthNavigator(
                visibleMonth = visibleMonth,
                onPrevious = {
                    visibleMonth = visibleMonth.minusMonths(1)
                    selectedDay = null
                },
                onNext = {
                    visibleMonth = visibleMonth.plusMonths(1)
                    selectedDay = null
                },
            )
        }
        item {
            BirthdayCalendar(
                visibleMonth = visibleMonth,
                today = today,
                birthdays = monthBirthdays,
                selectedDay = selectedDay,
                onSelectDay = { day -> selectedDay = if (selectedDay == day) null else day },
            )
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Text(
                    selectedDay?.let { "Cumples del $it de $monthName" } ?: "Cumples de $monthName",
                    style = WiText.h2.copy(color = WiCss.primary),
                    modifier = Modifier.weight(1f),
                )
                if (selectedDay != null) {
                    Text(
                        "VER MES",
                        style = WiText.label.copy(color = WiCss.primary, fontWeight = FontWeight.Bold),
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(WiCss.white.copy(alpha = 0.42f))
                            .border(1.dp, WiCss.goldSoft.copy(alpha = 0.70f), RoundedCornerShape(999.dp))
                            .clickable { selectedDay = null }
                            .padding(horizontal = 12.dp, vertical = 7.dp),
                    )
                }
            }
        }
        if (selectedBirthdays.isEmpty()) {
            item {
                EmptyState(
                    message = selectedDay?.let { "Sin cumples para este día." } ?: "Sin cumples este mes.",
                    icon = Icons.Rounded.CalendarMonth,
                    actionText = "Añadir cumpleaños",
                    onAction = {
                        val day = selectedDay ?: today.dayOfMonth
                        editing = Birthday(dia = day.coerceIn(1, visibleMonth.lengthOfMonth()), mes = visibleMonth.monthValue, anio = visibleMonth.year)
                    },
                )
            }
        } else {
            items(selectedBirthdays, key = { it.id.ifBlank { it.nombre + it.fechaTexto + it.nota } }) { birthday ->
                MonthBirthdayCard(birthday = birthday, visibleMonth = visibleMonth, onClick = { editing = birthday })
            }
        }
    }

    if (editing != null) {
        BirthdaySheet(
            birthday = editing ?: Birthday(),
            onDismiss = { editing = null },
            onSave = {
                viewModel.saveBirthday(it)
                editing = null
            },
        )
    }
}

@Composable
private fun BirthdaySearchField(query: String, onQueryChange: (String) -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = WiCss.white.copy(alpha = 0.50f)),
        border = BorderStroke(1.dp, WiCss.goldSoft.copy(alpha = 0.95f)),
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Icon(Icons.Rounded.Search, contentDescription = null, tint = WiCss.gray, modifier = Modifier.size(24.dp))
            androidx.compose.material3.TextField(
                value = query,
                onValueChange = onQueryChange,
                placeholder = { Text("Buscar cumplea\u00f1ero...", style = WiText.body.copy(color = WiCss.gray.copy(alpha = 0.70f))) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                textStyle = WiText.body.copy(color = WiCss.black),
                colors = androidx.compose.material3.TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = WiCss.primary,
                ),
            )
            if (query.isNotBlank()) {
                IconButton(onClick = { onQueryChange("") }, modifier = Modifier.size(28.dp)) {
                    Icon(Icons.Rounded.Close, contentDescription = "Limpiar búsqueda", tint = WiCss.gray, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
private fun CumpleListCard(birthday: Birthday, onOpenDetails: () -> Unit, onEdit: () -> Unit, onDelete: () -> Unit, onTogglePin: () -> Unit, isDemo: Boolean = false) {
    val days = birthday.daysUntil()
    val isUrgent = days in 0..3
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onOpenDetails),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = WiCss.white.copy(alpha = 0.58f)),
        border = BorderStroke(if (isUrgent) 1.2.dp else 1.dp, if (isUrgent) WiCss.gold else WiCss.goldSoft.copy(alpha = 0.36f)),
    ) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                CumpleAvatar(birthday)
                Column(Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.Top) {
                        Column(Modifier.weight(1f)) {
                            Text(birthday.nombre.ifBlank { "Sin nombre" }, style = WiText.h2.copy(color = WiCss.black), maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 2.dp)) {
                                Icon(Icons.Rounded.Cake, contentDescription = null, tint = WiCss.primary, modifier = Modifier.size(16.dp))
                                Text(birthday.longDateText(), style = WiText.small.copy(color = WiCss.primary, fontWeight = FontWeight.SemiBold), modifier = Modifier.padding(start = 5.dp))
                            }
                        }
                        BirthdayStatusPill(birthday.smartCountdownText(), urgent = isUrgent)
                    }
                }
            }

            if (birthday.nota.isBlank()) {
                Text("Sin notas a\u00fan.", style = WiText.body.copy(color = WiCss.text500))
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(WiCss.surfaceHigh.copy(alpha = 0.72f))
                        .border(1.dp, WiCss.goldSoft.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                ) {
                    Text("\"${birthday.nota}\"", style = WiText.body.copy(color = WiCss.text500), maxLines = 2, overflow = TextOverflow.Ellipsis)
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                IconButton(onClick = onTogglePin, modifier = Modifier.size(34.dp)) {
                    Icon(
                        if (birthday.pin) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        contentDescription = "Pin",
                        tint = if (birthday.pin) parseColor("#FF5C69", WiCss.error) else WiCss.primary.copy(alpha = 0.76f),
                        modifier = Modifier.size(21.dp),
                    )
                }
                if (!isDemo && birthday.id.isNotBlank()) {
                    IconButton(onClick = onDelete, modifier = Modifier.size(34.dp)) {
                        Icon(Icons.Rounded.Delete, contentDescription = "Borrar", tint = WiCss.gray.copy(alpha = 0.78f), modifier = Modifier.size(20.dp))
                    }
                }
                IconButton(onClick = onEdit, modifier = Modifier.size(34.dp)) {
                    Icon(Icons.Rounded.Edit, contentDescription = "Editar", tint = WiCss.primary.copy(alpha = 0.86f), modifier = Modifier.size(22.dp))
                }
                Spacer(Modifier.weight(1f))
                if (isDemo) {
                    Text("Ejemplo", style = WiText.label.copy(color = WiCss.primary, fontWeight = FontWeight.Bold))
                }
                Text(
                    if (birthday.nota.isBlank()) "A\u00f1adir nota  +" else "Ver detalles  \u203a",
                    style = WiText.small.copy(color = WiCss.primary, fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(start = 8.dp).clickable(onClick = onOpenDetails),
                )
            }
        }
    }
}

@Composable
private fun CumpleAvatar(birthday: Birthday) {
    val color = parseColor(birthday.avatarColor, WiCss.gold)
    val textColor = if (color.luminance() > 0.58f) WiCss.primary else WiCss.white
    val coverRes = coverResForKey(birthday.avatarCover)
    Box(
        modifier = Modifier
            .size(56.dp)
            .clip(CircleShape)
            .background(color.copy(alpha = 0.86f))
            .border(2.dp, WiCss.white, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        if (birthday.avatarUrl.isNotBlank()) {
            AsyncImage(
                model = birthday.avatarUrl,
                contentDescription = birthday.nombre,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().clip(CircleShape),
            )
        } else if (coverRes != null) {
            Image(
                painter = painterResource(coverRes),
                contentDescription = birthday.nombre,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().clip(CircleShape),
            )
        } else {
            Text(birthday.inicialesShow, style = WiText.h2.copy(color = textColor, fontWeight = FontWeight.Bold), maxLines = 1)
        }
    }
}

private fun coverResForKey(key: String): Int? = when (key.trim()) {
    "cover_dulce_01" -> R.drawable.cover_dulce_01
    "cover_dulce_02" -> R.drawable.cover_dulce_02
    "cover_cielo_01" -> R.drawable.cover_cielo_01
    "cover_cielo_02" -> R.drawable.cover_cielo_02
    "cover_paz_01" -> R.drawable.cover_paz_01
    "cover_paz_02" -> R.drawable.cover_paz_02
    "cover_oro_01" -> R.drawable.cover_oro_01
    "cover_oro_02" -> R.drawable.cover_oro_02
    "cover_mora_01" -> R.drawable.cover_mora_01
    "cover_mora_02" -> R.drawable.cover_mora_02
    "cover_futuro_01" -> R.drawable.cover_futuro_01
    "cover_futuro_02" -> R.drawable.cover_futuro_02
    else -> null
}

@Composable
private fun BirthdayStatusPill(text: String, urgent: Boolean) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(if (urgent) WiCss.errorContainer else WiCss.goldSoft.copy(alpha = 0.45f))
            .border(1.dp, if (urgent) WiCss.error.copy(alpha = 0.35f) else WiCss.goldSoft.copy(alpha = 0.1f), RoundedCornerShape(999.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp),
    ) {
        Text(text, style = WiText.small.copy(color = if (urgent) WiCss.error else WiCss.primary, fontWeight = FontWeight.Bold), maxLines = 1)
    }
}

@Composable
private fun AddContactPlaceholder(onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().height(116.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(1.dp, WiCss.goldSoft.copy(alpha = 0.70f)),
    ) {
        Column(
            modifier = Modifier.fillMaxSize().background(WiCss.white.copy(alpha = 0.20f)).padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box(Modifier.size(48.dp).clip(CircleShape).border(2.dp, WiCss.goldSoft, CircleShape), contentAlignment = Alignment.Center) {
                Icon(Icons.Rounded.Person, contentDescription = null, tint = WiCss.primary, modifier = Modifier.size(25.dp))
            }
            Text("A\u00d1ADIR CONTACTO", style = WiText.label.copy(color = WiCss.gray, fontWeight = FontWeight.Bold), modifier = Modifier.padding(top = 10.dp))
        }
    }
}

private fun demoCumples(today: LocalDate): List<Birthday> =
    listOf(
        Birthday(nombre = "Luc\u00eda Fern\u00e1ndez", dia = today.dayOfMonth, mes = today.monthValue, nota = "Le encantan los tulipanes blancos.", pin = false, avatarColor = "#FF5C69", avatarColorNombre = "Dulce"),
        Birthday(nombre = "Mar\u00eda L\u00f3pez", dia = today.plusDays(12).dayOfMonth, mes = today.plusDays(12).monthValue),
        Birthday(nombre = "Abuelo Pedro", dia = today.plusDays(28).dayOfMonth, mes = today.plusDays(28).monthValue, nota = "Llamar por la ma\u00f1ana.", pin = false, avatarColor = "#0EBEFF", avatarColorNombre = "Cielo"),
    )

private fun Birthday.longDateText(): String {
    val monthName = Month.of(mes.coerceIn(1, 12)).getDisplayName(TextStyle.FULL, Locale("es")).replaceFirstChar { it.uppercase() }
    return "$dia de $monthName"
}

private fun String.prettyCountdown(): String =
    replace("Manana", "Mañana").replace("dias", "días")

private fun Birthday.smartCountdownText(from: LocalDate = LocalDate.now()): String {
    val days = daysUntil(from)
    if (days == 0L) return "Hoy"
    if (days == 1L) return "Mañana"
    if (days <= 30L) return "Faltan $days días"
    val period = Period.between(from, nextDate(from))
    val months = period.years * 12 + period.months
    val dayPart = period.days
    return buildString {
        append("Faltan ")
        if (months > 0) append("$months ${if (months == 1) "mes" else "meses"}")
        if (months > 0 && dayPart > 0) append(" y ")
        if (dayPart > 0) append("$dayPart ${if (dayPart == 1) "día" else "días"}")
    }.ifBlank { "Faltan $days días" }
}

private data class CountdownParts(val days: Long, val hours: Long, val minutes: Long, val seconds: Long)

private fun Birthday.countdownParts(now: LocalDateTime = LocalDateTime.now()): CountdownParts {
    val target = nextDate(now.toLocalDate()).atStartOfDay()
    val duration = Duration.between(now, target).coerceAtLeast(Duration.ZERO)
    val totalSeconds = duration.seconds
    return CountdownParts(
        days = totalSeconds / 86_400,
        hours = (totalSeconds % 86_400) / 3_600,
        minutes = (totalSeconds % 3_600) / 60,
        seconds = totalSeconds % 60,
    )
}

private fun parseColor(hex: String, fallback: Color): Color =
    runCatching { Color(android.graphics.Color.parseColor(hex)) }.getOrDefault(fallback)

@Composable
private fun MonthNavigator(visibleMonth: YearMonth, onPrevious: () -> Unit, onNext: () -> Unit) {
    val monthName = visibleMonth.month.getDisplayName(TextStyle.FULL, Locale("es")).replaceFirstChar { it.uppercase() }
    Card(
        modifier = Modifier.fillMaxWidth().height(72.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = WiCss.white.copy(alpha = 0.36f)),
        border = BorderStroke(1.dp, WiCss.goldSoft.copy(alpha = 0.95f)),
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            IconButton(onClick = onPrevious, modifier = Modifier.size(44.dp).clip(CircleShape).background(WiCss.white.copy(alpha = 0.24f))) {
                Icon(Icons.Rounded.ChevronLeft, contentDescription = "Mes anterior", tint = WiCss.primary, modifier = Modifier.size(28.dp))
            }
            Text("$monthName ${visibleMonth.year}", style = WiText.h2.copy(color = WiCss.primary, fontWeight = FontWeight.Bold))
            IconButton(onClick = onNext, modifier = Modifier.size(44.dp).clip(CircleShape).background(WiCss.white.copy(alpha = 0.24f))) {
                Icon(Icons.Rounded.ChevronRight, contentDescription = "Mes siguiente", tint = WiCss.primary, modifier = Modifier.size(28.dp))
            }
        }
    }
}

@Composable
private fun BirthdayCalendar(
    visibleMonth: YearMonth,
    today: LocalDate,
    birthdays: List<Birthday>,
    selectedDay: Int?,
    onSelectDay: (Int) -> Unit,
) {
    val days = remember(visibleMonth) { calendarDaysFor(visibleMonth) }
    val birthdayDays = birthdays.groupBy { it.dia }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = WiCss.white.copy(alpha = 0.34f)),
        border = BorderStroke(1.dp, WiCss.goldSoft.copy(alpha = 0.95f)),
    ) {
        Column(Modifier.padding(horizontal = 14.dp, vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(Modifier.fillMaxWidth()) {
                listOf("LU", "MA", "MI", "JU", "VI", "SA", "DO").forEach { label ->
                    Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        Text(label, style = WiText.label.copy(color = WiCss.gray, fontWeight = FontWeight.Bold))
                    }
                }
            }
            days.chunked(7).forEach { week ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    week.forEach { day ->
                        CalendarDayCell(
                            date = day,
                            visibleMonth = visibleMonth,
                            today = today,
                            birthdayCount = birthdayDays[day.dayOfMonth].orEmpty().size.takeIf { day.monthValue == visibleMonth.monthValue } ?: 0,
                            selected = selectedDay == day.dayOfMonth && day.monthValue == visibleMonth.monthValue,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                if (day.monthValue == visibleMonth.monthValue) onSelectDay(day.dayOfMonth)
                            },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CalendarDayCell(
    date: LocalDate,
    visibleMonth: YearMonth,
    today: LocalDate,
    birthdayCount: Int,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    val inMonth = date.monthValue == visibleMonth.monthValue
    val isToday = date == today
    val shape = RoundedCornerShape(10.dp)
    Box(
        modifier = modifier
            .height(48.dp)
            .clip(shape)
            .background(
                when {
                    selected -> WiCss.gold.copy(alpha = 0.16f)
                    isToday && inMonth -> WiCss.white.copy(alpha = 0.44f)
                    else -> Color.Transparent
                }
            )
            .border(
                width = if (selected || (isToday && inMonth)) 1.5.dp else 0.dp,
                color = if (selected) WiCss.gold else WiCss.goldSoft.copy(alpha = 0.88f),
                shape = shape,
            )
            .clickable(enabled = inMonth, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            date.dayOfMonth.toString(),
            style = WiText.body.copy(
                color = if (inMonth) WiCss.black else WiCss.grayLight.copy(alpha = 0.55f),
                fontWeight = if (selected || isToday) FontWeight.SemiBold else FontWeight.Normal,
            ),
        )
        if (birthdayCount > 0 && inMonth) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 5.dp)
                    .size(if (birthdayCount > 1) 6.dp else 4.dp)
                    .clip(CircleShape)
                    .background(WiCss.primary),
            )
        }
    }
}

@Composable
private fun MonthBirthdayCard(birthday: Birthday, visibleMonth: YearMonth, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = WiCss.white.copy(alpha = 0.42f)),
        border = BorderStroke(1.dp, WiCss.goldSoft.copy(alpha = 0.92f)),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            CumpleAvatar(birthday)
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(birthday.nombre.ifBlank { "Sin nombre" }, style = WiText.h2.copy(color = WiCss.black), maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(birthday.calendarListDateText(visibleMonth), style = WiText.body.copy(color = WiCss.text500), maxLines = 1, overflow = TextOverflow.Ellipsis)
                if (birthday.nota.isNotBlank()) {
                    Text(birthday.nota, style = WiText.small.copy(color = WiCss.text300), maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(birthday.dia.toString().padStart(2, '0'), style = WiText.h1.copy(color = WiCss.primary, fontWeight = FontWeight.Bold, fontSize = 32.sp, lineHeight = 34.sp))
                Text(visibleMonth.month.getDisplayName(TextStyle.SHORT, Locale("es")).replace(".", "").uppercase(), style = WiText.label.copy(color = WiCss.gray))
            }
        }
    }
}

private fun calendarDaysFor(month: YearMonth): List<LocalDate> {
    val first = month.atDay(1)
    val start = first.minusDays((first.dayOfWeek.value - 1).toLong())
    val cells = (((first.dayOfWeek.value - 1) + month.lengthOfMonth() + 6) / 7) * 7
    return (0 until cells).map { start.plusDays(it.toLong()) }
}

private fun Birthday.calendarListDateText(visibleMonth: YearMonth): String {
    val date = runCatching { LocalDate.of(visibleMonth.year, mes.coerceIn(1, 12), dia.coerceIn(1, visibleMonth.lengthOfMonth())) }.getOrNull()
    val weekday = date?.dayOfWeek?.getDisplayName(TextStyle.FULL, Locale("es"))?.replaceFirstChar { it.uppercase() }.orEmpty()
    val monthName = visibleMonth.month.getDisplayName(TextStyle.FULL, Locale("es")).replaceFirstChar { it.uppercase() }
    return "$weekday, $dia de $monthName"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BirthdayReadSheet(birthday: Birthday, onDismiss: () -> Unit) {
    var now by remember { mutableStateOf(LocalDateTime.now()) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val parts = birthday.countdownParts(now)

    LaunchedEffect(birthday.id, birthday.nombre, birthday.fechaTexto) {
        while (true) {
            now = LocalDateTime.now()
            delay(1_000)
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = WiCss.cream,
        scrimColor = WiCss.black.copy(alpha = 0.16f),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        dragHandle = {
            Box(
                Modifier
                    .padding(top = 10.dp, bottom = 6.dp)
                    .size(width = 44.dp, height = 5.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(WiCss.grayLight.copy(alpha = 0.78f)),
            )
        },
    ) {
        LazyColumn(
            contentPadding = PaddingValues(start = 22.dp, end = 22.dp, bottom = 30.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(36.dp).clip(CircleShape).background(WiCss.white.copy(alpha = 0.66f)),
                    ) {
                        Icon(Icons.Rounded.Close, "Cerrar", tint = WiCss.gray, modifier = Modifier.size(18.dp))
                    }
                }
            }
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = parseColor(birthday.avatarColor, WiCss.gold).copy(alpha = 0.10f)),
                    border = BorderStroke(1.dp, parseColor(birthday.avatarColor, WiCss.gold).copy(alpha = 0.68f)),
                ) {
                    Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        CumpleAvatar(birthday)
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(birthday.nombre.ifBlank { "Sin nombre" }, style = WiText.h1.copy(color = WiCss.black), maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("${birthday.relacion.ifBlank { "Persona especial" }.replaceFirstChar { it.uppercase() }} - ${birthday.fechaTexto}", style = WiText.body.copy(color = WiCss.primary, fontWeight = FontWeight.Bold))
                            if (birthday.nota.isNotBlank()) Text(birthday.nota, style = WiText.small.copy(color = WiCss.text500), maxLines = 2, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = WiCss.white.copy(alpha = 0.42f)),
                    border = BorderStroke(1.dp, WiCss.goldSoft.copy(alpha = 0.85f)),
                ) {
                    Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Cuenta regresiva", style = WiText.h2.copy(color = WiCss.black))
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            CountdownBox(parts.days.toString().padStart(2, '0'), "Días", Modifier.weight(1f))
                            CountdownBox(parts.hours.toString().padStart(2, '0'), "Horas", Modifier.weight(1f))
                            CountdownBox(parts.minutes.toString().padStart(2, '0'), "Min", Modifier.weight(1f))
                            CountdownBox(parts.seconds.toString().padStart(2, '0'), "Seg", Modifier.weight(1f))
                        }
                        Text(birthday.smartCountdownText(now.toLocalDate()), style = WiText.body.copy(color = WiCss.primary, fontWeight = FontWeight.Bold))
                    }
                }
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (birthday.telefono.isNotBlank()) DetailLine("Celular", birthday.telefono)
                    if (birthday.ideasRegalo.isNotBlank()) DetailLine("Ideas de regalo", birthday.ideasRegalo)
                    if (birthday.nota.isNotBlank()) DetailLine("Nota", birthday.nota)
                }
            }
        }
    }
}

@Composable
private fun CountdownBox(value: String, label: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .height(76.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(WiCss.gradGold)
            .border(1.dp, WiCss.goldSoft.copy(alpha = 0.86f), RoundedCornerShape(18.dp))
            .padding(8.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, style = WiText.h1.copy(color = WiCss.black, fontWeight = FontWeight.Bold, fontSize = 24.sp), maxLines = 1)
            Text(label, style = WiText.tiny.copy(color = WiCss.primary, fontWeight = FontWeight.Bold), maxLines = 1)
        }
    }
}

@Composable
private fun DetailLine(label: String, value: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(WiCss.white.copy(alpha = 0.38f))
            .border(1.dp, WiCss.goldSoft.copy(alpha = 0.58f), RoundedCornerShape(16.dp))
            .padding(14.dp),
    ) {
        Text(label, style = WiText.small.copy(color = WiCss.text500, fontWeight = FontWeight.Bold))
        Text(value, style = WiText.body.copy(color = WiCss.black), modifier = Modifier.padding(top = 3.dp))
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MonthCard(month: Int, birthdays: List<Birthday>) {
    GlassCard(intensity = 0.55f) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Text(Month.of(month).getDisplayName(TextStyle.FULL, Locale("es")).replaceFirstChar { it.uppercase() }, style = WiText.h3, modifier = Modifier.weight(1f))
            AssistChip(onClick = {}, label = { Text("${birthdays.size}") }, leadingIcon = { Icon(Icons.Rounded.Today, contentDescription = null, modifier = Modifier.size(16.dp)) })
        }
        Spacer(Modifier.height(10.dp))
        if (birthdays.isEmpty()) {
            Text("Sin cumplea\u00f1os guardados.", style = WiText.small)
        } else {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                birthdays.forEach { birthday ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(WiCss.white.copy(alpha = 0.56f))
                            .padding(horizontal = 10.dp, vertical = 7.dp),
                    ) {
                        Text("${birthday.dia} - ${birthday.nombre}", style = WiText.small.copy(fontWeight = FontWeight.SemiBold))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BirthdaySheet(birthday: Birthday, onDismiss: () -> Unit, onSave: (Birthday) -> Unit) {
    var nombre by remember(birthday.id) { mutableStateOf(birthday.nombre) }
    var fecha by remember(birthday.id) { mutableStateOf(birthday.sheetDateText()) }
    var relacion by remember(birthday.id) { mutableStateOf(birthday.relacion.ifBlank { "Mam\u00e1" }.replaceFirstChar { it.uppercase() }) }
    var telefono by remember(birthday.id) { mutableStateOf(birthday.telefono) }
    var nota by remember(birthday.id) { mutableStateOf(birthday.nota) }
    var avatar by remember(birthday.id) { mutableStateOf(birthday.avatarUrl) }
    var ideasRegalo by remember(birthday.id) { mutableStateOf(birthday.ideasRegalo) }
    var pin by remember(birthday.id) { mutableStateOf(birthday.pin) }
    var selectedColor by remember(birthday.id) { mutableStateOf(birthday.avatarColor.ifBlank { Birthday.colorForName(birthday.nombre).first }) }
    var selectedColorName by remember(birthday.id) { mutableStateOf(birthday.avatarColorNombre.ifBlank { Birthday.colorForName(birthday.nombre).second }) }
    var colorTouched by remember(birthday.id) { mutableStateOf(birthday.id.isNotBlank() && birthday.avatarColor.isNotBlank()) }
    var showDatePicker by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    val isEditing = birthday.id.isNotBlank()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val datePickerState = rememberDatePickerState(initialSelectedDateMillis = birthday.toPickerMillis())

    LaunchedEffect(nombre, colorTouched) {
        if (!colorTouched) {
            val autoColor = Birthday.colorForName(nombre)
            selectedColor = autoColor.first
            selectedColorName = autoColor.second
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = WiCss.cream,
        scrimColor = WiCss.black.copy(alpha = 0.16f),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        dragHandle = {
            Box(
                Modifier
                    .padding(top = 10.dp, bottom = 6.dp)
                    .size(width = 44.dp, height = 5.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(WiCss.grayLight.copy(alpha = 0.78f)),
            )
        },
    ) {
        LazyColumn(
            contentPadding = PaddingValues(start = 22.dp, end = 22.dp, bottom = 26.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(36.dp).clip(CircleShape).background(WiCss.white.copy(alpha = 0.66f)),
                    ) {
                        Icon(Icons.Rounded.Close, "Cerrar", tint = WiCss.gray, modifier = Modifier.size(18.dp))
                    }
                }
            }
            item {
                BirthdaySheetPreview(
                    nombre = nombre,
                    relacion = relacion,
                    fecha = fecha,
                    nota = normalizeNote(nota),
                    avatarUrl = avatar,
                    avatarCover = birthday.avatarCover,
                    colorHex = selectedColor,
                )
            }
            item {
                SheetField(nombre, { nombre = it }, "Nombre Completo", "Sof\u00eda Orozco", capitalization = KeyboardCapitalization.Words)
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.Top) {
                    SheetField(
                        value = fecha,
                        onValueChange = { fecha = it.filter { char -> char.isDigit() || char == '/' || char == '-' }.take(10) },
                        label = "Fecha",
                        placeholder = "19/05/2026",
                        modifier = Modifier.weight(1f),
                        trailingIcon = {
                            IconButton(onClick = { showDatePicker = true }, modifier = Modifier.size(40.dp)) {
                                Icon(Icons.Rounded.Event, contentDescription = "Seleccionar fecha", tint = WiCss.gray, modifier = Modifier.size(20.dp))
                            }
                        },
                    )
                    SheetField(relacion, { relacion = it }, "Relaci\u00f3n", "Mam\u00e1", modifier = Modifier.weight(0.9f), capitalization = KeyboardCapitalization.Words)
                }
            }
            item { SheetField(nota, { nota = it }, "Notas (Opcional)", "Cosas que le gustan", minLines = 3) }
            item {
                ColorChooser(
                    selectedColor = selectedColor,
                    onSelect = { hex, name ->
                        selectedColor = hex
                        selectedColorName = name
                        colorTouched = true
                    },
                )
            }
            if (isEditing) {
                item {
                    Text(
                        "Más detalles",
                        style = WiText.h3.copy(color = WiCss.black, fontWeight = FontWeight.Bold),
                        modifier = Modifier.fillMaxWidth().padding(top = 10.dp, bottom = 4.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    )
                }
                item {
                    SheetField(
                        avatar,
                        { avatar = it },
                        "Foto (.jpg, .png, .webp)",
                        "Pega un link .jpg, .png o .webp",
                        capitalization = KeyboardCapitalization.None,
                    )
                }
                item {
                    SheetField(
                        ideasRegalo,
                        { ideasRegalo = it },
                        "Ideas de regalo",
                        "flores, Biblia, cena familiar",
                        capitalization = KeyboardCapitalization.Sentences,
                    )
                }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.Top) {
                        SheetField(
                            telefono,
                            { telefono = it.filter { char -> char.isDigit() || char in listOf('+', ' ', '-', '(', ')') }.take(24) },
                            "Celular",
                            "Para llamar ese día",
                            modifier = Modifier.weight(1f),
                            trailingIcon = { Icon(Icons.Rounded.Phone, contentDescription = null, tint = WiCss.gray, modifier = Modifier.size(20.dp)) },
                            capitalization = KeyboardCapitalization.None,
                        )
                        FavoriteToggle(pin = pin, onToggle = { pin = !pin }, modifier = Modifier.weight(1f))
                    }
                }
            }
            error?.let { message ->
                item { Text(message, style = WiText.small.copy(color = WiCss.error)) }
            }
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .shadow(12.dp, RoundedCornerShape(18.dp), ambientColor = WiCss.gold.copy(alpha = 0.13f), spotColor = WiCss.gold.copy(alpha = 0.20f))
                        .clickable {
                            val parsedDate = parseSheetDate(fecha)
                            if (nombre.isBlank() || parsedDate == null) {
                                error = "Completa nombre y fecha v\u00e1lida"
                                return@clickable
                            }
                            onSave(
                                birthday.copy(
                                    nombre = normalizePersonName(nombre),
                                    dia = parsedDate.dayOfMonth,
                                    mes = parsedDate.monthValue,
                                    anio = parsedDate.year,
                                    relacion = normalizeRelation(relacion),
                                    telefono = if (isEditing) telefono else birthday.telefono,
                                    nota = normalizeNote(nota),
                                    avatar = if (isEditing) avatar else birthday.avatar,
                                    foto = if (isEditing) avatar else birthday.foto,
                                    avatarColor = selectedColor,
                                    avatarColorNombre = selectedColorName,
                                    ideasRegalo = if (isEditing) ideasRegalo else birthday.ideasRegalo,
                                    pin = if (isEditing) pin else birthday.pin,
                                )
                            )
                        },
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                ) {
                    Row(Modifier.fillMaxSize().background(WiCss.gradGold), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                        Text(if (isEditing) "Guardar cambios" else "Guardar cumplea\u00f1os", style = WiText.h3.copy(color = WiCss.black, fontWeight = FontWeight.Bold))
                    }
                }
            }
        }
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    DatePickerFooterButton(
                        text = "Cancelar",
                        icon = Icons.Rounded.Close,
                        background = WiCss.gray.copy(alpha = 0.76f),
                        onClick = { showDatePicker = false },
                        modifier = Modifier.weight(1f),
                    )
                    DatePickerFooterButton(
                        text = "Elegir",
                        icon = Icons.Rounded.Check,
                        background = Color(0xFF2E7D32),
                        onClick = {
                            datePickerState.selectedDateMillis?.let { fecha = pickerMillisToText(it) }
                            showDatePicker = false
                        },
                        modifier = Modifier.weight(1f),
                    )
                }
            },
            dismissButton = {},
            colors = androidx.compose.material3.DatePickerDefaults.colors(containerColor = WiCss.cream),
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@Composable
private fun DatePickerFooterButton(text: String, icon: androidx.compose.ui.graphics.vector.ImageVector, background: Color, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(48.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = background),
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Icon(icon, contentDescription = null, tint = WiCss.white, modifier = Modifier.size(18.dp))
            Text(text, style = WiText.h3.copy(color = WiCss.white, fontWeight = FontWeight.Bold), modifier = Modifier.padding(start = 8.dp))
        }
    }
}

@Composable
private fun FavoriteToggle(pin: Boolean, onToggle: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(7.dp)) {
        Text("Favorito", style = WiText.small.copy(color = WiCss.text500, fontWeight = FontWeight.Bold))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .clip(RoundedCornerShape(15.dp))
                .background(if (pin) parseColor("#FF5C69", WiCss.error).copy(alpha = 0.14f) else WiCss.white.copy(alpha = 0.40f))
                .border(1.dp, if (pin) parseColor("#FF5C69", WiCss.error).copy(alpha = 0.55f) else WiCss.goldSoft.copy(alpha = 0.72f), RoundedCornerShape(15.dp))
                .clickable(onClick = onToggle)
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(if (pin) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder, contentDescription = null, tint = if (pin) parseColor("#FF5C69", WiCss.error) else WiCss.gray, modifier = Modifier.size(22.dp))
            Text(if (pin) "Fijado" else "Fijar", style = WiText.body.copy(color = WiCss.black, fontWeight = FontWeight.Medium), modifier = Modifier.padding(start = 9.dp))
        }
    }
}

@Composable
private fun SheetField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String = "",
    modifier: Modifier = Modifier,
    minLines: Int = 1,
    trailingIcon: (@Composable () -> Unit)? = null,
    capitalization: KeyboardCapitalization = KeyboardCapitalization.Sentences,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(7.dp)) {
        Text(label, style = WiText.small.copy(color = WiCss.text500, fontWeight = FontWeight.Bold))
        TextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, WiCss.goldSoft.copy(alpha = 0.72f), RoundedCornerShape(15.dp)),
            placeholder = {
                Text(placeholder, style = WiText.body.copy(color = WiCss.gray.copy(alpha = 0.55f)))
            },
            minLines = minLines,
            singleLine = minLines == 1,
            keyboardOptions = KeyboardOptions(capitalization = capitalization),
            textStyle = WiText.body.copy(color = WiCss.black, fontWeight = FontWeight.Medium),
            shape = RoundedCornerShape(15.dp),
            trailingIcon = trailingIcon,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = WiCss.white.copy(alpha = 0.52f),
                unfocusedContainerColor = WiCss.white.copy(alpha = 0.40f),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = WiCss.primary,
            ),
        )
    }
}

@Composable
private fun BirthdaySheetPreview(nombre: String, relacion: String, fecha: String, nota: String, avatarUrl: String, avatarCover: String, colorHex: String) {
    val color = parseColor(colorHex, WiCss.gold)
    val displayName = normalizePersonName(nombre).ifBlank { "Nuevo cumplea\u00f1os" }
    val displayRelation = normalizeRelation(relacion).replaceFirstChar { it.uppercase() }
    val initials = Birthday.buildInitials(displayName)
    val coverRes = coverResForKey(avatarCover)
    val textColor = if (color.luminance() > 0.58f) WiCss.primary else WiCss.white
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.10f)),
        border = BorderStroke(1.dp, color.copy(alpha = 0.78f)),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(13.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.92f))
                    .border(2.dp, WiCss.white, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                if (avatarUrl.isNotBlank()) {
                    AsyncImage(
                        model = avatarUrl,
                        contentDescription = displayName,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize().clip(CircleShape),
                    )
                } else if (coverRes != null) {
                    Image(
                        painter = painterResource(coverRes),
                        contentDescription = displayName,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize().clip(CircleShape),
                    )
                } else {
                    Text(initials, style = WiText.h2.copy(color = textColor, fontWeight = FontWeight.Bold), maxLines = 1)
                }
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(displayName, style = WiText.h2.copy(color = WiCss.black), maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(color.copy(alpha = 0.18f))
                            .border(1.dp, color.copy(alpha = 0.48f), RoundedCornerShape(999.dp))
                            .padding(7.dp),
                    ) {
                        Icon(Icons.Rounded.Cake, contentDescription = null, tint = color, modifier = Modifier.size(15.dp))
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(displayRelation, style = WiText.small.copy(color = WiCss.text500, fontWeight = FontWeight.Bold), maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text("-", style = WiText.small.copy(color = WiCss.text300))
                    Text(fecha, style = WiText.small.copy(color = WiCss.text500), maxLines = 1)
                }
                if (nota.isNotBlank()) {
                    Text(nota, style = WiText.small.copy(color = WiCss.text500), maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
        }
    }
}

@Composable
private fun ColorChooser(selectedColor: String, onSelect: (String, String) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top = 2.dp, bottom = 4.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        birthdayColorOptions().forEach { option ->
            Box(
                modifier = Modifier
                    .padding(horizontal = 7.dp)
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(parseColor(option.first, WiCss.gold))
                    .border(if (selectedColor.equals(option.first, true)) 3.dp else 0.dp, WiCss.white, CircleShape)
                    .clickable { onSelect(option.first, option.second) },
            )
        }
    }
}

private fun Birthday.sheetDateText(): String {
    val year = anio ?: LocalDate.now().year
    return "${dia.toString().padStart(2, '0')}/${mes.toString().padStart(2, '0')}/$year"
}

private fun Birthday.toPickerMillis(): Long =
    runCatching {
        LocalDate.of(anio ?: LocalDate.now().year, mes.coerceIn(1, 12), dia.coerceIn(1, 28))
            .atStartOfDay(ZoneOffset.UTC)
            .toInstant()
            .toEpochMilli()
    }.getOrDefault(System.currentTimeMillis())

private fun pickerMillisToText(millis: Long): String {
    val date = Instant.ofEpochMilli(millis).atZone(ZoneOffset.UTC).toLocalDate()
    return "${date.dayOfMonth.toString().padStart(2, '0')}/${date.monthValue.toString().padStart(2, '0')}/${date.year}"
}

private fun normalizePersonName(value: String): String =
    value.trim().split(Regex("\\s+")).joinToString(" ") { word ->
        word.lowercase().replaceFirstChar { it.uppercase() }
    }

private fun normalizeRelation(value: String): String {
    val clean = value.trim().lowercase()
    return when (clean) {
        "" -> "amigo"
        "mama", "mam\u00e1", "madre" -> "mam\u00e1"
        "papa", "pap\u00e1", "padre" -> "pap\u00e1"
        "tia", "t\u00eda" -> "t\u00eda"
        "tio", "t\u00edo" -> "t\u00edo"
        "abuela" -> "abuela"
        "abuelo" -> "abuelo"
        "novia" -> "novia"
        "novio" -> "novio"
        "esposa" -> "esposa"
        "esposo" -> "esposo"
        else -> clean.split(Regex("\\s+")).joinToString(" ") { it.replaceFirstChar { char -> char.uppercase() } }
    }
}

private fun normalizeNote(value: String): String =
    value.trim().replace(Regex("\\bdios\\b", RegexOption.IGNORE_CASE), "Dios")

private fun parseSheetDate(value: String): LocalDate? {
    val parts = value.trim().split("/", "-").mapNotNull { it.toIntOrNull() }
    if (parts.size < 2) return null
    val day = parts[0]
    val month = parts[1]
    val year = parts.getOrNull(2) ?: LocalDate.now().year
    return runCatching { LocalDate.of(year.coerceIn(1900, 2200), month, day) }.getOrNull()
}

private fun birthdayColorOptions(): List<Pair<String, String>> =
    listOf(
        "#FF5C69" to "Dulce",
        "#0EBEFF" to "Cielo",
        "#29C72E" to "Paz",
        "#FFDA34" to "Oro",
        "#7000FF" to "Mora",
        "#21273B" to "Futuro",
    )

private fun colorNameForHex(hex: String): String =
    birthdayColorOptions().firstOrNull { it.first.equals(hex, true) }?.second ?: "Oro"

@Composable
private fun DeleteBirthdayDialog(birthday: Birthday, onDismiss: () -> Unit, onConfirm: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Eliminar cumplea\u00f1os", style = WiText.h2.copy(color = WiCss.black)) },
        text = { Text("\u00bfSeguro que quieres eliminar a ${birthday.nombre}? Esta acci\u00f3n no se puede deshacer.", style = WiText.body) },
        confirmButton = {
            TextButton(onClick = onConfirm) { Text("Eliminar", color = WiCss.error, fontWeight = FontWeight.Bold) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Volver", color = WiCss.primary) }
        },
        containerColor = WiCss.cream,
        shape = RoundedCornerShape(24.dp),
    )
}
