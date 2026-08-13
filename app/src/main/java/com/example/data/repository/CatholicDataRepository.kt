package com.example.data.repository

import com.example.data.local.BibliaDao
import com.example.data.local.FavoriteEntity
import com.example.data.local.NoteEntity
import com.example.data.local.PlanProgressEntity
import com.example.data.local.UserEntity
import com.example.data.local.UserSettingsEntity
import com.example.data.model.BibleBook
import com.example.data.model.BibleVerse
import com.example.data.model.DailyReading
import com.example.data.model.HighlightColor
import com.example.data.model.SearchResult
import com.example.data.model.StudyPlan
import com.example.data.model.StudyPlanDay
import com.example.data.model.Testament
import com.example.data.model.UserNote
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CatholicDataRepository(private val bibliaDao: BibliaDao) {

    fun getBooks(): List<BibleBook> = CatholicBibleContent.books

    fun getVerses(bookId: Int, chapter: Int): List<BibleVerse> {
        return CatholicBibleContent.getVersesForChapter(bookId, chapter)
    }

    // Favorites Flow
    val allFavorites: Flow<List<FavoriteEntity>> = bibliaDao.getAllFavorites()

    suspend fun toggleFavorite(verse: BibleVerse) {
        val key = "${verse.bookName}_${verse.chapter}_${verse.verseNumber}"
        if (bibliaDao.isFavorite(key)) {
            bibliaDao.deleteFavorite(key)
        } else {
            bibliaDao.insertFavorite(
                FavoriteEntity(
                    verseKey = key,
                    bookId = verse.bookId,
                    bookName = verse.bookName,
                    chapter = verse.chapter,
                    verseNumber = verse.verseNumber,
                    text = verse.text,
                    highlightColorName = verse.highlightColor.name
                )
            )
        }
    }

    suspend fun isFavorite(bookName: String, chapter: Int, verseNumber: Int): Boolean {
        return bibliaDao.isFavorite("${bookName}_${chapter}_${verseNumber}")
    }

    // Notes
    val allNotes: Flow<List<UserNote>> = bibliaDao.getAllNotes().map { entities ->
        entities.map {
            UserNote(
                id = it.id,
                bookName = it.bookName,
                chapter = it.chapter,
                verseNumber = it.verseNumber,
                verseText = it.verseText,
                noteText = it.noteText,
                timestamp = it.timestamp
            )
        }
    }

    suspend fun addNote(verse: BibleVerse, noteText: String) {
        bibliaDao.insertNote(
            NoteEntity(
                bookName = verse.bookName,
                chapter = verse.chapter,
                verseNumber = verse.verseNumber,
                verseText = verse.text,
                noteText = noteText
            )
        )
    }

    suspend fun deleteNote(id: Long) {
        bibliaDao.deleteNote(id)
    }

    // User Settings
    val userSettings: Flow<UserSettingsEntity?> = bibliaDao.getUserSettings()

    suspend fun updateSettings(settings: UserSettingsEntity) {
        bibliaDao.updateUserSettings(settings)
    }

    // User Authentication Repository Methods
    suspend fun getUserByEmail(email: String): UserEntity? {
        return bibliaDao.getUserByEmail(email)
    }

    suspend fun saveUser(user: UserEntity) {
        bibliaDao.insertUser(user)
    }

    // Study Plans
    fun getStudyPlans(): List<StudyPlan> {
        return listOf(
            StudyPlan(
                id = "plan_evangelhos",
                title = "Os Quatro Evangelhos em 30 Dias",
                category = "Novo Testamento",
                description = "Caminhe com Jesus Cristo através dos relatos de Mateus, Marcos, Lucas e João.",
                totalDays = 30,
                currentDay = 1,
                isCompleted = false,
                days = generatePlanDays("Os Evangelhos", 30)
            ),
            StudyPlan(
                id = "plan_salmos",
                title = "Oitava de Louvor nos Salmos",
                category = "Oração & Sabedoria",
                description = "Medite nos salmos mais profundos da tradição católica para consolo e louvor diário.",
                totalDays = 15,
                currentDay = 3,
                isCompleted = false,
                days = generatePlanDays("Os Salmos", 15)
            ),
            StudyPlan(
                id = "plan_maria",
                title = "Maria na Sagrada Escritura",
                category = "Mariologia",
                description = "Descubra as prefigurações e o papel da Santíssima Virgem desde o Gênesis ao Apocalipse.",
                totalDays = 7,
                currentDay = 1,
                isCompleted = false,
                days = listOf(
                    StudyPlanDay(1, "A Nova Eva", "Gênesis 3:15", "A promessa do Protoevangelho e a vitória da Mulher."),
                    StudyPlanDay(2, "A Arca da Nova Aliança", "Êxodo 40 / Lucas 1", "Como Maria carrega a presença viva de Deus."),
                    StudyPlanDay(3, "A Anunciação", "São Lucas 1:26-38", "'Eis aqui a serva do Senhor, faça-se em mim segundo a tua palavra.'"),
                    StudyPlanDay(4, "A Visitação & Magnificat", "São Lucas 1:39-56", "'A minha alma engrandece o Senhor!'"),
                    StudyPlanDay(5, "Bodas de Caná", "São João 2:1-11", "'Fazei tudo o que Ele vos disser.'"),
                    StudyPlanDay(6, "Junto à Cruz", "São João 19:25-27", "'Eis aí a tua mãe.'"),
                    StudyPlanDay(7, "A Mulher Revestida de Sol", "Apocalipse 12:1-6", "A Virgem coroada e a vitória de Cristo.")
                )
            ),
            StudyPlan(
                id = "plan_deuterocanonicos",
                title = "Livros Deuterocanônicos da Igreja",
                category = "Tradição Católica",
                description = "Conheça os livros de Tobias, Judite, Sabedoria, Baruc, Eclesiástico e Macabeus.",
                totalDays = 10,
                currentDay = 1,
                isCompleted = false,
                days = generatePlanDays("Deuterocanônicos", 10)
            )
        )
    }

    private fun generatePlanDays(prefix: String, count: Int): List<StudyPlanDay> {
        return (1..count).map { day ->
            StudyPlanDay(
                dayNumber = day,
                title = "$prefix - Dia $day",
                readingRef = "Capítulo $day",
                devotionalText = "Meditação e reflexão do dia $day para fortalecimento da vida de oração e fé."
            )
        }
    }

    // Search
    fun search(query: String): List<SearchResult> {
        if (query.isBlank() || query.length < 2) return emptyList()
        val results = mutableListOf<SearchResult>()
        val cleanQuery = query.lowercase(Locale.getDefault())

        for (book in CatholicBibleContent.books) {
            val verses = CatholicBibleContent.getVersesForChapter(book.id, 1)
            for (v in verses) {
                if (v.text.lowercase(Locale.getDefault()).contains(cleanQuery) ||
                    v.bookName.lowercase(Locale.getDefault()).contains(cleanQuery)
                ) {
                    results.add(
                        SearchResult(
                            verse = v,
                            matchSnippet = v.text
                        )
                    )
                }
                if (results.size >= 30) break
            }
            if (results.size >= 30) break
        }
        return results
    }

    // Daily Liturgy Content
    fun getTodayLiturgy(): DailyReading {
        val dateFormat = SimpleDateFormat("dd 'de' MMMM 'de' yyyy", Locale("pt", "BR"))
        val todayStr = dateFormat.format(Date())

        return DailyReading(
            dateString = todayStr,
            liturgicalTitle = "Tempo Comum - Liturgia Diária",
            liturgicalColor = "Verde",
            firstReadingRef = "Romanos 5, 12.15b.17-19.20b-21",
            firstReadingText = "Irmãos: Como por um só homem entrou o pecado no mundo, e pelo pecado a morte, assim a morte passou a todos os homens... Onde abundou o pecado, superabundou a graça de Deus por Nosso Senhor Jesus Cristo.",
            psalmRef = "Salmo 39 (40)",
            psalmText = "Sacrifício e oferenda não quisestes, mas abristes os meus ouvidos. Não me pedistes holocausto nem vítima pelo pecado. Então eu disse: 'Eis que venho, Senhor!'",
            psalmResponse = "Eis que venho, Senhor, com prazer fazer a vossa vontade!",
            gospelRef = "São Lucas 12, 35-38",
            gospelText = "Naquele tempo, disse Jesus aos seus discípulos: 'Estarão cingidos os vossos rins e acesas as vossas lâmpadas. Sede semelhantes a homens que esperam o seu senhor voltar das núpcias, para lhe abrirem a porta logo que chegar e bater. Bem-aventurados aqueles servos que o senhor, ao chegar, encontrar vigilantes!'",
            reflectionTitle = "Vigilância Cristã e Amor Santo",
            reflectionText = "A liturgia de hoje nos convida à constante vigilância do coração. A lâmpada acesa simboliza a fé viva e a caridade operante. Na tradição católica, ser um servo vigilante significa viver cada dia em estado de graça, nutridos pelos Sacramentos e prontos para encontrar o Senhor.",
            saintName = "São Francisco de Assis",
            saintBio = "Nascido em 1181 na Itália, São Francisco renunciou à riqueza de sua família para abraçar a 'Dona Pobreza'. Fundador da Ordem dos Frades Menores, recebeu os estigmas da Paixão e é patrono da ecologia e dos animais.",
            saintPatronage = "Animais, Ecologia, Comerciantes"
        )
    }
}
