package com.example.data.model

data class EucharisticPrayer(
    val id: String,
    val number: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val tags: List<String> = emptyList(),
    val sections: List<EucharisticPrayerSection>
)

data class EucharisticPrayerSection(
    val id: String,
    val title: String,
    val rubric: String? = null,
    val dialogue: List<LiturgicalDialogueItem> = emptyList(),
    val isConsecration: Boolean = false
)

data class LiturgicalDialogueItem(
    val role: LiturgicalRole,
    val text: String,
    val rubric: String? = null
)

enum class LiturgicalRole {
    PRESIDENTE,  // Celebrante / Padre
    ASSEMBLEIA,  // Povo / Fiéis
    TODOS,       // Padre e Povo juntos
    RUBRICA      // Instrução litúrgica
}
