package com.example.data.model

data class CatholicLentPeriod(
    val id: String,
    val title: String,
    val subtitle: String,
    val patron: String,
    val periodDescription: String,
    val monthsCovered: List<Int>, // 1-indexed (1 = Janeiro, 12 = Dezembro)
    val startDayMonthStr: String,
    val endDayMonthStr: String,
    val originAndHistory: String,
    val spiritualPurpose: String,
    val recommendedPractices: List<String>,
    val specialPrayers: List<LentPrayer>,
    val dailyMeditations: List<LentMeditationDay>
)

data class LentPrayer(
    val title: String,
    val latinTitle: String? = null,
    val textPt: String,
    val textLa: String? = null
)

data class LentMeditationDay(
    val dayNumber: Int,
    val dayTitle: String,
    val scriptureRef: String,
    val meditationText: String,
    val dailyPenanceSuggestion: String
)
