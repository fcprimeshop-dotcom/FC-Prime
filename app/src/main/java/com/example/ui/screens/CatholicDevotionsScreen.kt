package com.example.ui.screens

import android.widget.Toast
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Church
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.ScrollableTabRow
import com.example.data.model.CatholicLentPeriod
import com.example.data.model.CatholicNovena
import com.example.data.model.EucharisticPrayer
import com.example.data.model.NovenaCategory
import com.example.data.model.NovenaDay
import com.example.data.model.UserNovenaTracker
import com.example.ui.utils.shareText
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun CatholicDevotionsScreen(
    // Quaresmas params
    allLents: List<CatholicLentPeriod>,
    selectedLent: CatholicLentPeriod?,
    selectedMonthFilter: Int,
    onSelectLent: (CatholicLentPeriod?) -> Unit,
    onSelectMonthFilter: (Int) -> Unit,
    // Novenas params
    devotionsSubTab: Int, // 0: Quaresmas, 1: Minhas Novenas & Santos, 2: Calendário Litúrgico, 3: Orações Eucarísticas
    onSelectSubTab: (Int) -> Unit,
    allNovenas: List<CatholicNovena>,
    userNovenas: List<UserNovenaTracker>,
    selectedNovena: CatholicNovena?,
    selectedNovenaCategory: NovenaCategory,
    onSelectNovena: (CatholicNovena?) -> Unit,
    onSelectNovenaCategory: (NovenaCategory) -> Unit,
    onStartNovena: (String, String, String) -> Unit,
    onToggleNovenaDay: (String, Int) -> Unit,
    onUpdateNovenaIntention: (String, String) -> Unit,
    onRemoveNovena: (String) -> Unit,
    onCreateCustomNovena: (String, String, String, String) -> Unit,
    onDateSelectedForLiturgy: (Calendar) -> Unit = {},
    // Eucharistic prayers params
    allEucharisticPrayers: List<EucharisticPrayer> = emptyList(),
    selectedEucharisticPrayer: EucharisticPrayer? = null,
    onSelectEucharisticPrayer: (EucharisticPrayer?) -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Only show main Sub-Tab Selector when not in detail view
        if (selectedLent == null && selectedNovena == null && selectedEucharisticPrayer == null) {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                ScrollableTabRow(
                    selectedTabIndex = devotionsSubTab,
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary,
                    edgePadding = 12.dp
                ) {
                    Tab(
                        selected = devotionsSubTab == 0,
                        onClick = { onSelectSubTab(0) },
                        text = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.Church,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    "Quaresmas",
                                    fontWeight = if (devotionsSubTab == 0) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        },
                        modifier = Modifier.testTag("tab_sub_quaresmas")
                    )
                    Tab(
                        selected = devotionsSubTab == 1,
                        onClick = { onSelectSubTab(1) },
                        text = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.VolunteerActivism,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    "Novenas",
                                    fontWeight = if (devotionsSubTab == 1) FontWeight.Bold else FontWeight.Normal
                                )
                                if (userNovenas.isNotEmpty()) {
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Surface(
                                        color = MaterialTheme.colorScheme.primary,
                                        shape = CircleShape,
                                        modifier = Modifier.size(18.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = "${userNovenas.size}",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontSize = 10.sp,
                                                color = MaterialTheme.colorScheme.onPrimary,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        },
                        modifier = Modifier.testTag("tab_sub_novenas")
                    )
                    Tab(
                        selected = devotionsSubTab == 2,
                        onClick = { onSelectSubTab(2) },
                        text = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.CalendarMonth,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    "Calendário",
                                    fontWeight = if (devotionsSubTab == 2) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        },
                        modifier = Modifier.testTag("tab_sub_calendario")
                    )
                    Tab(
                        selected = devotionsSubTab == 3,
                        onClick = { onSelectSubTab(3) },
                        text = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.MenuBook,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    "Orações Eucarísticas",
                                    fontWeight = if (devotionsSubTab == 3) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        },
                        modifier = Modifier.testTag("tab_sub_oracoes_eucaristicas")
                    )
                }
            }
        }

        // CONTENT BASED ON SELECTED TAB OR DETAIL
        if (selectedLent != null) {
            LentDetailScreen(
                lent = selectedLent,
                onBack = { onSelectLent(null) }
            )
        } else if (selectedNovena != null) {
            val currentTracker = userNovenas.find { it.novenaId == selectedNovena.id }
            NovenaDetailScreen(
                novena = selectedNovena,
                tracker = currentTracker,
                onBack = { onSelectNovena(null) },
                onStartNovena = { intention, time -> onStartNovena(selectedNovena.id, intention, time) },
                onToggleDay = { day -> onToggleNovenaDay(selectedNovena.id, day) },
                onUpdateIntention = { intention -> onUpdateNovenaIntention(selectedNovena.id, intention) },
                onRemoveNovena = { onRemoveNovena(selectedNovena.id) }
            )
        } else if (selectedEucharisticPrayer != null) {
            EucharisticPrayerDetailScreen(
                prayer = selectedEucharisticPrayer,
                onBack = { onSelectEucharisticPrayer(null) }
            )
        } else {
            when (devotionsSubTab) {
                0 -> CatholicLentsScreen(
                    allLents = allLents,
                    selectedLent = null,
                    selectedMonthFilter = selectedMonthFilter,
                    onSelectLent = onSelectLent,
                    onSelectMonthFilter = onSelectMonthFilter
                )
                1 -> NovenasListScreen(
                    allNovenas = allNovenas,
                    userNovenas = userNovenas,
                    selectedCategory = selectedNovenaCategory,
                    onSelectCategory = onSelectNovenaCategory,
                    onSelectNovena = onSelectNovena,
                    onToggleDay = onToggleNovenaDay,
                    onCreateCustom = onCreateCustomNovena
                )
                2 -> CatholicCalendarScreen(
                    onDateSelectedForLiturgy = onDateSelectedForLiturgy,
                    onNavigateToLents = { onSelectSubTab(0) }
                )
                3 -> EucharisticPrayersScreen(
                    selectedPrayer = selectedEucharisticPrayer,
                    onSelectPrayer = onSelectEucharisticPrayer
                )
            }
        }
    }
}

@Composable
fun NovenasListScreen(
    allNovenas: List<CatholicNovena>,
    userNovenas: List<UserNovenaTracker>,
    selectedCategory: NovenaCategory,
    onSelectCategory: (NovenaCategory) -> Unit,
    onSelectNovena: (CatholicNovena) -> Unit,
    onToggleDay: (String, Int) -> Unit,
    onCreateCustom: (String, String, String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showCreateDialog by remember { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header banner
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                    ),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(46.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    Icons.Default.VolunteerActivism,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Novenas dos Santos da Igreja",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "9 dias de oração perseverante, súplicas e graças alcançadas.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // SECTION 1: MINHAS NOVENAS EM ANDAMENTO (se houver)
            if (userNovenas.isNotEmpty()) {
                item {
                    Text(
                        text = "⭐ Minhas Novenas em Andamento (${userNovenas.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                items(userNovenas) { tracker ->
                    val novena = allNovenas.find { it.id == tracker.novenaId }
                    if (novena != null) {
                        ActiveNovenaTrackerCard(
                            novena = novena,
                            tracker = tracker,
                            onClick = { onSelectNovena(novena) },
                            onToggleDay = { day -> onToggleDay(novena.id, day) }
                        )
                    }
                }
            }

            // SECTION 2: CATALOG OF NOVENAS WITH CATEGORY FILTER
            item {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Novenas Tradicionais da Igreja",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // Category Chips
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(NovenaCategory.values()) { category ->
                        val isSelected = selectedCategory == category
                        FilterChip(
                            selected = isSelected,
                            onClick = { onSelectCategory(category) },
                            label = {
                                Text(
                                    text = "${category.iconEmoji} ${category.displayName}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            modifier = Modifier.testTag("filter_novena_${category.name}")
                        )
                    }
                }
            }

            val filteredNovenas = if (selectedCategory == NovenaCategory.TODAS) {
                allNovenas
            } else {
                allNovenas.filter { it.category == selectedCategory }
            }

            items(filteredNovenas) { novena ->
                val isEnrolled = userNovenas.any { it.novenaId == novena.id }
                NovenaCatalogCard(
                    novena = novena,
                    isEnrolled = isEnrolled,
                    onClick = { onSelectNovena(novena) }
                )
            }

            // Bottom space for FAB
            item {
                Spacer(modifier = Modifier.height(70.dp))
            }
        }

        // FAB to create custom Novena
        FloatingActionButton(
            onClick = { showCreateDialog = true },
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .testTag("fab_create_novena")
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Add, contentDescription = "Criar Novena")
                Spacer(modifier = Modifier.width(6.dp))
                Text("Nova Novena", fontWeight = FontWeight.Bold)
            }
        }
    }

    if (showCreateDialog) {
        CreateNovenaDialog(
            onDismiss = { showCreateDialog = false },
            onConfirm = { saint, title, intention, prayer ->
                onCreateCustom(saint, title, intention, prayer)
                showCreateDialog = false
            }
        )
    }
}

@Composable
fun ActiveNovenaTrackerCard(
    novena: CatholicNovena,
    tracker: UserNovenaTracker,
    onClick: () -> Unit,
    onToggleDay: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val completedCount = tracker.completedDays.size
    val progress = completedCount / 9f
    val isFinished = completedCount >= 9

    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .testTag("card_active_novena_${novena.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = CardDefaults.outlinedCardBorder().copy(
            width = 1.5.dp,
            brush = Brush.horizontalGradient(
                listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.secondary)
            )
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = if (isFinished) Color(0xFF10B981) else MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = if (isFinished) "✅ CONCLUÍDA (9/9 DIAS)" else "DIA $completedCount DE 9",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.NotificationsActive,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = tracker.reminderTimeStr,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = novena.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (tracker.personalIntention.isNotBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("🙏 ", fontSize = 12.sp)
                        Text(
                            text = tracker.personalIntention,
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Progress Bar
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = if (isFinished) Color(0xFF10B981) else MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 9 Day Check Dots
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                (1..9).forEach { day ->
                    val isDone = tracker.completedDays.contains(day)
                    Surface(
                        onClick = { onToggleDay(day) },
                        shape = CircleShape,
                        color = if (isDone) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.size(28.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            if (isDone) {
                                Icon(
                                    Icons.Default.Check,
                                    contentDescription = "Dia $day feito",
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(14.dp)
                                )
                            } else {
                                Text(
                                    text = "$day",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Continuar Oração",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
fun NovenaCatalogCard(
    novena: CatholicNovena,
    isEnrolled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .testTag("card_novena_${novena.id}"),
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
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "Festa: ${novena.feastDay}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }

                if (isEnrolled) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = CircleShape
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Icon(
                                Icons.Default.Check,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "EM ANDAMENTO",
                                style = MaterialTheme.typography.labelSmall,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = novena.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = novena.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Patrono de: ${novena.patronage}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "9 Dias de Orações e Promessas",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f, fill = false)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = if (isEnrolled) "Ver Progresso →" else "Rezar Novena →",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
fun NovenaDetailScreen(
    novena: CatholicNovena,
    tracker: UserNovenaTracker?,
    onBack: () -> Unit,
    onStartNovena: (String, String) -> Unit,
    onToggleDay: (Int) -> Unit,
    onUpdateIntention: (String) -> Unit,
    onRemoveNovena: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedDayNumber by remember { mutableIntStateOf(1) }
    var showStartDialog by remember { mutableStateOf(false) }
    var showEditIntentionDialog by remember { mutableStateOf(false) }
    var showDeleteConfirmDialog by remember { mutableStateOf(false) }

    val currentDayData = novena.days.getOrNull(selectedDayNumber - 1) ?: novena.days.first()
    val isDayCompleted = tracker?.completedDays?.contains(selectedDayNumber) == true

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Navigation Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("btn_back_novena")
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
            }
            Spacer(modifier = Modifier.width(4.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = novena.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "Festa Litúrgica: ${novena.feastDay}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            if (tracker != null) {
                IconButton(onClick = { showEditIntentionDialog = true }) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar Intenção", tint = MaterialTheme.colorScheme.primary)
                }
                IconButton(onClick = { showDeleteConfirmDialog = true }) {
                    Icon(Icons.Default.DeleteOutline, contentDescription = "Remover Novena", tint = MaterialTheme.colorScheme.error)
                }
            }
        }

        // 9 DAYS SELECTOR ROW (HORIZONTALLY SCROLLABLE)
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(vertical = 8.dp)) {
                Text(
                    text = "Selecione o Dia da Novena:",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(novena.days) { dayItem ->
                        val isSelected = selectedDayNumber == dayItem.dayNumber
                        val isDone = tracker?.completedDays?.contains(dayItem.dayNumber) == true

                        Surface(
                            onClick = { selectedDayNumber = dayItem.dayNumber },
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                isSelected -> MaterialTheme.colorScheme.primary
                                isDone -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            },
                            border = if (isSelected) null else CardDefaults.outlinedCardBorder(),
                            modifier = Modifier
                                .width(64.dp)
                                .height(56.dp)
                                .testTag("btn_novena_day_${dayItem.dayNumber}")
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier.padding(4.dp)
                            ) {
                                Text(
                                    text = "DIA ${dayItem.dayNumber}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                if (isDone) {
                                    Icon(
                                        Icons.Default.CheckCircle,
                                        contentDescription = "Concluído",
                                        tint = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                } else {
                                    Icon(
                                        Icons.Default.RadioButtonUnchecked,
                                        contentDescription = "Pendente",
                                        tint = if (isSelected) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f) else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // PRAYER CONTENT FOR THE SELECTED DAY
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Personal Intention Card (if started, or prompt to start)
            item {
                if (tracker != null) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)),
                        border = CardDefaults.outlinedCardBorder()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Minha Intenção Particular:",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "Progresso: ${tracker.completedDays.size}/9 Dias",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = tracker.personalIntention.ifBlank { "Sem intenção descrita. Reze com fé por todas as suas necessidades." },
                                style = MaterialTheme.typography.bodyMedium,
                                fontStyle = FontStyle.Italic,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                } else {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.35f)),
                        border = CardDefaults.outlinedCardBorder()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Fazer Esta Novena",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Adicione à sua lista para registrar sua intenção e marcar os 9 dias.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = { showStartDialog = true },
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.testTag("btn_enroll_novena")
                            ) {
                                Text("Iniciar")
                            }
                        }
                    }
                }
            }

            // STEP 1: ORAÇÃO INICIAL
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "1. ORAÇÃO INICIAL (TODOS OS DIAS)",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = novena.openingPrayer,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 24.sp
                        )
                    }
                }
            }

            // STEP 2: MEDITAÇÃO & LEITURA DO DIA
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = "2. MEDITAÇÃO - DIA ${currentDayData.dayNumber}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                            Text(
                                text = currentDayData.scriptureRef,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = currentDayData.dayTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = currentDayData.meditation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 22.sp
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "Oração do Dia:",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = currentDayData.prayerText,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 26.sp
                        )
                    }
                }
            }

            // STEP 3: PRÁTICA OU VIRTUDE DO DIA
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.SelfImprovement,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Gesto ou Virtude Recomendada para Hoje:",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = currentDayData.virtueOrPractice,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // STEP 4: ORAÇÃO FINAL
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "3. ORAÇÃO FINAL & AGRADECIMENTO",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = novena.closingPrayer,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 24.sp
                        )
                    }
                }
            }

            // ACTION BAR: COMPLETE DAY & SHARE
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            val shareMessage = "${novena.title} - Dia $selectedDayNumber: ${currentDayData.dayTitle}\n\n${currentDayData.prayerText}\n\nRezado com o app Bíblia & Devoções Católicas"
                            shareText(context, shareMessage, "Compartilhar Oração da Novena")
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Compartilhar")
                    }

                    Button(
                        onClick = { onToggleDay(selectedDayNumber) },
                        modifier = Modifier
                            .weight(1.3f)
                            .testTag("btn_complete_day_$selectedDayNumber"),
                        shape = RoundedCornerShape(12.dp),
                        colors = if (isDayCompleted) ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)) else ButtonDefaults.buttonColors()
                    ) {
                        Icon(
                            if (isDayCompleted) Icons.Default.CheckCircle else Icons.Default.Check,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (isDayCompleted) "Dia $selectedDayNumber Concluído" else "Marcar Dia $selectedDayNumber")
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    // DIALOG: INICIAR NOVENA COM INTENÇÃO
    if (showStartDialog) {
        var intentionText by remember { mutableStateOf("") }
        var reminderTime by remember { mutableStateOf("18:00") }

        AlertDialog(
            onDismissRequest = { showStartDialog = false },
            title = { Text("Iniciar ${novena.title}") },
            text = {
                Column {
                    Text(
                        text = "Coloque a sua intenção particular para estes 9 dias de oração (ex: saúde, família, aprovação, conversão):",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = intentionText,
                        onValueChange = { intentionText = it },
                        label = { Text("Minha Intenção / Pedido de Oração") },
                        placeholder = { Text("Escreva seu pedido com fé...") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_novena_intention"),
                        maxLines = 3
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onStartNovena(intentionText, reminderTime)
                        showStartDialog = false
                    },
                    modifier = Modifier.testTag("btn_confirm_start_novena")
                ) {
                    Text("Começar Novena")
                }
            },
            dismissButton = {
                TextButton(onClick = { showStartDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }

    // DIALOG: EDITAR INTENÇÃO
    if (showEditIntentionDialog && tracker != null) {
        var editIntentionText by remember { mutableStateOf(tracker.personalIntention) }

        AlertDialog(
            onDismissRequest = { showEditIntentionDialog = false },
            title = { Text("Editar Intenção da Novena") },
            text = {
                OutlinedTextField(
                    value = editIntentionText,
                    onValueChange = { editIntentionText = it },
                    label = { Text("Intenção de Oração") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 4
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateIntention(editIntentionText)
                        showEditIntentionDialog = false
                    }
                ) {
                    Text("Salvar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditIntentionDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }

    // DIALOG: CONFIRMAR EXCLUSÃO
    if (showDeleteConfirmDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirmDialog = false },
            title = { Text("Remover Novena?") },
            text = { Text("Deseja remover esta novena da sua lista de acompanhamento?") },
            confirmButton = {
                Button(
                    onClick = {
                        onRemoveNovena()
                        showDeleteConfirmDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Remover")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirmDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
fun CreateNovenaDialog(
    onDismiss: () -> Unit,
    onConfirm: (saintName: String, title: String, intention: String, dailyPrayer: String) -> Unit
) {
    var saintName by remember { mutableStateOf("") }
    var title by remember { mutableStateOf("") }
    var intention by remember { mutableStateOf("") }
    var prayerText by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Criar Nova Novena") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = saintName,
                    onValueChange = { saintName = it },
                    label = { Text("Santo ou Padroeiro (ex: São Judas, Santa Clara)") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_custom_saint_name")
                )
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Título da Novena (opcional)") },
                    placeholder = { Text("Ex: Novena de Agradecimento") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = intention,
                    onValueChange = { intention = it },
                    label = { Text("Sua Intenção Particular") },
                    placeholder = { Text("Pelo que você está rezando...") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = prayerText,
                    onValueChange = { prayerText = it },
                    label = { Text("Oração Própria Diária (opcional)") },
                    placeholder = { Text("Se tiver uma oração específica, insira aqui...") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (saintName.isNotBlank()) {
                        onConfirm(saintName, title, intention, prayerText)
                    }
                },
                enabled = saintName.isNotBlank(),
                modifier = Modifier.testTag("btn_confirm_create_novena")
            ) {
                Text("Criar e Iniciar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
