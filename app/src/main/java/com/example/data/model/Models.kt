package com.example.data.model

enum class Testament {
    ANTIGO_TESTAMENTO,
    NOVO_TESTAMENTO
}

enum class ThemeMode {
    LIGHT,          // Liturgia Clara
    DARK_NOCTURNAL, // Liturgia Noturna (Velvet Charcoal & Sacred Gold)
    SEPIA           // Pergaminho
}

enum class HighlightColor(val hex: Long, val displayName: String) {
    NONE(0x00000000, "Sem Cor"),
    GOLD(0x40D4AF37, "Dourado Sagrado"),
    BLUE(0x403B82F6, "Azul Mariano"),
    GREEN(0x4022C55E, "Verde Esperança"),
    ROSE(0x40EC4899, "Rosa Alegria")
}

enum class AuthProvider(val displayName: String) {
    EMAIL("E-mail"),
    GOOGLE("Google"),
    FACEBOOK("Facebook"),
    GUEST("Convidado")
}

data class UserProfile(
    val name: String,
    val email: String,
    val provider: AuthProvider,
    val profilePicUrl: String? = null
)

data class BibleBook(
    val id: Int,
    val name: String,
    val abbrev: String,
    val testament: Testament,
    val category: String,
    val chapterCount: Int,
    val isDeuterocanonical: Boolean = false
)

data class BibleVerse(
    val bookId: Int,
    val bookName: String,
    val chapter: Int,
    val verseNumber: Int,
    val text: String,
    val isFavorite: Boolean = false,
    val highlightColor: HighlightColor = HighlightColor.NONE,
    val note: String? = null
)

data class DailyReading(
    val dateString: String,
    val liturgicalTitle: String,
    val liturgicalColor: String, // e.g. Verde, Roxo, Branco, Vermelho
    val firstReadingRef: String,
    val firstReadingText: String,
    val psalmRef: String,
    val psalmText: String,
    val psalmResponse: String,
    val secondReadingRef: String? = null,
    val secondReadingText: String? = null,
    val gospelRef: String,
    val gospelText: String,
    val reflectionTitle: String,
    val reflectionText: String,
    val saintName: String,
    val saintBio: String,
    val saintPatronage: String
)

data class StudyPlan(
    val id: String,
    val title: String,
    val category: String,
    val description: String,
    val totalDays: Int,
    val currentDay: Int,
    val isCompleted: Boolean,
    val days: List<StudyPlanDay>
)

data class StudyPlanDay(
    val dayNumber: Int,
    val title: String,
    val readingRef: String,
    val devotionalText: String,
    val isDone: Boolean = false
)

data class UserNote(
    val id: Long = 0,
    val bookName: String,
    val chapter: Int,
    val verseNumber: Int,
    val verseText: String,
    val noteText: String,
    val timestamp: Long = System.currentTimeMillis()
)

data class SearchResult(
    val verse: BibleVerse,
    val matchSnippet: String
)
