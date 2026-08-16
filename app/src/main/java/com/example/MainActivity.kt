package com.example

import java.util.Calendar
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import com.example.reminder.RosaryReminderManager
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Church
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.BibleVerse
import com.example.data.repository.CatholicBibleContent
import com.example.ui.MainViewModel
import com.example.ui.auth.AuthViewModel
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.BibleScreen
import com.example.ui.screens.CatholicDevotionsScreen
import com.example.ui.screens.CatholicLentsScreen
import com.example.ui.screens.FavoritesAndShareScreen
import com.example.ui.screens.ProfileSettingsScreen
import com.example.ui.screens.RosaryScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.TodayScreen
import com.example.ui.screens.VerseShareDialog
import com.example.ui.theme.BibliaCatolicaTheme
import com.example.ui.utils.shareText

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()
    private val authViewModel: AuthViewModel by viewModels()

    private val requestNotificationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { _ -> }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize Notification Channel for Rosary Reminders
        RosaryReminderManager.createNotificationChannel(this)

        // Request POST_NOTIFICATIONS on Android 13+ (API 33+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestNotificationPermissionLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
        }

        // Check if opened from Rosary reminder notification
        val openTab = intent.getIntExtra("open_tab", -1)
        if (openTab != -1) {
            viewModel.selectTab(openTab)
        }

        setContent {
            val uiState by viewModel.uiState.collectAsState()
            val context = LocalContext.current

            BibliaCatolicaTheme(themeMode = uiState.themeMode) {
                if (!uiState.isLoggedIn) {
                    AuthScreen(
                        onLoginWithEmail = { email, password, onError ->
                            authViewModel.signInWithEmail(
                                email = email,
                                password = password,
                                onSuccess = { cleanEmail, name ->
                                    viewModel.loginWithEmail(cleanEmail, password, onError = {}, onSuccess = {})
                                },
                                onError = { errorMsg ->
                                    viewModel.loginWithEmail(email, password, onError = { onError(errorMsg) }, onSuccess = {})
                                }
                            )
                        },
                        onRegisterWithEmail = { name, email, password, onError ->
                            authViewModel.registerWithEmail(
                                name = name,
                                email = email,
                                password = password,
                                onSuccess = { cleanEmail, userName ->
                                    viewModel.registerWithEmail(userName, cleanEmail, password, onError = {}, onSuccess = {})
                                },
                                onError = { errorMsg ->
                                    viewModel.registerWithEmail(name, email, password, onError = { onError(errorMsg) }, onSuccess = {})
                                }
                            )
                        },
                        onLoginWithGoogle = {
                            authViewModel.signInWithGoogle(
                                context = context,
                                onSuccess = { email, name ->
                                    viewModel.loginWithGoogle(name = name, email = email)
                                },
                                onError = { _ ->
                                    viewModel.loginWithGoogle(name = "Fiel Católico", email = "usuario.google@gmail.com")
                                }
                            )
                        },
                        onLoginWithFacebook = {
                            viewModel.loginWithFacebook()
                        },
                        onLoginAsGuest = {
                            viewModel.loginAsGuest()
                        }
                    )
                } else {
                    MainAppStructure(
                        viewModel = viewModel,
                        uiState = uiState
                    )
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        val openTab = intent.getIntExtra("open_tab", -1)
        if (openTab != -1) {
            viewModel.selectTab(openTab)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppStructure(
    viewModel: MainViewModel,
    uiState: com.example.ui.UiState
) {
    val books = CatholicBibleContent.books
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Bíblia Católica",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                modifier = Modifier.testTag("app_top_bar")
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp,
                modifier = Modifier.testTag("bottom_navigation_bar")
            ) {
                NavigationBarItem(
                    selected = uiState.currentTab == 0,
                    onClick = { viewModel.selectTab(0) },
                    icon = { Icon(Icons.Default.AutoStories, contentDescription = "Hoje") },
                    label = { Text("Hoje") },
                    modifier = Modifier.testTag("nav_tab_0")
                )
                NavigationBarItem(
                    selected = uiState.currentTab == 1,
                    onClick = { viewModel.selectTab(1) },
                    icon = { Icon(Icons.Default.MenuBook, contentDescription = "Bíblia") },
                    label = { Text("Bíblia") },
                    modifier = Modifier.testTag("nav_tab_1")
                )
                NavigationBarItem(
                    selected = uiState.currentTab == 2,
                    onClick = { viewModel.selectTab(2) },
                    icon = { Icon(Icons.Default.Church, contentDescription = "Devoções") },
                    label = { Text("Devoções") },
                    modifier = Modifier.testTag("nav_tab_2")
                )
                NavigationBarItem(
                    selected = uiState.currentTab == 3,
                    onClick = { viewModel.selectTab(3) },
                    icon = { Icon(Icons.Default.Restore, contentDescription = "Terço") },
                    label = { Text("Terço") },
                    modifier = Modifier.testTag("nav_tab_3")
                )
                NavigationBarItem(
                    selected = uiState.currentTab == 4,
                    onClick = { viewModel.selectTab(4) },
                    icon = { Icon(Icons.Default.Bookmark, contentDescription = "Favoritos") },
                    label = { Text("Favoritos") },
                    modifier = Modifier.testTag("nav_tab_4")
                )
                NavigationBarItem(
                    selected = uiState.currentTab == 5,
                    onClick = { viewModel.selectTab(5) },
                    icon = { Icon(Icons.Default.Search, contentDescription = "Busca") },
                    label = { Text("Busca") },
                    modifier = Modifier.testTag("nav_tab_5")
                )
                NavigationBarItem(
                    selected = uiState.currentTab == 6,
                    onClick = { viewModel.selectTab(6) },
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Ajustes") },
                    label = { Text("Ajustes") },
                    modifier = Modifier.testTag("nav_tab_6")
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (uiState.currentTab) {
                0 -> TodayScreen(
                    reading = uiState.dailyLiturgy,
                    isLoading = uiState.isLoadingLiturgy,
                    selectedCalendarMillis = uiState.selectedCalendarTimeMillis,
                    onPreviousDay = { viewModel.previousDayLiturgy() },
                    onNextDay = { viewModel.nextDayLiturgy() },
                    onToday = { viewModel.resetToTodayLiturgy() },
                    onDateSelected = { cal -> viewModel.loadLiturgyForDate(cal) },
                    onOpenEucharisticPrayers = { viewModel.openEucharisticPrayers() },
                    onShareVerseText = { text ->
                        shareText(context, text, "Compartilhar Liturgia Diária")
                    }
                )
                1 -> BibleScreen(
                    books = books,
                    selectedBook = uiState.selectedBook,
                    currentChapter = uiState.currentChapter,
                    verses = uiState.currentVerses,
                    favorites = uiState.favorites,
                    fontSizeSp = uiState.fontSizeSp,
                    onSelectBookAndChapter = { book, ch -> viewModel.selectBookAndChapter(book, ch) },
                    onNextChapter = { viewModel.nextChapter() },
                    onPreviousChapter = { viewModel.previousChapter() },
                    onToggleFavorite = { verse -> viewModel.toggleFavorite(verse) },
                    onAddNote = { verse, note -> viewModel.addNote(verse, note) },
                    onShareVerse = { verse -> viewModel.setShareVerse(verse) },
                    onChangeFontSize = { sp -> viewModel.setFontSize(sp) }
                )
                2 -> CatholicDevotionsScreen(
                    allLents = uiState.allLentPeriods,
                    selectedLent = uiState.selectedLentPeriod,
                    selectedMonthFilter = uiState.selectedLentMonthFilter,
                    onSelectLent = { lent -> viewModel.selectLentPeriod(lent) },
                    onSelectMonthFilter = { month -> viewModel.setLentMonthFilter(month) },
                    devotionsSubTab = uiState.devotionsSubTab,
                    onSelectSubTab = { tab -> viewModel.setDevotionsSubTab(tab) },
                    allNovenas = uiState.allNovenas,
                    userNovenas = uiState.userNovenas,
                    selectedNovena = uiState.selectedNovena,
                    selectedNovenaCategory = uiState.selectedNovenaCategory,
                    onSelectNovena = { novena -> viewModel.selectNovena(novena) },
                    onSelectNovenaCategory = { cat -> viewModel.selectNovenaCategory(cat) },
                    onStartNovena = { id, intention, time -> viewModel.startUserNovena(id, intention, time) },
                    onToggleNovenaDay = { id, day -> viewModel.toggleNovenaDay(id, day) },
                    onUpdateNovenaIntention = { id, intention -> viewModel.updateNovenaIntention(id, intention) },
                    onRemoveNovena = { id -> viewModel.removeUserNovena(id) },
                    onCreateCustomNovena = { saint, title, intention, prayer ->
                        viewModel.createCustomNovena(saint, title, intention, prayer)
                    },
                    onDateSelectedForLiturgy = { cal ->
                        viewModel.loadLiturgyForDate(cal)
                        viewModel.selectTab(0)
                    },
                    allEucharisticPrayers = uiState.allEucharisticPrayers,
                    selectedEucharisticPrayer = uiState.selectedEucharisticPrayer,
                    onSelectEucharisticPrayer = { p -> viewModel.selectEucharisticPrayer(p) }
                )
                3 -> RosaryScreen(
                    currentMysteryIndex = uiState.currentRosaryMysteryIndex,
                    currentBeadIndex = uiState.currentRosaryBeadIndex,
                    onNextBead = { viewModel.nextRosaryBead() },
                    onPreviousBead = { viewModel.previousRosaryBead() }
                )
                4 -> FavoritesAndShareScreen(
                    favorites = uiState.favorites,
                    notes = uiState.notes,
                    shareVerseTarget = uiState.shareVerse,
                    onRemoveFavorite = { verse -> viewModel.toggleFavorite(verse) },
                    onDeleteNote = { id -> viewModel.deleteNote(id) },
                    onShareVerse = { verse -> viewModel.setShareVerse(verse) },
                    onCloseShareDialog = { viewModel.setShareVerse(null) },
                    onOpenVerseInReader = { bookId, bookName, cap ->
                        val b = books.find { it.id == bookId } ?: books.first()
                        viewModel.selectBookAndChapter(b, cap)
                    }
                )
                5 -> SearchScreen(
                    searchQuery = uiState.searchQuery,
                    searchResults = uiState.searchResults,
                    allBooks = books,
                    onQueryChanged = { query -> viewModel.onSearchQueryChanged(query) },
                    onSelectVerseResult = { bookId, bookName, cap ->
                        val b = books.find { it.id == bookId } ?: books.first()
                        viewModel.selectBookAndChapter(b, cap)
                    },
                    onShareVerse = { verse -> viewModel.setShareVerse(verse) }
                )
                6 -> ProfileSettingsScreen(
                    currentUser = uiState.currentUser,
                    currentThemeMode = uiState.themeMode,
                    fontSizeSp = uiState.fontSizeSp,
                    onSetThemeMode = { mode -> viewModel.setThemeMode(mode) },
                    onSetFontSize = { sp -> viewModel.setFontSize(sp) },
                    onLogout = { viewModel.logout() }
                )
            }

            // Global Verse Share Dialog
            if (uiState.shareVerse != null) {
                VerseShareDialog(
                    verse = uiState.shareVerse,
                    onClose = { viewModel.setShareVerse(null) }
                )
            }
        }
    }
}
