package com.example.ui.screens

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
import androidx.compose.material.icons.filled.AddComment
import androidx.compose.material.icons.filled.ArrowBackIos
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.FavoriteEntity
import com.example.data.model.BibleBook
import com.example.data.model.BibleVerse
import com.example.data.model.Testament

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BibleScreen(
    books: List<BibleBook>,
    selectedBook: BibleBook?,
    currentChapter: Int,
    verses: List<BibleVerse>,
    favorites: List<FavoriteEntity>,
    fontSizeSp: Int,
    onSelectBookAndChapter: (BibleBook, Int) -> Unit,
    onNextChapter: () -> Unit,
    onPreviousChapter: () -> Unit,
    onToggleFavorite: (BibleVerse) -> Unit,
    onAddNote: (BibleVerse, String) -> Unit,
    onShareVerse: (BibleVerse) -> Unit,
    onChangeFontSize: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    if (selectedBook == null) return

    var showBookPicker by remember { mutableStateOf(false) }
    var selectedTestamentFilter by remember { mutableStateOf<Testament?>(null) }
    var noteVerseTarget by remember { mutableStateOf<BibleVerse?>(null) }
    var noteInputText by remember { mutableStateOf("") }
    var showFontSizePicker by remember { mutableStateOf(false) }

    val favKeys = remember(favorites) { favorites.map { it.verseKey }.toSet() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Book & Chapter Header Switcher Bar
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Book Name & Chapter Button
                    Card(
                        onClick = { showBookPicker = true },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("book_selector_button")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                Icons.Default.MenuBook,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "${selectedBook.name}, Cap. $currentChapter",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    // Font Size Adjust Button
                    IconButton(
                        onClick = { showFontSizePicker = true },
                        modifier = Modifier.testTag("font_size_button")
                    ) {
                        Icon(
                            Icons.Default.FormatSize,
                            contentDescription = "Tamanho do Texto",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Chapter Selector Bar (1..chapterCount)
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    items(selectedBook.chapterCount) { index ->
                        val cap = index + 1
                        val isSelected = cap == currentChapter
                        Surface(
                            onClick = { onSelectBookAndChapter(selectedBook, cap) },
                            shape = CircleShape,
                            color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .size(36.dp)
                                .testTag("chapter_pill_$cap")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "$cap",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }
                    }
                }
            }
        }

        // Verses List Reader
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(verses) { verse ->
                val verseKey = "${verse.bookName}_${verse.chapter}_${verse.verseNumber}"
                val isFav = favKeys.contains(verseKey)

                VerseItemCard(
                    verse = verse,
                    isFavorite = isFav,
                    fontSizeSp = fontSizeSp,
                    onToggleFavorite = { onToggleFavorite(verse) },
                    onAddNote = {
                        noteVerseTarget = verse
                        noteInputText = ""
                    },
                    onShare = { onShareVerse(verse) }
                )
            }

            // Chapter Navigation Footer
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onPreviousChapter,
                        enabled = !(selectedBook.id == 1 && currentChapter == 1),
                        modifier = Modifier.testTag("prev_chapter_button")
                    ) {
                        Icon(Icons.Default.ArrowBackIos, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Capítulo Anterior")
                    }

                    Button(
                        onClick = onNextChapter,
                        modifier = Modifier.testTag("next_chapter_button")
                    ) {
                        Text("Próximo Capítulo")
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.Default.ArrowForwardIos, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }

    // Modal Book Picker Sheet
    if (showBookPicker) {
        ModalBottomSheet(onDismissRequest = { showBookPicker = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Livros da Bíblia Sagrada Católica (73 Livros)",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    FilterChipPill(
                        label = "Todos",
                        isSelected = selectedTestamentFilter == null,
                        onClick = { selectedTestamentFilter = null }
                    )
                    FilterChipPill(
                        label = "Antigo Testamento (46)",
                        isSelected = selectedTestamentFilter == Testament.ANTIGO_TESTAMENTO,
                        onClick = { selectedTestamentFilter = Testament.ANTIGO_TESTAMENTO }
                    )
                    FilterChipPill(
                        label = "Novo Testamento (27)",
                        isSelected = selectedTestamentFilter == Testament.NOVO_TESTAMENTO,
                        onClick = { selectedTestamentFilter = Testament.NOVO_TESTAMENTO }
                    )
                }

                val filteredBooks = books.filter {
                    selectedTestamentFilter == null || it.testament == selectedTestamentFilter
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(filteredBooks) { book ->
                        Card(
                            onClick = {
                                showBookPicker = false
                                onSelectBookAndChapter(book, 1)
                            },
                            colors = CardDefaults.cardColors(
                                containerColor = if (book.id == selectedBook.id) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = book.name,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = if (book.id == selectedBook.id) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                                        )
                                        if (book.isDeuterocanonical) {
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Surface(
                                                color = MaterialTheme.colorScheme.secondaryContainer,
                                                shape = RoundedCornerShape(4.dp)
                                            ) {
                                                Text(
                                                    text = "Católico",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                    }
                                    Text(
                                        text = "${book.category} • ${book.chapterCount} Capítulos",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text(
                                    text = book.abbrev,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Add Note Dialog
    if (noteVerseTarget != null) {
        AlertDialog(
            onDismissRequest = { noteVerseTarget = null },
            title = {
                Text(
                    text = "Anotação Pessoal",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    Text(
                        text = "${noteVerseTarget?.bookName} ${noteVerseTarget?.chapter}:${noteVerseTarget?.verseNumber}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "\"${noteVerseTarget?.text}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = noteInputText,
                        onValueChange = { noteInputText = it },
                        placeholder = { Text("Escreva sua reflexão ou oração...") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val v = noteVerseTarget
                        if (v != null && noteInputText.isNotBlank()) {
                            onAddNote(v, noteInputText)
                        }
                        noteVerseTarget = null
                    }
                ) {
                    Text("Salvar Nota")
                }
            },
            dismissButton = {
                TextButton(onClick = { noteVerseTarget = null }) {
                    Text("Cancelar")
                }
            }
        )
    }

    // Font Size Adjust Dialog
    if (showFontSizePicker) {
        AlertDialog(
            onDismissRequest = { showFontSizePicker = false },
            title = { Text("Tamanho do Texto", fontWeight = FontWeight.Bold) },
            text = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(onClick = { onChangeFontSize(fontSizeSp - 2) }) {
                        Text("A-")
                    }
                    Text(
                        text = "${fontSizeSp} sp",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    OutlinedButton(onClick = { onChangeFontSize(fontSizeSp + 2) }) {
                        Text("A+")
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showFontSizePicker = false }) {
                    Text("Concluído")
                }
            }
        )
    }
}

@Composable
fun VerseItemCard(
    verse: BibleVerse,
    isFavorite: Boolean,
    fontSizeSp: Int,
    onToggleFavorite: () -> Unit,
    onAddNote: () -> Unit,
    onShare: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("verse_item_${verse.verseNumber}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = "${verse.verseNumber}",
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = (fontSizeSp - 2).sp),
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(end = 12.dp, top = 2.dp)
                )

                Text(
                    text = verse.text,
                    style = MaterialTheme.typography.bodyLarge.copy(fontSize = fontSizeSp.sp),
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = (fontSizeSp + 8).sp,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onToggleFavorite, modifier = Modifier.size(36.dp)) {
                    Icon(
                        if (isFavorite) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                        contentDescription = "Favorito",
                        tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                    )
                }

                IconButton(onClick = onAddNote, modifier = Modifier.size(36.dp)) {
                    Icon(
                        Icons.Default.AddComment,
                        contentDescription = "Adicionar Nota",
                        tint = MaterialTheme.colorScheme.outline
                    )
                }

                IconButton(onClick = onShare, modifier = Modifier.size(36.dp)) {
                    Icon(
                        Icons.Default.Share,
                        contentDescription = "Compartilhar",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
fun FilterChipPill(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}
