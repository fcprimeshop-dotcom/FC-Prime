package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Church
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val mysteriesData = listOf(
    "Mistérios Dolorosos (Terça e Sexta)" to listOf(
        "1º Mistério: A Agonia de Jesus no Horto das Oliveiras",
        "2º Mistério: A Flagelação de Nosso Senhor Jesus Cristo",
        "3º Mistério: A Coroação de Espinhos",
        "4º Mistério: Jesus Carrega a Cruz a Caminho do Calvário",
        "5º Mistério: A Crucificação e Morte de Jesus"
    ),
    "Mistérios Gozosos (Segunda e Sábado)" to listOf(
        "1º Mistério: A Anunciação do Anjo Gabriel à Virgem Maria",
        "2º Mistério: A Visitação de Maria à sua prima Santa Isabel",
        "3º Mistério: O Nascimento de Jesus na Gruta de Belém",
        "4º Mistério: A Apresentação do Menino Jesus no Templo",
        "5º Mistério: A Perda e o Encontro do Menino Jesus no Templo"
    ),
    "Mistérios Gloriosos (Quarta e Domingo)" to listOf(
        "1º Mistério: A Ressurreição de Nosso Senhor Jesus Cristo",
        "2º Mistério: A Ascensão de Jesus ao Céu",
        "3º Mistério: A Vinda do Espírito Santo sobre Nossa Senhora e os Apóstolos",
        "4º Mistério: A Assunção de Nossa Senhora ao Céu",
        "5º Mistério: A Coroação de Maria como Rainha do Céu e da Terra"
    ),
    "Mistérios Luminosos (Quinta-feira)" to listOf(
        "1º Mistério: O Batismo de Jesus no Rio Jordão",
        "2º Mistério: A Auto-revelação de Jesus nas Bodas de Caná",
        "3º Mistério: O Anúncio do Reino de Deus e o Convite à Conversão",
        "4º Mistério: A Transfiguração de Jesus no Monte Tabor",
        "5º Mistério: A Instituição da Eucaristia na Última Ceia"
    )
)

@Composable
fun RosaryScreen(
    currentMysteryIndex: Int,
    currentBeadIndex: Int,
    onNextBead: () -> Unit,
    onPreviousBead: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategoryIndex by remember { mutableStateOf(0) }
    val scrollState = rememberScrollState()

    val currentCategory = mysteriesData[selectedCategoryIndex]
    val currentMysteryTitle = currentCategory.second[currentMysteryIndex % 5]

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp)
            .verticalScroll(scrollState)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Title Header
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                Icons.Default.Restore,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = "O Santo Terço",
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Oração de Meditação com a Virgem Maria",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mystery Selector Tabs
        ScrollableTabRow(
            selectedTabIndex = selectedCategoryIndex,
            containerColor = MaterialTheme.colorScheme.surface,
            edgePadding = 0.dp
        ) {
            mysteriesData.forEachIndexed { index, pair ->
                Tab(
                    selected = selectedCategoryIndex == index,
                    onClick = { selectedCategoryIndex = index },
                    text = {
                        Text(
                            text = pair.first.split(" ").first() + " " + pair.first.split(" ")[1],
                            fontWeight = FontWeight.Bold
                        )
                    },
                    modifier = Modifier.testTag("rosary_tab_$index")
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Active Mystery Card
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
                Text(
                    text = currentCategory.first.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    letterSpacing = 1.2.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = currentMysteryTitle,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 16.dp),
                    color = MaterialTheme.colorScheme.outlineVariant
                )

                // Visual Beads Tracker (Pai Nosso + 10 Ave Marias + Glória)
                Text(
                    text = "Acompanhamento do Mistério",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Bead 0: Pai Nosso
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
                    // Bead 11: Glória ao Pai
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
                val prayerTitle = when (currentBeadIndex) {
                    0 -> "Pai Nosso"
                    in 1..10 -> "Ave Maria (${currentBeadIndex}/10)"
                    else -> "Glória ao Pai & Ó Meu Jesus"
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Favorite,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = prayerTitle,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                val prayerBody = when (currentBeadIndex) {
                    0 -> "Pai Nosso que estais nos Céus, santificado seja o Vosso Nome, venha a nós o Vosso Reino, seja feita a Vossa vontade assim na Terra como no Céu. O pão nosso de cada dia nos dai hoje, perdoai-nos as nossas ofensas assim como nós perdoamos a quem nos tem ofendido, e não nos deixeis cair em tentação, mas livrai-nos do Mal. Amém."
                    in 1..10 -> "Ave Maria, cheia de graça, o Senhor é convosco, bendita sois vós entre as mulheres e bendito é o fruto do vosso ventre, Jesus. Santa Maria, Mãe de Deus, rogai por nós pecadores, agora e na hora da nossa morte. Amém."
                    else -> "Glória ao Pai, ao Filho e ao Espírito Santo, como era no princípio, agora e sempre. Amém.\n\nÓ meu Jesus, perdoai-nos, livrai-nos do fogo do inferno, levai as almas todas para o Céu e socorrei principalmente as que mais precisarem."
                }

                Text(
                    text = prayerBody,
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
                        onClick = onPreviousBead,
                        modifier = Modifier.testTag("prev_bead_button")
                    ) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Anterior")
                    }

                    Button(
                        onClick = onNextBead,
                        modifier = Modifier.testTag("next_bead_button")
                    ) {
                        Text("Próxima Conta")
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.Default.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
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
