package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Church
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reminder.RosaryReminderManager
import java.util.Calendar

enum class RosaryLanguage {
    PORTUGUESE,
    LATIN
}

data class MysteryItem(
    val titlePt: String,
    val titleLa: String,
    val biblicalFruitPt: String,
    val biblicalFruitLa: String
)

data class RosaryCategory(
    val id: String,
    val namePt: String,
    val nameLa: String,
    val daysDescriptionPt: String,
    val daysDescriptionLa: String,
    val daysOfWeek: List<Int>,
    val mysteries: List<MysteryItem>
)

val allRosaryCategories = listOf(
    RosaryCategory(
        id = "joyful",
        namePt = "Mistérios Gozosos",
        nameLa = "Mysteria Gaudiosa",
        daysDescriptionPt = "Segunda-feira e Sábado",
        daysDescriptionLa = "Feria II et Sabbato",
        daysOfWeek = listOf(Calendar.MONDAY, Calendar.SATURDAY),
        mysteries = listOf(
            MysteryItem(
                titlePt = "1º Mistério: A Anunciação do Anjo Gabriel à Virgem Maria e a Encarnação do Verbo",
                titleLa = "I. Annuntiatio Virginis Mariae et Incarnatio Verbi",
                biblicalFruitPt = "Fruto: Humildade e Obediência à vontade de Deus (Lc 1, 26-38)",
                biblicalFruitLa = "Fructus: Humilitas et oboedientia erga Deum"
            ),
            MysteryItem(
                titlePt = "2º Mistério: A Visitação de Nossa Senhora à sua prima Santa Isabel",
                titleLa = "II. Visitatio Mariae ad Elisabeth",
                biblicalFruitPt = "Fruto: Caridade fraterna e serviço ao próximo (Lc 1, 39-56)",
                biblicalFruitLa = "Fructus: Amor proximi et caritas"
            ),
            MysteryItem(
                titlePt = "3º Mistério: O Nascimento de Nosso Senhor Jesus Cristo na Gruta de Belém",
                titleLa = "III. Nativitas Domini Nostri Iesu Christi in Bethlehem",
                biblicalFruitPt = "Fruto: Desapego dos bens terrenos e amor aos pobres (Lc 2, 1-20)",
                biblicalFruitLa = "Fructus: Paupertas spiritus et amor pauperum"
            ),
            MysteryItem(
                titlePt = "4º Mistério: A Apresentação do Menino Jesus no Templo e a Purificação de Maria",
                titleLa = "IV. Praesentatio Pueri Iesu in Templo",
                biblicalFruitPt = "Fruto: Pureza de coração e obediência à Lei do Senhor (Lc 2, 22-38)",
                biblicalFruitLa = "Fructus: Cordis puritas et oboedientia"
            ),
            MysteryItem(
                titlePt = "5º Mistério: A Perda e o Encontro do Menino Jesus no Templo entre os Doutores",
                titleLa = "V. Inventio Pueri Iesu in Templo inter Doctores",
                biblicalFruitPt = "Fruto: Piedade e busca contínua das coisas de Deus (Lc 2, 41-52)",
                biblicalFruitLa = "Fructus: Studium pietatis et veritatis"
            )
        )
    ),
    RosaryCategory(
        id = "sorrowful",
        namePt = "Mistérios Dolorosos",
        nameLa = "Mysteria Dolorosa",
        daysDescriptionPt = "Terça-feira e Sexta-feira",
        daysDescriptionLa = "Feria III et Feria VI",
        daysOfWeek = listOf(Calendar.TUESDAY, Calendar.FRIDAY),
        mysteries = listOf(
            MysteryItem(
                titlePt = "1º Mistério: A Agonia e Suor de Sangue de Jesus no Horto das Oliveiras",
                titleLa = "I. Agonia Iesu in Horto Gethsemani",
                biblicalFruitPt = "Fruto: Contrição sincera dos pecados e oração nas provações (Mt 26, 36-46)",
                biblicalFruitLa = "Fructus: Dolor peccatorum et oratio in tribulatione"
            ),
            MysteryItem(
                titlePt = "2º Mistério: A Terrível Flagelação de Nosso Senhor Jesus Cristo",
                titleLa = "II. Flagellatio Domini Nostri Iesu Christi",
                biblicalFruitPt = "Fruto: Mortificação dos sentidos e pureza corporal (Mt 27, 26)",
                biblicalFruitLa = "Fructus: Mortificatio carnis et puritas"
            ),
            MysteryItem(
                titlePt = "3º Mistério: A Coroação de Espinhos e os Escárnios sofridos por Jesus",
                titleLa = "III. Coronatio Spinis et Illusio Regis Iudaeorum",
                biblicalFruitPt = "Fruto: Vitória sobre o orgulho e paciência nas humilhações (Mt 27, 27-31)",
                biblicalFruitLa = "Fructus: Patientia in humiliationibus et contemptus mundi"
            ),
            MysteryItem(
                titlePt = "4º Mistério: Jesus Carrega a Pesada Cruz a Caminho do Calvário",
                titleLa = "IV. Baiulatio Crucis ad Montem Calvariae",
                biblicalFruitPt = "Fruto: Paciência e fidelidade em carregar as cruzes diárias (Jo 19, 17)",
                biblicalFruitLa = "Fructus: Patientia in cruce quotidiana ferenda"
            ),
            MysteryItem(
                titlePt = "5º Mistério: A Crucificação e Santa Morte de Jesus na Cruz",
                titleLa = "V. Crucifixio et Mors Domini Nostri Iesu Christi",
                biblicalFruitPt = "Fruto: Amor a Deus e perdão irrestrito aos inimigos (Jo 19, 18-30)",
                biblicalFruitLa = "Fructus: Amor Dei et venia inimicis"
            )
        )
    ),
    RosaryCategory(
        id = "glorious",
        namePt = "Mistérios Gloriosos",
        nameLa = "Mysteria Gloriosa",
        daysDescriptionPt = "Quarta-feira e Domingo",
        daysDescriptionLa = "Feria IV et Dominica",
        daysOfWeek = listOf(Calendar.WEDNESDAY, Calendar.SUNDAY),
        mysteries = listOf(
            MysteryItem(
                titlePt = "1º Mistério: A Triunfante Ressurreição de Nosso Senhor Jesus Cristo",
                titleLa = "I. Resurrectio Domini Nostri Iesu Christi a Mortuis",
                biblicalFruitPt = "Fruto: Fé viva e vida nova na graça de Cristo (Mt 28, 1-10)",
                biblicalFruitLa = "Fructus: Fides viva et vita nova"
            ),
            MysteryItem(
                titlePt = "2º Mistério: A Gloriosa Ascensão de Jesus ao Céu",
                titleLa = "II. Ascensio Iesu Christi in Caelum",
                biblicalFruitPt = "Fruto: Esperança cristã e anseio da Pátria Celeste (Lc 24, 50-53)",
                biblicalFruitLa = "Fructus: Spes caelestis et desiderium paradisi"
            ),
            MysteryItem(
                titlePt = "3º Mistério: A Vinda do Espírito Santo sobre Nossa Senhora e os Apóstolos no Cenáculo",
                titleLa = "III. Descensus Spiritus Sancti in Cenaculo",
                biblicalFruitPt = "Fruto: Caridade divina, sabedoria espiritual e zelo apostólico (At 2, 1-13)",
                biblicalFruitLa = "Fructus: Caritas divina et zelus apostolicus"
            ),
            MysteryItem(
                titlePt = "4º Mistério: A Assunção da Bem-Aventurada Virgem Maria de Corpo e Alma ao Céu",
                titleLa = "IV. Assumptio Beatae Mariae Virginis in Caelum",
                biblicalFruitPt = "Fruto: Graça de uma santa morte e devoção filial à Mãe de Deus",
                biblicalFruitLa = "Fructus: Gratia bonae mortis et devotio mariana"
            ),
            MysteryItem(
                titlePt = "5º Mistério: A Coroação da Virgem Maria como Rainha do Céu e da Terra",
                titleLa = "V. Coronatio Mariae Reginae Caeli et Terrae",
                biblicalFruitPt = "Fruto: Perseverança final e confiança plena na intercessão de Maria (Ap 12, 1)",
                biblicalFruitLa = "Fructus: Perseverantia finalis et fiducia in Maria"
            )
        )
    ),
    RosaryCategory(
        id = "luminous",
        namePt = "Mistérios Luminosos",
        nameLa = "Mysteria Luminosa",
        daysDescriptionPt = "Quinta-feira",
        daysDescriptionLa = "Feria V",
        daysOfWeek = listOf(Calendar.THURSDAY),
        mysteries = listOf(
            MysteryItem(
                titlePt = "1º Mistério: O Batismo de Nosso Senhor Jesus Cristo no Rio Jordão",
                titleLa = "I. Baptisma Iesu apud Iordanem",
                biblicalFruitPt = "Fruto: Fidelidade às promessas do Santo Batismo (Mt 3, 13-17)",
                biblicalFruitLa = "Fructus: Fidelitas promissis baptismalibus"
            ),
            MysteryItem(
                titlePt = "2º Mistério: A Auto-revelação de Jesus no Milagre das Bodas de Caná",
                titleLa = "II. Autorevelatio Iesu ad Canae Nuptias",
                biblicalFruitPt = "Fruto: Fé na mediação maternal de Maria: 'Fazei tudo o que Ele vos disser' (Jo 2, 1-12)",
                biblicalFruitLa = "Fructus: Fides et obedientia verbis Christi"
            ),
            MysteryItem(
                titlePt = "3º Mistério: O Anúncio do Reino de Deus e o Chamado à Conversão",
                titleLa = "III. Regni Dei Proclamatio et Invitatio ad Conversionem",
                biblicalFruitPt = "Fruto: Conversão sincera, arrependimento e acolhimento da Palavra (Mc 1, 14-15)",
                biblicalFruitLa = "Fructus: Paenitentia et conversio cordis"
            ),
            MysteryItem(
                titlePt = "4º Mistério: A Transfiguração de Nosso Senhor no Monte Tabor",
                titleLa = "IV. Transfiguratio Domini in Monte Tabor",
                biblicalFruitPt = "Fruto: Contemplação da glória de Cristo e vida de oração (Lc 9, 28-36)",
                biblicalFruitLa = "Fructus: Contemplatio et orationis studium"
            ),
            MysteryItem(
                titlePt = "5º Mistério: A Instituição do Santíssimo Sacramento da Eucaristia",
                titleLa = "V. Eucharistiae Institutio in Ultima Cena",
                biblicalFruitPt = "Fruto: Amor ardente a Jesus Eucarístico e participação digna na Santa Missa (Mt 26, 26-29)",
                biblicalFruitLa = "Fructus: Amor erga Sanctissimam Eucharistiam"
            )
        )
    )
)

fun getDefaultRosaryCategoryIndexForToday(): Int {
    val dayOfWeek = Calendar.getInstance().get(Calendar.DAY_OF_WEEK)
    val index = allRosaryCategories.indexOfFirst { it.daysOfWeek.contains(dayOfWeek) }
    return if (index >= 0) index else 0
}

@Composable
fun RosaryScreen(
    currentMysteryIndex: Int,
    currentBeadIndex: Int,
    onNextBead: () -> Unit,
    onPreviousBead: () -> Unit,
    modifier: Modifier = Modifier
) {
    val defaultTodayIndex = remember { getDefaultRosaryCategoryIndexForToday() }
    var selectedCategoryIndex by remember { mutableIntStateOf(defaultTodayIndex) }
    var selectedLanguage by remember { mutableStateOf(RosaryLanguage.PORTUGUESE) }
    
    // Stage: -1 means "Orações Iniciais (Credo + 3 Ave Marias)", 0..4 means 1º..5º Mistério
    var activeStageIndex by remember { mutableIntStateOf(-1) }
    var initialPrayerStep by remember { mutableIntStateOf(0) }

    val scrollState = rememberScrollState()

    val currentCategory = allRosaryCategories[selectedCategoryIndex]
    val isTodayMystery = currentCategory.daysOfWeek.contains(Calendar.getInstance().get(Calendar.DAY_OF_WEEK))

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp)
            .verticalScroll(scrollState)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Title Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Default.Church,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = if (selectedLanguage == RosaryLanguage.LATIN) "Rosárium Sanctum" else "O Santo Terço",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (selectedLanguage == RosaryLanguage.LATIN) "Meditação e Orações • Textos Tradicionais" else "Meditação dos Mistérios • Passo a Passo",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Language & Day Auto-indicator Bar
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = CardDefaults.outlinedCardBorder()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Today Quick Reset
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { selectedCategoryIndex = defaultTodayIndex }
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                        .testTag("btn_rosary_today")
                ) {
                    Icon(
                        Icons.Default.Today,
                        contentDescription = "Mistério de Hoje",
                        tint = if (isTodayMystery) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isTodayMystery) "Hoje ✓" else "Para Hoje",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (isTodayMystery) FontWeight.Bold else FontWeight.Normal,
                        color = if (isTodayMystery) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Language Selector Chips (PT / LATIM)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    FilterChip(
                        selected = selectedLanguage == RosaryLanguage.PORTUGUESE,
                        onClick = { selectedLanguage = RosaryLanguage.PORTUGUESE },
                        label = { Text("🇧🇷 Português", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold) },
                        modifier = Modifier.testTag("lang_pt")
                    )
                    FilterChip(
                        selected = selectedLanguage == RosaryLanguage.LATIN,
                        onClick = { selectedLanguage = RosaryLanguage.LATIN },
                        label = { Text("🇻🇦 Latim", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold) },
                        modifier = Modifier.testTag("lang_la")
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Mystery Selector Tabs (Gozosos, Dolorosos, Gloriosos, Luminosos)
        ScrollableTabRow(
            selectedTabIndex = selectedCategoryIndex,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary,
            edgePadding = 0.dp,
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .border(0.5.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
        ) {
            allRosaryCategories.forEachIndexed { index, cat ->
                val isToday = cat.daysOfWeek.contains(Calendar.getInstance().get(Calendar.DAY_OF_WEEK))
                Tab(
                    selected = selectedCategoryIndex == index,
                    onClick = { selectedCategoryIndex = index },
                    text = {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            Text(
                                text = if (selectedLanguage == RosaryLanguage.LATIN) cat.nameLa else cat.namePt,
                                fontWeight = if (selectedCategoryIndex == index) FontWeight.Bold else FontWeight.Medium,
                                style = MaterialTheme.typography.labelLarge
                            )
                            Text(
                                text = if (isToday) "★ Hoje (${if (selectedLanguage == RosaryLanguage.LATIN) cat.daysDescriptionLa else cat.daysDescriptionPt})"
                                else if (selectedLanguage == RosaryLanguage.LATIN) cat.daysDescriptionLa
                                else cat.daysDescriptionPt,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isToday) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    modifier = Modifier.testTag("rosary_tab_$index")
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Stage Switcher: [ Início (Credo + 3 Ave Marias) ] e [ 1º ] [ 2º ] [ 3º ] [ 4º ] [ 5º ]
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Initial Prayers Button
            val isInitSelected = activeStageIndex == -1
            OutlinedButton(
                onClick = { activeStageIndex = -1 },
                modifier = Modifier
                    .weight(1.8f)
                    .testTag("stage_btn_initial"),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = if (isInitSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                    contentColor = if (isInitSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = if (selectedLanguage == RosaryLanguage.LATIN) "✝ Inítium" else "✝ Início (Credo)",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.labelMedium,
                    maxLines = 1
                )
            }

            // 5 Decades Buttons
            (0..4).forEach { i ->
                val isSel = activeStageIndex == i
                OutlinedButton(
                    onClick = { activeStageIndex = i },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("stage_btn_$i"),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (isSel) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                        contentColor = if (isSel) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("${i + 1}º", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium)
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (activeStageIndex == -1) {
            // ==========================================
            // ORAÇÕES INICIAIS DO TERÇO (CREDO + 3 AVE MARIAS)
            // ==========================================
            InitialPrayersSection(
                selectedLanguage = selectedLanguage,
                step = initialPrayerStep,
                onStepChange = { initialPrayerStep = it },
                onStartDecades = { activeStageIndex = 0 }
            )
        } else {
            // ==========================================
            // MISTÉRIOS DO TERÇO (1º ao 5º MISTÉRIO)
            // ==========================================
            val mystery = currentCategory.mysteries[activeStageIndex]

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("active_mystery_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = if (selectedLanguage == RosaryLanguage.LATIN)
                                "${currentCategory.nameLa.uppercase()} - ${currentCategory.daysDescriptionLa}"
                            else
                                "${currentCategory.namePt.uppercase()} - ${currentCategory.daysDescriptionPt}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = if (selectedLanguage == RosaryLanguage.LATIN) mystery.titleLa else mystery.titlePt,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 28.sp
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = if (selectedLanguage == RosaryLanguage.LATIN) mystery.biblicalFruitLa else mystery.biblicalFruitPt,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        fontStyle = FontStyle.Italic
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 14.dp),
                        color = MaterialTheme.colorScheme.outlineVariant
                    )

                    // Visual Beads Tracker (Pai Nosso + 10 Ave Marias + Glória)
                    Text(
                        text = if (selectedLanguage == RosaryLanguage.LATIN) "Progressus Decadae (Contas do Mistério)" else "Acompanhamento do Mistério",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Bead 0: Pai Nosso / Pater Noster
                        BeadCircle(
                            isOurFather = true,
                            isActive = currentBeadIndex == 0,
                            isDone = currentBeadIndex > 0
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        // Beads 1..10: Ave Maria
                        (1..10).forEach { i ->
                            BeadCircle(
                                isOurFather = false,
                                isActive = currentBeadIndex == i,
                                isDone = currentBeadIndex > i
                            )
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        // Bead 11: Glória ao Pai / Gloria Patri
                        BeadCircle(
                            isOurFather = true,
                            isActive = currentBeadIndex == 11,
                            isDone = false
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Current Prayer Text Box
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("rosary_prayer_text_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = CardDefaults.outlinedCardBorder()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    val prayerTitlePt = when (currentBeadIndex) {
                        0 -> "Pai Nosso"
                        in 1..10 -> "Ave Maria (${currentBeadIndex}/10)"
                        else -> "Glória ao Pai & Jaculatória de Fátima"
                    }

                    val prayerTitleLa = when (currentBeadIndex) {
                        0 -> "Pater Noster"
                        in 1..10 -> "Ave María (${currentBeadIndex}/10)"
                        else -> "Glória Patri & Orátio Fátimae"
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (selectedLanguage == RosaryLanguage.LATIN) prayerTitleLa else prayerTitlePt,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    val prayerBodyPt = when (currentBeadIndex) {
                        0 -> "Pai Nosso que estais nos Céus, santificado seja o Vosso Nome, venha a nós o Vosso Reino, seja feita a Vossa vontade assim na Terra como no Céu.\n\nO pão nosso de cada dia nos dai hoje, perdoai-nos as nossas ofensas assim como nós perdoamos a quem nos tem ofendido, e não nos deixeis cair em tentação, mas livrai-nos do Mal. Amém."
                        in 1..10 -> "Ave Maria, cheia de graça, o Senhor é convosco, bendita sois vós entre as mulheres e bendito é o fruto do vosso ventre, Jesus.\n\nSanta Maria, Mãe de Deus, rogai por nós pecadores, agora e na hora da nossa morte. Amém."
                        else -> "Glória ao Pai, ao Filho e ao Espírito Santo, como era no princípio, agora e sempre, por todos os séculos dos séculos. Amém.\n\nÓ meu Jesus, perdoai-nos, livrai-nos do fogo do inferno, levai as almas todas para o Céu e socorrei principalmente as que mais precisarem da Vossa misericórdia."
                    }

                    val prayerBodyLa = when (currentBeadIndex) {
                        0 -> "Pater noster, qui es in caelis, sanctificétur nomen tuum. Advéniat regnum tuum. Fiat volúntas tua, sicut in caelo et in terra.\n\nPanem nostrum cotidiánum da nobis hódie, et dimítte nobis débita nostra, sicut et nos dimíttimus debitóribus nostris. Et ne nos indúcas in tentatiónem, sed líbera nos a malo. Amen."
                        in 1..10 -> "Ave María, grátia plena, Dóminus tecum. Benedícta tu in muliéribus, et benedíctus fructus ventris tui, Iesus.\n\nSancta María, Mater Dei, ora pro nobis peccatóribus, nunc et in hora mortis nostrae. Amen."
                        else -> "Glória Patri, et Fílio, et Spirítui Sancto. Sicut erat in princípio, et nunc et semper, et in saécula saeculórum. Amen.\n\nO mi Iesu, dimítte nobis débita nostra, líbera nos ab ígnibus inférni, pérduce in caelum omnes ánimas, praesértim eas quae misericórdiae tuae máxime índigent."
                    }

                    Text(
                        text = if (selectedLanguage == RosaryLanguage.LATIN) prayerBodyLa else prayerBodyPt,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        lineHeight = 28.sp,
                        fontStyle = FontStyle.Italic
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Navigation Controls
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        OutlinedButton(
                            onClick = {
                                if (currentBeadIndex == 0 && activeStageIndex > 0) {
                                    activeStageIndex -= 1
                                } else if (currentBeadIndex == 0 && activeStageIndex == 0) {
                                    activeStageIndex = -1
                                } else {
                                    onPreviousBead()
                                }
                            },
                            modifier = Modifier.testTag("prev_bead_button")
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (selectedLanguage == RosaryLanguage.LATIN) "Retro" else "Anterior")
                        }

                        Button(
                            onClick = {
                                onNextBead()
                                if (currentBeadIndex >= 11) {
                                    if (activeStageIndex < 4) {
                                        activeStageIndex += 1
                                    }
                                }
                            },
                            modifier = Modifier.testTag("next_bead_button")
                        ) {
                            Text(if (selectedLanguage == RosaryLanguage.LATIN) "Proxima Corona" else "Próxima Conta")
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Reminder Configuration for Daily Rosary Habit
        RosaryReminderSection()

        Spacer(modifier = Modifier.height(16.dp))

        // Concluding Prayers Section (Salve Rainha)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("rosary_extra_prayers_card"),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = if (selectedLanguage == RosaryLanguage.LATIN) "Oratiónes Fináles (Oração Conclusiva)" else "Oração Conclusiva do Terço",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (selectedLanguage == RosaryLanguage.LATIN) "Salve Regína (Salve Rainha):" else "Salve Rainha:",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (selectedLanguage == RosaryLanguage.LATIN)
                        "Salve, Regína, Mater misericórdiae, vita, dulcédo et spes nostra, salve. Ad te clamámus, éxsules fílii Evae. Ad te suspirámus geméntes et flentes in hac lacrimárum valle. Eia ergo, advocáta nostra, illos tuos misericórdes óculos ad nos convérte. Et Iesum, benedíctum fructum ventris tui, nobis post hoc exsílium osténde. O clemens, o pia, o dulcis Virgo María.\n\n℣. Ora pro nobis, Sancta Dei Génetrix.\n℟. Ut digni efficiámur promissiónibus Christi. Amen."
                    else
                        "Salve, Rainha, Mãe de misericórdia, vida, doçura e esperança nossa, salve! A vós bradamos os degredados filhos de Eva. A vós suspiramos, gemendo e chorando neste vale de lágrimas. Eia, pois, advogada nossa, esses vossos olhos misericordiosos a nós volvei, e depois deste desterro mostrai-nos Jesus, bendito fruto do vosso ventre, ó clemente, ó piedosa, ó doce sempre Virgem Maria.\n\n℣. Rogai por nós, Santa Mãe de Deus.\n℟. Para que sejamos dignos das promessas de Cristo. Amém.",
                    style = MaterialTheme.typography.bodyMedium,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 24.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun InitialPrayersSection(
    selectedLanguage: RosaryLanguage,
    step: Int,
    onStepChange: (Int) -> Unit,
    onStartDecades: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("initial_prayers_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = if (selectedLanguage == RosaryLanguage.LATIN) "INITIUM ROSARII (ORAÇÕES INICIAIS)" else "INÍCIO DO SANTO TERÇO",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Step Progress Selector (Cruz / Credo -> Pai Nosso -> 3 Ave Marias -> Glória)
            val stepsPt = listOf("Sinal da Cruz", "Credo", "Pai Nosso", "1ª Ave Maria (Fé)", "2ª Ave Maria (Esperança)", "3ª Ave Maria (Caridade)", "Glória ao Pai")
            val stepsLa = listOf("Signum Crucis", "Credo", "Pater Noster", "I. Ave María (Fides)", "II. Ave María (Spes)", "III. Ave María (Caritas)", "Glória Patri")

            val currentTitle = if (selectedLanguage == RosaryLanguage.LATIN) stepsLa[step] else stepsPt[step]

            Text(
                text = currentTitle,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Visual Dots for Initial Beads
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                (0..6).forEach { i ->
                    val isActive = step == i
                    val isDone = step > i
                    Box(
                        modifier = Modifier
                            .size(if (isActive) 16.dp else 12.dp)
                            .clip(CircleShape)
                            .background(
                                when {
                                    isActive -> MaterialTheme.colorScheme.primary
                                    isDone -> MaterialTheme.colorScheme.primaryContainer
                                    else -> MaterialTheme.colorScheme.outlineVariant
                                }
                            )
                            .clickable { onStepChange(i) }
                    )
                }
            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                color = MaterialTheme.colorScheme.outlineVariant
            )

            // Step Text Content
            when (step) {
                0 -> {
                    // Sinal da Cruz & Oferecimento
                    PrayerTextBox(
                        title = if (selectedLanguage == RosaryLanguage.LATIN) "Signum Crucis et Oblatio" else "Sinal da Cruz e Oferecimento",
                        prayerText = if (selectedLanguage == RosaryLanguage.LATIN)
                            "✝ In nómine Patris, et Fílii, et Spíritus Sancti. Amen.\n\nDivínum auxílium máneat semper nobíscum. Amen."
                        else
                            "✝ Em nome do Pai, e do Filho e do Espírito Santo. Amém.\n\nDivino Jesus, nós Vos oferecemos este Terço que vamos rezar, contemplando os mistérios da nossa Redenção. Concedei-nos, pela intercessão de Maria, as virtudes que nos são necessárias para bem rezá-lo e a graça de ganhar as indulgências anexas a esta santa devoção."
                    )
                }
                1 -> {
                    // Credo / Creio em Deus Pai
                    PrayerTextBox(
                        title = if (selectedLanguage == RosaryLanguage.LATIN) "Symbolum Apostolorum (Credo)" else "Creio em Deus Pai (Símbolo dos Apóstolos)",
                        prayerText = if (selectedLanguage == RosaryLanguage.LATIN)
                            "Credo in Deum Patrem omnipoténtem, Creatórem caeli et terrae.\n\nEt in Iesum Christum, Fílium eius únicum, Dóminum nostrum, qui concéptus est de Spíritu Sancto, natus ex María Vírgine, passus sub Póntio Piláto, crucifíxus, mórtuus, et sepúltus, descéndit ad ínferos, tértia die resurréxit a mórtuis, ascéndit ad caelos, sedet ad déxteram Dei Patris omnipoténtis, inde ventúrus est iudicáre vivos et mórtuos.\n\nCredo in Spíritum Sanctum, sanctam Ecclésiam cathólicam, sanctórum communiónem, remissiónem peccatórum, carnis resurrectiónem, vitam aetérnam. Amen."
                        else
                            "Creio em Deus Pai Todo-Poderoso, Criador do céu e da terra.\n\nE em Jesus Cristo, seu único Filho, nosso Senhor, que foi concebido pelo poder do Espírito Santo, nasceu da Virgem Maria, padeceu sob Pôncio Pilatos, foi crucificado, morto e sepultado. Desceu à mansão dos mortos; ressuscitou ao terceiro dia, subiu aos Céus, está sentado à direita de Deus Pai todo-poderoso, donde há de vir a julgar os vivos e os mortos.\n\nCreio no Espírito Santo, na Santa Igreja Católica, na comunhão dos santos, na remissão dos pecados, na ressurreição da carne, na vida eterna. Amém."
                    )
                }
                2 -> {
                    // Pai Nosso
                    PrayerTextBox(
                        title = if (selectedLanguage == RosaryLanguage.LATIN) "Pater Noster (Pelo Santo Padre)" else "Pai Nosso (Pelas intenções do Santo Padre)",
                        prayerText = if (selectedLanguage == RosaryLanguage.LATIN)
                            "Pater noster, qui es in caelis, sanctificétur nomen tuum. Advéniat regnum tuum. Fiat volúntas tua, sicut in caelo et in terra.\n\nPanem nostrum cotidiánum da nobis hódie, et dimítte nobis débita nostra, sicut et nos dimíttimus debitóribus nostris. Et ne nos indúcas in tentatiónem, sed líbera nos a malo. Amen."
                        else
                            "Pai Nosso que estais nos Céus, santificado seja o Vosso Nome, venha a nós o Vosso Reino, seja feita a Vossa vontade assim na Terra como no Céu.\n\nO pão nosso de cada dia nos dai hoje, perdoai-nos as nossas ofensas assim como nós perdoamos a quem nos tem ofendido, e não nos deixeis cair em tentação, mas livrai-nos do Mal. Amém."
                    )
                }
                3 -> {
                    // 1ª Ave Maria (Fé)
                    PrayerTextBox(
                        title = if (selectedLanguage == RosaryLanguage.LATIN) "1ª Ave María (Pro Fide / Pelo aumento da Fé)" else "1ª Ave Maria (Em honra a Deus Pai, pelo aumento da Fé)",
                        prayerText = if (selectedLanguage == RosaryLanguage.LATIN)
                            "Ave María, grátia plena, Dóminus tecum. Benedícta tu in muliéribus, et benedíctus fructus ventris tui, Iesus.\n\nSancta María, Mater Dei, ora pro nobis peccatóribus, nunc et in hora mortis nostrae. Amen."
                        else
                            "Ave Maria, cheia de graça, o Senhor é convosco, bendita sois vós entre as mulheres e bendito é o fruto do vosso ventre, Jesus.\n\nSanta Maria, Mãe de Deus, rogai por nós pecadores, agora e na hora da nossa morte. Amém."
                    )
                }
                4 -> {
                    // 2ª Ave Maria (Esperança)
                    PrayerTextBox(
                        title = if (selectedLanguage == RosaryLanguage.LATIN) "2ª Ave María (Pro Spe / Pelo aumento da Esperança)" else "2ª Ave Maria (Em honra a Deus Filho, pelo aumento da Esperança)",
                        prayerText = if (selectedLanguage == RosaryLanguage.LATIN)
                            "Ave María, grátia plena, Dóminus tecum. Benedícta tu in muliéribus, et benedíctus fructus ventris tui, Iesus.\n\nSancta María, Mater Dei, ora pro nobis peccatóribus, nunc et in hora mortis nostrae. Amen."
                        else
                            "Ave Maria, cheia de graça, o Senhor é convosco, bendita sois vós entre as mulheres e bendito é o fruto do vosso ventre, Jesus.\n\nSanta Maria, Mãe de Deus, rogai por nós pecadores, agora e na hora da nossa morte. Amém."
                    )
                }
                5 -> {
                    // 3ª Ave Maria (Caridade)
                    PrayerTextBox(
                        title = if (selectedLanguage == RosaryLanguage.LATIN) "3ª Ave María (Pro Caritate / Pelo aumento da Caridade)" else "3ª Ave Maria (Em honra ao Espírito Santo, pelo aumento da Caridade)",
                        prayerText = if (selectedLanguage == RosaryLanguage.LATIN)
                            "Ave María, grátia plena, Dóminus tecum. Benedícta tu in muliéribus, et benedíctus fructus ventris tui, Iesus.\n\nSancta María, Mater Dei, ora pro nobis peccatóribus, nunc et in hora mortis nostrae. Amen."
                        else
                            "Ave Maria, cheia de graça, o Senhor é convosco, bendita sois vós entre as mulheres e bendito é o fruto do vosso ventre, Jesus.\n\nSanta Maria, Mãe de Deus, rogai por nós pecadores, agora e na hora da nossa morte. Amém."
                    )
                }
                6 -> {
                    // Glória ao Pai & Jaculatória de Fátima
                    PrayerTextBox(
                        title = if (selectedLanguage == RosaryLanguage.LATIN) "Glória Patri & Orátio Fátimae" else "Glória ao Pai e Jaculatória",
                        prayerText = if (selectedLanguage == RosaryLanguage.LATIN)
                            "Glória Patri, et Fílio, et Spirítui Sancto. Sicut erat in princípio, et nunc et semper, et in saécula saeculórum. Amen.\n\nO mi Iesu, dimítte nobis débita nostra, líbera nos ab ígnibus inférni, pérduce in caelum omnes ánimas, praesértim eas quae misericórdiae tuae máxime índigent."
                        else
                            "Glória ao Pai, ao Filho e ao Espírito Santo, como era no princípio, agora e sempre, por todos os séculos dos séculos. Amém.\n\nÓ meu Jesus, perdoai-nos, livrai-nos do fogo do inferno, levai as almas todas para o Céu e socorrei principalmente as que mais precisarem da Vossa misericórdia."
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Navigation Buttons for Initial Prayers
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (step > 0) {
                    OutlinedButton(
                        onClick = { onStepChange(step - 1) },
                        modifier = Modifier.testTag("btn_prev_initial_step")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (selectedLanguage == RosaryLanguage.LATIN) "Retro" else "Anterior")
                    }
                } else {
                    Spacer(modifier = Modifier.width(10.dp))
                }

                if (step < 6) {
                    Button(
                        onClick = { onStepChange(step + 1) },
                        modifier = Modifier.testTag("btn_next_initial_step")
                    ) {
                        Text("Próxima Oração")
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                } else {
                    Button(
                        onClick = onStartDecades,
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                        modifier = Modifier.testTag("btn_start_decades")
                    ) {
                        Text("Iniciar 1º Mistério")
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun PrayerTextBox(
    title: String,
    prayerText: String
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.secondary,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = prayerText,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            lineHeight = 28.sp,
            fontStyle = FontStyle.Italic
        )
    }
}

@Composable
fun BeadCircle(
    isOurFather: Boolean,
    isActive: Boolean,
    isDone: Boolean
) {
    val sizeDp = if (isOurFather) 20.dp else 14.dp
    val color = when {
        isActive -> MaterialTheme.colorScheme.primary
        isDone -> MaterialTheme.colorScheme.primaryContainer
        else -> MaterialTheme.colorScheme.outlineVariant
    }

    Box(
        modifier = Modifier
            .size(sizeDp)
            .clip(CircleShape)
            .background(color)
            .border(
                width = if (isActive) 2.dp else 0.dp,
                color = MaterialTheme.colorScheme.onSurface,
                shape = CircleShape
            )
    )
}

@Composable
fun RosaryReminderSection(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    var isReminderOn by remember { mutableStateOf(RosaryReminderManager.isReminderEnabled(context)) }
    var selectedHour by remember { mutableIntStateOf(RosaryReminderManager.getReminderHour(context)) }
    var selectedMinute by remember { mutableIntStateOf(RosaryReminderManager.getReminderMinute(context)) }
    var selectedPresetLabel by remember { mutableStateOf(RosaryReminderManager.getReminderLabel(context)) }

    fun updateSettings(enabled: Boolean, hour: Int, minute: Int, label: String) {
        isReminderOn = enabled
        selectedHour = hour
        selectedMinute = minute
        selectedPresetLabel = label
        RosaryReminderManager.saveReminderSettings(context, enabled, hour, minute, label)
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("rosary_reminder_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            // Header Row with Switch
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                if (isReminderOn) Icons.Default.NotificationsActive else Icons.Default.Notifications,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Lembrete Diário do Terço",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (isReminderOn) "Aviso ativo para às %02d:%02d".format(selectedHour, selectedMinute) else "Ative para não esquecer de rezar",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (isReminderOn) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Switch(
                    checked = isReminderOn,
                    onCheckedChange = { newState ->
                        updateSettings(newState, selectedHour, selectedMinute, selectedPresetLabel)
                        if (newState) {
                            Toast.makeText(context, "Lembrete diário ativado para as %02d:%02d!".format(selectedHour, selectedMinute), Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(context, "Lembrete desativado.", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier.testTag("switch_rosary_reminder")
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Escolha o melhor momento do seu dia para rezar os mistérios:",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Presets row (Manhã, Ângelus, Ave Maria, Noite)
            val presets = listOf(
                Triple(6, 0, "06:00 🌅 Manhã"),
                Triple(12, 0, "12:00 ☀️ Ângelus"),
                Triple(18, 0, "18:00 🌇 Ave Maria"),
                Triple(21, 0, "21:00 🌙 Noite")
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                presets.forEach { (hour, minute, label) ->
                    val isSelected = isReminderOn && selectedHour == hour && selectedMinute == minute
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            updateSettings(true, hour, minute, label)
                            Toast.makeText(context, "Horário definido para $label!", Toast.LENGTH_SHORT).show()
                        },
                        label = {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Custom Hour and Minute adjustment
            AnimatedVisibility(visible = isReminderOn) {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(12.dp))
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Schedule,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Horário Personalizado:",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            // Hour minus/plus
                            OutlinedButton(
                                onClick = {
                                    val newH = if (selectedHour == 0) 23 else selectedHour - 1
                                    updateSettings(true, newH, selectedMinute, "Personalizado")
                                },
                                shape = CircleShape,
                                modifier = Modifier.size(32.dp),
                                contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
                            ) {
                                Text("-", fontWeight = FontWeight.Bold)
                            }

                            Text(
                                text = "%02d:%02d".format(selectedHour, selectedMinute),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 10.dp)
                            )

                            OutlinedButton(
                                onClick = {
                                    val newH = (selectedHour + 1) % 24
                                    updateSettings(true, newH, selectedMinute, "Personalizado")
                                },
                                shape = CircleShape,
                                modifier = Modifier.size(32.dp),
                                contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
                            ) {
                                Text("+", fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Instant Test Button
                    Button(
                        onClick = {
                            RosaryReminderManager.showNotification(context, isTest = true)
                            Toast.makeText(context, "Notificação de teste enviada! Veja na barra do seu celular.", Toast.LENGTH_LONG).show()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("btn_test_reminder_notification"),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Icon(Icons.Default.Alarm, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("🔔 Testar Aviso no Celular Agora", fontWeight = FontWeight.SemiBold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Guidance & encouragement card for beginners
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        Icons.Default.Lightbulb,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Dica para quem quer aprender:",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "O segredo do Terço é a perseverança. Se achar longo rezar os 5 mistérios de início, comece rezando apenas 1 mistério por dia (cerca de 5 minutos). O app lembra você todos os dias e acompanha cada conta!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }
    }
}
