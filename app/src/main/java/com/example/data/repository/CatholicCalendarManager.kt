package com.example.data.repository

import com.example.data.model.CatholicCalendarDay
import com.example.data.model.LiturgicalSeason
import java.util.Calendar

object CatholicCalendarManager {

    /**
     * Retorna os dias do mês com todos os dados litúrgicos, quaresmas e santos
     */
    fun getCalendarDaysForMonth(year: Int, month1Indexed: Int): List<CatholicCalendarDay> {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.YEAR, year)
        calendar.set(Calendar.MONTH, month1Indexed - 1)
        calendar.set(Calendar.DAY_OF_MONTH, 1)

        val daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
        val todayCal = Calendar.getInstance()
        val todayYear = todayCal.get(Calendar.YEAR)
        val todayMonth = todayCal.get(Calendar.MONTH) + 1
        val todayDay = todayCal.get(Calendar.DAY_OF_MONTH)

        val list = mutableListOf<CatholicCalendarDay>()

        for (day in 1..daysInMonth) {
            val dayCal = Calendar.getInstance().apply {
                set(Calendar.YEAR, year)
                set(Calendar.MONTH, month1Indexed - 1)
                set(Calendar.DAY_OF_MONTH, day)
            }
            val dayOfWeek = dayCal.get(Calendar.DAY_OF_WEEK)
            val isSunday = dayOfWeek == Calendar.SUNDAY
            val isSolemnity = LiturgyCalendarProvider.isSolemnityOrSunday(dayCal)
            val isToday = (year == todayYear && month1Indexed == todayMonth && day == todayDay)

            val saint = LiturgyCalendarProvider.getSaintForDate(day, month1Indexed)
            val color = getLiturgicalColorForDate(month1Indexed, day, isSunday, isSolemnity)
            val title = getLiturgicalTitleForDate(month1Indexed, day, isSunday, isSolemnity, saint.name)

            // Quaresmas ativas neste dia
            val lents = getActiveLentsForDay(month1Indexed, day)
            val novenas = getActiveNovenasForDay(month1Indexed, day)

            list.add(
                CatholicCalendarDay(
                    dayOfMonth = day,
                    month = month1Indexed,
                    year = year,
                    dayOfWeek = dayOfWeek,
                    isSunday = isSunday,
                    isSolemnity = isSolemnity,
                    isToday = isToday,
                    liturgicalTitle = title,
                    liturgicalColor = color,
                    saintName = saint.name,
                    activeLents = lents,
                    activeNovenas = novenas
                )
            )
        }

        return list
    }

    fun getLiturgicalSeasonForMonth(month1Indexed: Int): LiturgicalSeason {
        return when (month1Indexed) {
            12 -> LiturgicalSeason.ADVENT // e Natal
            1 -> LiturgicalSeason.CHRISTMAS
            2, 3 -> LiturgicalSeason.LENT
            4, 5 -> LiturgicalSeason.EASTER_SEASON
            else -> LiturgicalSeason.ORDINARY_TIME
        }
    }

    private fun getLiturgicalColorForDate(
        month: Int,
        day: Int,
        isSunday: Boolean,
        isSolemnity: Boolean
    ): String {
        // Solenidades marianas / do Senhor / Todos os Santos -> Branco ou Dourado
        if (month == 1 && (day == 1 || day == 6)) return "Branco"
        if (month == 3 && (day == 19 || day == 25)) return "Branco"
        if (month == 6 && (day == 24 || day == 29)) return "Vermelho"
        if (month == 8 && (day == 15 || day == 16)) return "Branco"
        if (month == 9 && day == 29) return "Branco" // Santos Arcanjos
        if (month == 10 && day == 12) return "Branco" // N. Sra. Aparecida
        if (month == 11 && day == 1) return "Branco" // Todos os Santos
        if (month == 11 && day == 2) return "Roxo" // Finados
        if (month == 12 && (day == 8 || day == 25)) return "Branco"

        // Quaresma Pascal (Fevereiro/Março) ou Advento (Dezembro)
        if (month in listOf(2, 3, 12)) {
            return if (isSolemnity) "Branco" else "Roxo"
        }

        // Tempo Comum
        return if (isSunday) "Verde" else "Verde"
    }

    private fun getLiturgicalTitleForDate(
        month: Int,
        day: Int,
        isSunday: Boolean,
        isSolemnity: Boolean,
        saintName: String
    ): String {
        if (month == 1 && day == 1) return "Solenidade de Santa Maria, Mãe de Deus"
        if (month == 1 && day == 6) return "Solenidade da Epifania do Senhor"
        if (month == 3 && day == 19) return "Solenidade de São José, Esposo da Virgem Maria"
        if (month == 3 && day == 25) return "Solenidade da Anunciação do Senhor"
        if (month == 6 && day == 24) return "Solenidade da Natividade de São João Batista"
        if (month == 6 && day == 29) return "Solenidade de São Pedro e São Paulo, Apóstolos"
        if (month == 8 && (day == 15 || day == 16)) return "Solenidade da Assunção da Bem-Aventurada Virgem Maria"
        if (month == 9 && day == 29) return "Festa dos Santos Arcanjos Miguel, Gabriel e Rafael"
        if (month == 10 && day == 4) return "Festa de São Francisco de Assis"
        if (month == 10 && day == 12) return "Solenidade de Nossa Senhora Aparecida (Padroeira do Brasil)"
        if (month == 11 && day == 1) return "Solenidade de Todos os Santos"
        if (month == 11 && day == 2) return "Comemoração de Todos os Fiéis Defuntos"
        if (month == 12 && day == 8) return "Solenidade da Imaculada Conceição de Nossa Senhora"
        if (month == 12 && day == 25) return "Solenidade do Natal de Nosso Senhor Jesus Cristo"

        return if (isSunday) {
            "Domingo do Tempo Litúrgico"
        } else {
            "Memória de $saintName"
        }
    }

    fun getActiveLentsForDay(month: Int, day: Int): List<String> {
        val list = mutableListOf<String>()

        // 1. Quaresma Pascal (Fevereiro a Abril)
        if (month in listOf(2, 3, 4)) {
            list.add("Grande Quaresma Pascal")
        }
        // 2. Quaresma de São Bento (Fev/Março e Jun/Jul)
        if ((month == 2 || (month == 3 && day <= 21)) || (month == 6 || (month == 7 && day <= 11))) {
            list.add("Quaresma de São Bento")
        }
        // 3. Quaresma dos Apóstolos (Maio e Junho)
        if (month == 5 || (month == 6 && day <= 29)) {
            list.add("Quaresma dos Santos Apóstolos")
        }
        // 4. Quaresma da Assunção de Nossa Senhora (1 a 15 de Agosto)
        if (month == 8 && day <= 15) {
            list.add("Quaresma da Assunção de N. Senhora")
        }
        // 5. Quaresma de São Miguel Arcanjo (15 de Agosto a 29 de Setembro)
        if ((month == 8 && day >= 15) || (month == 9 && day <= 29)) {
            list.add("Quaresma de São Miguel Arcanjo")
        }
        // 6. Quaresma de Todos os Santos / São Francisco (4 de Outubro a 1 de Novembro)
        if ((month == 10 && day >= 4) || (month == 11 && day == 1)) {
            list.add("Quaresma de São Francisco")
        }
        // 7. Quaresma de Natal / Advento (15 de Novembro a 24 de Dezembro)
        if ((month == 11 && day >= 15) || (month == 12 && day <= 24)) {
            list.add("Quaresma do Santo Natal")
        }

        return list
    }

    fun getActiveNovenasForDay(month: Int, day: Int): List<String> {
        val list = mutableListOf<String>()
        if (month == 3 && day in 10..19) list.add("Novena de São José")
        if (month == 5 && day in 4..13) list.add("Novena de N. Sra. de Fátima")
        if (month == 6 && day in 4..13) list.add("Novena de Santo Antônio")
        if (month == 7 && day in 7..16) list.add("Novena de N. Sra. do Carmo")
        if (month == 8 && day in 6..15) list.add("Novena da Assunção")
        if (month == 9 && day in 20..29) list.add("Novena de São Miguel")
        if (month == 9 && day in 22..30 || (month == 10 && day == 1)) list.add("Novena de Santa Teresinha")
        if (month == 10 && day in 3..12) list.add("Novena de N. Sra. Aparecida")
        if (month == 10 && day in 19..28) list.add("Novena de São Judas Tadeu")
        if (month == 11 && day in 18..27) list.add("Novena da Medalha Milagrosa")
        if (month == 11 && day in 29..30 || (month == 12 && day in 1..8)) list.add("Novena da Imaculada Conceição")
        if (month == 12 && day in 16..24) list.add("Novena de Natal do Menino Jesus")
        return list
    }
}
