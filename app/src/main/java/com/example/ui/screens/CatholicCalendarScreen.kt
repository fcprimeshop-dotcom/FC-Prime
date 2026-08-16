package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Church
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Today
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CatholicCalendarDay
import com.example.data.model.CatholicLentPeriod
import com.example.data.repository.CatholicCalendarManager
import java.util.Calendar

private val weekDaysInitials = listOf("Dom", "Seg", "Ter", "Qua", "Qui", "Sex", "Sáb")

private val monthsList = listOf(
    "Janeiro", "Fevereiro", "Março", "Abril",
    "Maio", "Junho", "Julho", "Agosto",
    "Setembro", "Outubro", "Novembro", "Dezembro"
)

@Composable
fun CatholicCalendarScreen(
    currentCalendarYear: Int = Calendar.getInstance().get(Calendar.YEAR),
    currentCalendarMonth: Int = Calendar.getInstance().get(Calendar.MONTH) + 1,
    scrollable: Boolean = true,
    onDateSelectedForLiturgy: (Calendar) -> Unit,
    onNavigateToLents: () -> Unit,
    modifier: Modifier = Modifier
) {
    var displayYear by remember { mutableIntStateOf(currentCalendarYear) }
    var displayMonth by remember { mutableIntStateOf(currentCalendarMonth) } // 1..12

    val daysInMonth = remember(displayYear, displayMonth) {
        CatholicCalendarManager.getCalendarDaysForMonth(displayYear, displayMonth)
    }

    val firstDayOfWeek = remember(displayYear, displayMonth) {
        val cal = Calendar.getInstance().apply {
            set(Calendar.YEAR, displayYear)
            set(Calendar.MONTH, displayMonth - 1)
            set(Calendar.DAY_OF_MONTH, 1)
        }
        cal.get(Calendar.DAY_OF_WEEK) // Calendar.SUNDAY = 1
    }

    var selectedDayData by remember(displayYear, displayMonth) {
        val today = Calendar.getInstance()
        val todayDay = today.get(Calendar.DAY_OF_MONTH)
        val initial = if (displayYear == today.get(Calendar.YEAR) && displayMonth == today.get(Calendar.MONTH) + 1) {
            daysInMonth.find { it.dayOfMonth == todayDay } ?: daysInMonth.firstOrNull()
        } else {
            daysInMonth.firstOrNull()
        }
        mutableStateOf(initial)
    }

    val season = remember(displayMonth) {
        CatholicCalendarManager.getLiturgicalSeasonForMonth(displayMonth)
    }

    val scrollState = rememberScrollState()

    val containerModifier = if (scrollable) {
        modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp)
            .verticalScroll(scrollState)
    } else {
        modifier
            .fillMaxWidth()
    }

    Column(
        modifier = containerModifier
    ) {
        Spacer(modifier = Modifier.height(12.dp))

        // Header Title
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                    modifier = Modifier.size(42.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Default.CalendarMonth,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Calendário Litúrgico & Quaresmas",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Datas santas, solenidades e períodos do ano",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Month Selector Bar (Navegação Mês a Mês)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("card_month_selector"),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = CardDefaults.outlinedCardBorder()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        if (displayMonth > 1) {
                            displayMonth--
                        } else {
                            displayMonth = 12
                            displayYear--
                        }
                    },
                    modifier = Modifier.testTag("btn_prev_month")
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Mês Anterior",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable {
                        displayYear = Calendar.getInstance().get(Calendar.YEAR)
                        displayMonth = Calendar.getInstance().get(Calendar.MONTH) + 1
                    }
                ) {
                    Text(
                        text = "${monthsList[displayMonth - 1]} de $displayYear",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Tempo: ${season.title} • Cor: ${season.colorName}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                IconButton(
                    onClick = {
                        if (displayMonth < 12) {
                            displayMonth++
                        } else {
                            displayMonth = 1
                            displayYear++
                        }
                    },
                    modifier = Modifier.testTag("btn_next_month")
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Próximo Mês",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Month Quick Filter Chips (Janeiro a Dezembro)
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(vertical = 4.dp)
        ) {
            monthsList.forEachIndexed { index, monthName ->
                val monthIdx = index + 1
                val isSelected = displayMonth == monthIdx
                FilterChip(
                    selected = isSelected,
                    onClick = { displayMonth = monthIdx },
                    label = {
                        Text(
                            text = "${index + 1}. ${monthName.take(3)}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier.testTag("filter_chip_month_$monthIdx")
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // CALENDAR GRID CARD
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("liturgical_calendar_grid"),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = CardDefaults.outlinedCardBorder()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                // Dias da semana (Dom, Seg, Ter, Qua, Qui, Sex, Sáb)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    weekDaysInitials.forEachIndexed { idx, name ->
                        Text(
                            text = name,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (idx == 0) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                Spacer(modifier = Modifier.height(8.dp))

                // Matriz de Dias (Linhas de 7 dias)
                val emptySlotsBefore = firstDayOfWeek - 1
                val totalSlots = emptySlotsBefore + daysInMonth.size
                val numRows = (totalSlots + 6) / 7

                for (row in 0 until numRows) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 3.dp),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        for (col in 0..6) {
                            val slotIndex = row * 7 + col
                            val dayIndex = slotIndex - emptySlotsBefore

                            if (dayIndex in daysInMonth.indices) {
                                val dayData = daysInMonth[dayIndex]
                                val isSelected = selectedDayData?.dayOfMonth == dayData.dayOfMonth

                                CalendarDayCell(
                                    dayData = dayData,
                                    isSelected = isSelected,
                                    onClick = { selectedDayData = dayData },
                                    modifier = Modifier.weight(1f)
                                )
                            } else {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Legenda Rápida de Cores e Símbolos
        Surface(
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LegendItem(color = Color(0xFF16A34A), label = "T. Comum")
                LegendItem(color = Color(0xFF7C3AED), label = "Quaresma/Adv")
                LegendItem(color = Color(0xFFDC2626), label = "Mártir/Solen.")
                LegendItem(color = Color(0xFFE2E8F0), label = "Solenidade/Festa")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // SELECTED DAY DETAIL CARD
        if (selectedDayData != null) {
            val day = selectedDayData!!
            val dayColor = getLiturgicalColorValue(day.liturgicalColor)

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("selected_day_detail_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = CardDefaults.outlinedCardBorder()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${day.dayOfMonth} de ${monthsList[day.month - 1]} de ${day.year}".uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                letterSpacing = 1.sp
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = day.liturgicalTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Surface(
                            shape = CircleShape,
                            color = dayColor.copy(alpha = 0.2f),
                            modifier = Modifier.size(36.dp),
                            border = androidx.compose.foundation.BorderStroke(1.5.dp, dayColor)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Surface(
                                    shape = CircleShape,
                                    color = dayColor,
                                    modifier = Modifier.size(14.dp)
                                ) {}
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                    Spacer(modifier = Modifier.height(10.dp))

                    // Santo do Dia
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Santo: ${day.saintName}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    // Quaresmas Ativas neste dia
                    if (day.activeLents.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFF7C3AED).copy(alpha = 0.15f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Default.Church,
                                    contentDescription = null,
                                    tint = Color(0xFF9333EA),
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = "Período de Quaresma Vigente:",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF7C3AED)
                                    )
                                    day.activeLents.forEach { lentName ->
                                        Text(
                                            text = "• $lentName",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Novenas Ativas da Época
                    if (day.activeNovenas.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Default.VolunteerActivism,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Novena da época: ${day.activeNovenas.joinToString(", ")}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Ação: Abrir Liturgia Completa deste Dia
                    Button(
                        onClick = {
                            val targetCal = Calendar.getInstance().apply {
                                set(Calendar.YEAR, day.year)
                                set(Calendar.MONTH, day.month - 1)
                                set(Calendar.DAY_OF_MONTH, day.dayOfMonth)
                            }
                            onDateSelectedForLiturgy(targetCal)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("btn_open_liturgy_of_day"),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Icon(Icons.Default.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Ler Leituras e Evangelho Deste Dia")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun CalendarDayCell(
    dayData: CatholicCalendarDay,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cellColor = getLiturgicalColorValue(dayData.liturgicalColor)
    val hasActiveLent = dayData.activeLents.isNotEmpty()

    Box(
        modifier = modifier
            .aspectRatio(1f)
            .padding(2.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(
                when {
                    isSelected -> MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
                    dayData.isToday -> MaterialTheme.colorScheme.surfaceVariant
                    else -> Color.Transparent
                }
            )
            .border(
                width = when {
                    isSelected -> 2.dp
                    dayData.isToday -> 1.5.dp
                    else -> 0.5.dp
                },
                color = when {
                    isSelected -> MaterialTheme.colorScheme.primary
                    dayData.isToday -> MaterialTheme.colorScheme.primary.copy(alpha = 0.7f)
                    else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
                },
                shape = RoundedCornerShape(8.dp)
            )
            .clickable { onClick() }
            .testTag("day_cell_${dayData.dayOfMonth}"),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "${dayData.dayOfMonth}",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = if (dayData.isToday || isSelected || dayData.isSunday) FontWeight.Bold else FontWeight.Medium,
                color = when {
                    dayData.isSunday -> MaterialTheme.colorScheme.error
                    dayData.isToday -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.onSurface
                }
            )

            // Indicadores Litúrgicos & Quaresma (Pontos coloridos)
            Row(
                horizontalArrangement = Arrangement.spacedBy(2.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 2.dp)
            ) {
                // Ponto da cor litúrgica
                Surface(
                    shape = CircleShape,
                    color = cellColor,
                    modifier = Modifier.size(5.dp)
                ) {}

                // Ponto indicador de Quaresma
                if (hasActiveLent) {
                    Surface(
                        shape = CircleShape,
                        color = Color(0xFF9333EA),
                        modifier = Modifier.size(4.dp)
                    ) {}
                }

                // Solenidade / Preceito
                if (dayData.isSolemnity && !dayData.isSunday) {
                    Surface(
                        shape = CircleShape,
                        color = Color(0xFFD4AF37),
                        modifier = Modifier.size(4.dp)
                    ) {}
                }
            }
        }
    }
}

@Composable
private fun LegendItem(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(
            shape = CircleShape,
            color = color,
            modifier = Modifier.size(8.dp)
        ) {}
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontSize = 10.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
