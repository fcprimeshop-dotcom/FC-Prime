package com.example.data.model

enum class NovenaCategory(val displayName: String, val iconEmoji: String) {
    TODAS("Todas", "✨"),
    SANTOS("Santos da Igreja", "🕊️"),
    MARIANAS("Nossa Senhora", "👑"),
    JESUS("Jesus Cristo", "✝️"),
    ARCANJOS("Arcanjos & Anjos", "🛡️"),
    CAUSAS_URGENTES("Causas Urgentes & Impossíveis", "⚡")
}

data class CatholicNovena(
    val id: String,
    val saintName: String,
    val title: String,
    val subtitle: String,
    val patronage: String,
    val feastDay: String,
    val category: NovenaCategory,
    val introText: String,
    val openingPrayer: String,
    val days: List<NovenaDay>,
    val closingPrayer: String,
    val isCustom: Boolean = false
)

data class NovenaDay(
    val dayNumber: Int,
    val dayTitle: String,
    val scriptureRef: String,
    val meditation: String,
    val prayerText: String,
    val virtueOrPractice: String
)

data class UserNovenaTracker(
    val novenaId: String,
    val personalIntention: String = "",
    val startDateMillis: Long = System.currentTimeMillis(),
    val completedDays: List<Int> = emptyList(),
    val isCompleted: Boolean = false,
    val reminderTimeStr: String = "18:00"
)
