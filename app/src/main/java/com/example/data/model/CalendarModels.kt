package com.example.data.model

import androidx.compose.ui.graphics.Color
import java.util.Calendar

enum class LiturgicalSeason(
    val title: String,
    val colorName: String,
    val color: Color,
    val description: String
) {
    ADVENT("Advento", "Roxo", Color(0xFF8B5CF6), "Tempo de alegre e piedosa expectativa para a vinda do Salvador."),
    CHRISTMAS("Natal do Senhor", "Branco", Color(0xFFF8FAFC), "Celebração do Nascimento de Jesus Cristo e Epifania."),
    LENT("Quaresma", "Roxo", Color(0xFF7C3AED), "Tempo de 40 dias de oração, conversão, penitência e caridade."),
    HOLY_WEEK("Semana Santa & Páscoa", "Vermelho/Branco", Color(0xFFDC2626), "Mistério Pascal: Paixão, Morte e Gloriosa Ressurreição do Senhor."),
    EASTER_SEASON("Tempo Pascal", "Branco", Color(0xFFF1F5F9), "50 dias de júbilo até a Solenidade de Pentecostes."),
    ORDINARY_TIME("Tempo Comum", "Verde", Color(0xFF16A34A), "Caminhada de esperança e seguimento diário aos passos de Cristo.")
}

data class CatholicCalendarDay(
    val dayOfMonth: Int,
    val month: Int, // 1-12
    val year: Int,
    val dayOfWeek: Int, // Calendar.SUNDAY ...
    val isSunday: Boolean,
    val isSolemnity: Boolean,
    val isToday: Boolean,
    val liturgicalTitle: String,
    val liturgicalColor: String, // Verde, Roxo, Branco, Vermelho, Rosa
    val saintName: String,
    val activeLents: List<String> = emptyList(), // Lista de nomes de quaresmas ativas neste dia
    val activeNovenas: List<String> = emptyList() // Novenas da época
)
