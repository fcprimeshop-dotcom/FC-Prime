package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.BibliaDatabase
import com.example.data.local.FavoriteEntity
import com.example.data.local.UserEntity
import com.example.data.local.UserSettingsEntity
import com.example.data.model.AuthProvider
import com.example.data.model.BibleBook
import com.example.data.model.BibleVerse
import com.example.data.model.DailyReading
import com.example.data.model.SearchResult
import com.example.data.model.StudyPlan
import com.example.data.model.Testament
import com.example.data.model.ThemeMode
import com.example.data.model.UserNote
import com.example.data.model.UserProfile
import com.example.data.repository.CatholicDataRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UiState(
    val currentTab: Int = 0, // 0: Liturgia Diária, 1: Bíblia, 2: Planos de Estudo, 3: Terço, 4: Favoritos, 5: Configurações
    val selectedBook: BibleBook? = null,
    val currentChapter: Int = 1,
    val currentVerses: List<BibleVerse> = emptyList(),
    val favorites: List<FavoriteEntity> = emptyList(),
    val notes: List<UserNote> = emptyList(),
    val themeMode: ThemeMode = ThemeMode.DARK_NOCTURNAL,
    val fontSizeSp: Int = 18,
    val searchQuery: String = "",
    val searchResults: List<SearchResult> = emptyList(),
    val activeStudyPlans: List<StudyPlan> = emptyList(),
    val selectedPlan: StudyPlan? = null,
    val dailyLiturgy: DailyReading? = null,
    val shareVerse: BibleVerse? = null,
    val currentRosaryMysteryIndex: Int = 0,
    val currentRosaryBeadIndex: Int = 0,
    val isLoggedIn: Boolean = false,
    val currentUser: UserProfile? = null
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: CatholicDataRepository
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        val dao = BibliaDatabase.getDatabase(application).bibliaDao()
        repository = CatholicDataRepository(dao)

        val books = repository.getBooks()
        val defaultBook = books.find { it.id == 50 } ?: books.first() // São João

        _uiState.update {
            it.copy(
                selectedBook = defaultBook,
                currentChapter = 3,
                currentVerses = repository.getVerses(defaultBook.id, 3),
                activeStudyPlans = repository.getStudyPlans(),
                dailyLiturgy = repository.getTodayLiturgy()
            )
        }

        viewModelScope.launch {
            repository.allFavorites.collect { favs ->
                _uiState.update { it.copy(favorites = favs) }
            }
        }

        viewModelScope.launch {
            repository.allNotes.collect { notesList ->
                _uiState.update { it.copy(notes = notesList) }
            }
        }

        viewModelScope.launch {
            repository.userSettings.collect { settings ->
                if (settings != null) {
                    val mode = try {
                        ThemeMode.valueOf(settings.themeMode)
                    } catch (e: Exception) {
                        ThemeMode.DARK_NOCTURNAL
                    }
                    val savedBook = books.find { it.id == settings.lastBookId } ?: defaultBook
                    
                    var restoredUser: UserProfile? = null
                    var loggedIn = false

                    if (!settings.loggedInUserEmail.isNullOrBlank()) {
                        val dbUser = repository.getUserByEmail(settings.loggedInUserEmail)
                        if (dbUser != null) {
                            val provider = try {
                                AuthProvider.valueOf(dbUser.provider)
                            } catch (e: Exception) {
                                AuthProvider.EMAIL
                            }
                            restoredUser = UserProfile(
                                name = dbUser.name,
                                email = dbUser.email,
                                provider = provider,
                                profilePicUrl = dbUser.profilePicUrl
                            )
                            loggedIn = true
                        }
                    }

                    _uiState.update { state ->
                        state.copy(
                            themeMode = mode,
                            fontSizeSp = settings.fontSizeSp,
                            selectedBook = savedBook,
                            currentChapter = settings.lastChapter,
                            currentVerses = repository.getVerses(savedBook.id, settings.lastChapter),
                            isLoggedIn = loggedIn,
                            currentUser = restoredUser
                        )
                    }
                }
            }
        }
    }

    fun selectTab(tabIndex: Int) {
        _uiState.update { it.copy(currentTab = tabIndex) }
    }

    fun selectBookAndChapter(book: BibleBook, chapter: Int) {
        val verses = repository.getVerses(book.id, chapter)
        _uiState.update {
            it.copy(
                selectedBook = book,
                currentChapter = chapter,
                currentVerses = verses,
                currentTab = 1
            )
        }
        saveCurrentPosition(book.id, chapter)
    }

    fun nextChapter() {
        val book = _uiState.value.selectedBook ?: return
        val currentCap = _uiState.value.currentChapter
        if (currentCap < book.chapterCount) {
            selectBookAndChapter(book, currentCap + 1)
        } else {
            val books = repository.getBooks()
            val nextBook = books.find { it.id == book.id + 1 }
            if (nextBook != null) {
                selectBookAndChapter(nextBook, 1)
            }
        }
    }

    fun previousChapter() {
        val book = _uiState.value.selectedBook ?: return
        val currentCap = _uiState.value.currentChapter
        if (currentCap > 1) {
            selectBookAndChapter(book, currentCap - 1)
        } else {
            val books = repository.getBooks()
            val prevBook = books.find { it.id == book.id - 1 }
            if (prevBook != null) {
                selectBookAndChapter(prevBook, prevBook.chapterCount)
            }
        }
    }

    fun toggleFavorite(verse: BibleVerse) {
        viewModelScope.launch {
            repository.toggleFavorite(verse)
        }
    }

    fun addNote(verse: BibleVerse, noteText: String) {
        viewModelScope.launch {
            repository.addNote(verse, noteText)
        }
    }

    fun deleteNote(id: Long) {
        viewModelScope.launch {
            repository.deleteNote(id)
        }
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        viewModelScope.launch {
            val results = repository.search(query)
            _uiState.update { it.copy(searchResults = results) }
        }
    }

    fun setThemeMode(mode: ThemeMode) {
        _uiState.update { it.copy(themeMode = mode) }
        saveSettings()
    }

    fun setFontSize(sp: Int) {
        val cleanSp = sp.coerceIn(14, 28)
        _uiState.update { it.copy(fontSizeSp = cleanSp) }
        saveSettings()
    }

    fun setShareVerse(verse: BibleVerse?) {
        _uiState.update { it.copy(shareVerse = verse) }
    }

    fun selectStudyPlan(plan: StudyPlan?) {
        _uiState.update { it.copy(selectedPlan = plan) }
    }

    fun togglePlanDay(planId: String, dayNumber: Int) {
        _uiState.update { state ->
            val updatedPlans = state.activeStudyPlans.map { plan ->
                if (plan.id == planId) {
                    val updatedDays = plan.days.map { day ->
                        if (day.dayNumber == dayNumber) day.copy(isDone = !day.isDone) else day
                    }
                    val completed = updatedDays.all { it.isDone }
                    plan.copy(days = updatedDays, isCompleted = completed)
                } else plan
            }
            val updatedSelected = if (state.selectedPlan?.id == planId) {
                updatedPlans.find { it.id == planId }
            } else state.selectedPlan
            state.copy(activeStudyPlans = updatedPlans, selectedPlan = updatedSelected)
        }
    }

    fun nextRosaryBead() {
        _uiState.update { state ->
            var bead = state.currentRosaryBeadIndex + 1
            var mystery = state.currentRosaryMysteryIndex
            if (bead > 11) {
                bead = 0
                mystery = (mystery + 1) % 5
            }
            state.copy(currentRosaryBeadIndex = bead, currentRosaryMysteryIndex = mystery)
        }
    }

    fun previousRosaryBead() {
        _uiState.update { state ->
            var bead = state.currentRosaryBeadIndex - 1
            var mystery = state.currentRosaryMysteryIndex
            if (bead < 0) {
                bead = 11
                mystery = if (mystery == 0) 4 else mystery - 1
            }
            state.copy(currentRosaryBeadIndex = bead, currentRosaryMysteryIndex = mystery)
        }
    }

    fun registerWithEmail(
        name: String,
        email: String,
        password: String,
        onError: (String) -> Unit,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            val existing = repository.getUserByEmail(email.trim().lowercase())
            if (existing != null) {
                onError("Este e-mail já está cadastrado. Tente entrar.")
                return@launch
            }

            val userEntity = UserEntity(
                email = email.trim().lowercase(),
                name = name.trim().ifBlank { "Fiel Católico" },
                passwordHash = password,
                provider = AuthProvider.EMAIL.name
            )
            repository.saveUser(userEntity)

            val profile = UserProfile(
                name = userEntity.name,
                email = userEntity.email,
                provider = AuthProvider.EMAIL
            )

            saveSettings(loggedInUserEmail = userEntity.email)
            _uiState.update { it.copy(isLoggedIn = true, currentUser = profile) }
            onSuccess()
        }
    }

    fun loginWithEmail(
        email: String,
        password: String,
        onError: (String) -> Unit,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            val cleanEmail = email.trim().lowercase()
            val user = repository.getUserByEmail(cleanEmail)

            if (user != null) {
                if (user.passwordHash == password) {
                    val profile = UserProfile(
                        name = user.name,
                        email = user.email,
                        provider = try { AuthProvider.valueOf(user.provider) } catch (e: Exception) { AuthProvider.EMAIL },
                        profilePicUrl = user.profilePicUrl
                    )
                    saveSettings(loggedInUserEmail = user.email)
                    _uiState.update { it.copy(isLoggedIn = true, currentUser = profile) }
                    onSuccess()
                } else {
                    onError("Senha incorreta. Verifique suas credenciais.")
                }
            } else {
                // Register and login automatically with entered credentials
                val name = cleanEmail.substringBefore("@").replace(".", " ").capitalize()
                val newUser = UserEntity(
                    email = cleanEmail,
                    name = if (name.isNotBlank()) name else "Fiel Católico",
                    passwordHash = password,
                    provider = AuthProvider.EMAIL.name
                )
                repository.saveUser(newUser)

                val profile = UserProfile(
                    name = newUser.name,
                    email = newUser.email,
                    provider = AuthProvider.EMAIL
                )
                saveSettings(loggedInUserEmail = newUser.email)
                _uiState.update { it.copy(isLoggedIn = true, currentUser = profile) }
                onSuccess()
            }
        }
    }

    fun loginWithGoogle(name: String = "Fiel Católico", email: String = "usuario.google@gmail.com") {
        viewModelScope.launch {
            val cleanEmail = email.trim().lowercase()
            val userEntity = UserEntity(
                email = cleanEmail,
                name = name.trim().ifBlank { "Fiel Católico" },
                passwordHash = "",
                provider = AuthProvider.GOOGLE.name
            )
            repository.saveUser(userEntity)

            val profile = UserProfile(
                name = userEntity.name,
                email = userEntity.email,
                provider = AuthProvider.GOOGLE
            )
            saveSettings(loggedInUserEmail = userEntity.email)
            _uiState.update { it.copy(isLoggedIn = true, currentUser = profile) }
        }
    }

    fun loginWithFacebook(name: String = "Fiel Católico", email: String = "usuario.facebook@gmail.com") {
        viewModelScope.launch {
            val cleanEmail = email.trim().lowercase()
            val userEntity = UserEntity(
                email = cleanEmail,
                name = name.trim().ifBlank { "Fiel Católico" },
                passwordHash = "",
                provider = AuthProvider.FACEBOOK.name
            )
            repository.saveUser(userEntity)

            val profile = UserProfile(
                name = userEntity.name,
                email = userEntity.email,
                provider = AuthProvider.FACEBOOK
            )
            saveSettings(loggedInUserEmail = userEntity.email)
            _uiState.update { it.copy(isLoggedIn = true, currentUser = profile) }
        }
    }

    fun loginAsGuest() {
        viewModelScope.launch {
            val guestEmail = "convidado@bibliacatolica.com"
            val userEntity = UserEntity(
                email = guestEmail,
                name = "Visitante Abençoado",
                passwordHash = "",
                provider = AuthProvider.GUEST.name
            )
            repository.saveUser(userEntity)

            val profile = UserProfile(
                name = userEntity.name,
                email = userEntity.email,
                provider = AuthProvider.GUEST
            )
            saveSettings(loggedInUserEmail = userEntity.email)
            _uiState.update { it.copy(isLoggedIn = true, currentUser = profile) }
        }
    }

    fun logout() {
        viewModelScope.launch {
            saveSettings(loggedInUserEmail = "")
            _uiState.update { it.copy(isLoggedIn = false, currentUser = null) }
        }
    }

    private fun saveCurrentPosition(bookId: Int, chapter: Int) {
        saveSettings(lastBookId = bookId, lastChapter = chapter)
    }

    private fun saveSettings(
        lastBookId: Int = _uiState.value.selectedBook?.id ?: 50,
        lastChapter: Int = _uiState.value.currentChapter,
        loggedInUserEmail: String? = _uiState.value.currentUser?.email
    ) {
        viewModelScope.launch {
            repository.updateSettings(
                UserSettingsEntity(
                    id = 1,
                    themeMode = _uiState.value.themeMode.name,
                    fontSizeSp = _uiState.value.fontSizeSp,
                    lastBookId = lastBookId,
                    lastChapter = lastChapter,
                    loggedInUserEmail = loggedInUserEmail
                )
            )
        }
    }
}
