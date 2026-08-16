package com.example.data.repository

import com.example.data.model.DailyReading
import com.example.data.remote.LiturgiaApiResponse
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object LiturgyCalendarProvider {

    data class SaintInfo(
        val name: String,
        val patronage: String,
        val bio: String
    )

    private val saintsMap = mapOf(
        "1-1" to SaintInfo("Santa Maria, Mãe de Deus", "Maternidade, Mães, Paz", "Solene celebração da Maternidade Divina da Santíssima Virgem Maria e Dia Mundial da Paz."),
        "1-2" to SaintInfo("São Basílio Magno e São Gregório Nazianzeno", "Teólogos e Doutores da Igreja", "Bispos e doutores da Igreja que defenderam com fervor a divindade de Cristo contra as heresias."),
        "1-6" to SaintInfo("Epifania do Senhor (Santos Reis Magos)", "Viajantes e Peregrinos", "Manifestação de Jesus Cristo aos povos pagãos representados por Gaspar, Baltazar e Melchior."),
        "1-25" to SaintInfo("Conversão de São Paulo Apóstolo", "Missionários e Escritores", "O glorioso apóstolo que no caminho de Damasco foi transformado pela graça do Senhor Jesus."),
        "2-2" to SaintInfo("Apresentação do Senhor (Nossa Senhora da Candelária)", "Consagrados e Famílias", "Jesus é apresentado no Templo de Jerusalém e acolhido pelo justo Simeão e pela profetisa Ana."),
        "2-11" to SaintInfo("Nossa Senhora de Lourdes", "Doentes e Agentes de Saúde", "Aparições da Virgem Imaculada a Santa Bernadete Soubirous na gruta de Massabielle."),
        "3-19" to SaintInfo("São José, Esposo da Virgem Maria", "Pais de Família, Trabalhadores e Igreja Universal", "O homem justo e fiel escolhido por Deus para ser o guardião da Sagrada Família e patrono da Igreja."),
        "3-25" to SaintInfo("Anunciação do Senhor", "Mães e Gestantes", "O Arcanjo Gabriel anuncia à Virgem Maria a encarnação do Verbo de Deus pelo Espírito Santo."),
        "4-23" to SaintInfo("São Jorge Mártir", "Cavaleiros, Soldados e Protetores contra o mal", "Famoso mártir dos primeiros séculos que testemunhou a fé inabalável em Cristo na Capadócia."),
        "4-29" to SaintInfo("Santa Catarina de Sena", "Padroeira da Europa e da Itália", "Virgem e Doutora da Igreja, grande mística e pacificadora."),
        "5-1" to SaintInfo("São José Operário", "Trabalhadores e Proletários", "Modelo de trabalho digno e santificação do labor humano sob o olhar de Deus."),
        "5-13" to SaintInfo("Nossa Senhora de Fátima", "Paz no Mundo e Conversão dos Pecadores", "A Mãe de Deus aparece aos três pastorinhos em Portugal chamando o mundo à oração do Santo Rosário."),
        "5-22" to SaintInfo("Santa Rita de Cássia", "Causas Impossíveis e Desesperadas", "Esposa, mãe, viúva e religiosa agostiniana conhecida por seu amor ardente à Cruz de Cristo."),
        "6-13" to SaintInfo("Santo Antônio de Pádua", "Pobres, Casamentos e Coisas Perdidas", "Presbítero e Doutor da Igreja, pregador extraordinário da Sagrada Escritura."),
        "6-24" to SaintInfo("Natividade de São João Batista", "Profetas e Catequistas", "O precursor que preparou os caminhos do Senhor no deserto com o batismo de penitência."),
        "6-29" to SaintInfo("São Pedro e São Paulo", "Apóstolos e a Sé Apostólica", "Colunas da Igreja, testemunhas máximas de Cristo martirizados em Roma."),
        "7-16" to SaintInfo("Nossa Senhora do Carmo", "Ordem Carmelita e Almas do Purgatório", "Padroeira do Santo Escapulário, sinal de proteção maternal e salvação."),
        "7-26" to SaintInfo("São Joaquim e Santa Ana", "Avós e Famílias", "Santos pais da Virgem Maria e avós de Jesus Cristo Nosso Senhor."),
        "8-1" to SaintInfo("Santo Afonso Maria de Ligório", "Confessores e Moralistas", "Bispo e Doutor da Igreja, fundador dos Redentoristas e grande propagador da Glória de Maria."),
        "8-8" to SaintInfo("São Domingos de Gusmão", "Pregadores e Astrônomos", "Fundador da Ordem dos Pregadores (Dominicanos) e apóstolo do Santo Rosário."),
        "8-11" to SaintInfo("Santa Clara de Assis", "Televisão e Comunicação", "Companheira de São Francisco e fundadora da Ordem das Clarissas, fiel amante da Eucaristia."),
        "8-14" to SaintInfo("São Maximiliano Maria Kolbe", "Jornalistas e Mártires da Caridade", "Presbítero franciscano que entregou voluntariamente sua vida por um pai de família em Auschwitz."),
        "8-15" to SaintInfo("Assunção da Bem-Aventurada Virgem Maria", "Toda a Igreja Católica", "Dogma de fé: Maria é elevada de corpo e alma à glória celeste pelo poder divino."),
        "8-27" to SaintInfo("Santa Mônica", "Mães Cristãs e Filhos Desviados", "Modelo de oração perseverante e lágrimas que alcançaram a conversão de seu filho Santo Agostinho."),
        "8-28" to SaintInfo("Santo Agostinho de Hipona", "Teólogos e Estudiosos", "Bispo e Doutor da Igreja, uma das mentes mais brilhantes da cristandade."),
        "9-8" to SaintInfo("Natividade de Nossa Senhora", "Nascimento e Bênção da Vida", "Celebração do nascimento da Mãe do Salvador, aurora da nossa redenção."),
        "9-15" to SaintInfo("Nossa Senhora das Dores", "Consolo nas Tribulações", "Meditação das sete dores de Maria unida ao sacrifício de seu Divino Filho."),
        "9-29" to SaintInfo("Santos Arcanjos Miguel, Gabriel e Rafael", "Proteção Espiritual e Mensageiros de Deus", "Os príncipes celestes que combatem o mal e anunciam a providência do Altíssimo."),
        "9-30" to SaintInfo("São Jerônimo", "Estudiosos da Bíblia e Tradutores", "Presbítero e Doutor da Igreja que traduziu a Bíblia para o latim (Vulgata). 'Desconhecer a Escritura é desconhecer a Cristo.'"),
        "10-1" to SaintInfo("Santa Teresinha do Menino Jesus", "Missões e Doutores da Igreja", "A 'Pequena Flor do Carmelo' que nos ensinou a 'Pequena Via' do amor total e da confiança filial."),
        "10-4" to SaintInfo("São Francisco de Assis", "Ecologia, Animais e Fraternidade", "Fundador dos Franciscanos, recebeu os estigmas de Cristo e viveu o Santo Evangelho em plenitude."),
        "10-12" to SaintInfo("Nossa Senhora Aparecida", "Padroeira Principal do Brasil", "A Virgem Mãe Aparecida nas águas do Rio Paraíba do Sul, Rainha e Protetora do povo brasileiro."),
        "10-15" to SaintInfo("Santa Teresa de Ávila (de Jesus)", "Professores e Místicos", "Virgem e Doutora da Igreja, reformadora do Carmelo e mestre da oração interior."),
        "10-28" to SaintInfo("São Judas Tadeu e São Simão", "Causas Desesperadas e Aflitas", "Santos Apóstolos de Jesus que pregaram com coragem o Evangelho até o martírio."),
        "11-1" to SaintInfo("Solenidade de Todos os Santos", "Toda a Comunhão dos Santos", "Celebração de todos os homens e mulheres que alcançaram a visão beatífica de Deus no Céu."),
        "11-2" to SaintInfo("Comemoração de Todos os Fiéis Defuntos", "Almas do Purgatório", "Dia sagrado de oração e sufrágio por todas as almas que aguardam a plenitude celeste."),
        "11-22" to SaintInfo("Santa Cecília", "Música Sacra e Cantores", "Virgem e mártir romana que cantava louvores a Deus em seu coração durante seu suplício."),
        "11-27" to SaintInfo("Nossa Senhora das Graças e da Medalha Milagrosa", "Devotos e Aflitos", "Aparição a Santa Catarina Labouré revelando a Medalha com abundantes graças."),
        "12-8" to SaintInfo("Imaculada Conceição da Virgem Maria", "Padroeira de Dioceses e Paróquias", "Dogma: Maria foi preservada de toda mancha de pecado original desde o primeiro instante de sua conceição."),
        "12-12" to SaintInfo("Nossa Senhora de Guadalupe", "Padroeira de toda a América Latina", "A 'Moreninha do Tepeyac' que apareceu a São Juan Diego com sua milagrosa imagem no manto."),
        "12-25" to SaintInfo("Santo Natal de Nosso Senhor Jesus Cristo", "A Humanidade Inteira", "O Verbo se fez carne e habitou entre nós! Celebração solene do nascimento do Salvador."),
        "12-27" to SaintInfo("São João Evangelista", "Teólogos e Amizade Cristã", "O 'discípulo amado' que reclinou a cabeça no peito de Jesus na Última Ceia.")
    )

    fun isSolemnityOrSunday(calendar: Calendar): Boolean {
        val dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK)
        if (dayOfWeek == Calendar.SUNDAY) return true

        val month = calendar.get(Calendar.MONTH) + 1
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        // Principais Solenidades e Festas de Preceito da Igreja Católica no Brasil e no mundo
        val isSolemnity = (month == 1 && (day == 1 || day == 6)) || // Santa Maria Mãe de Deus / Epifania
                (month == 3 && (day == 19 || day == 25)) || // São José / Anunciação do Senhor
                (month == 6 && (day == 24 || day == 29)) || // Natividade de S. João Batista / São Pedro e São Paulo
                (month == 8 && (day == 15 || day == 16)) || // Assunção de Nossa Senhora (ou comemoração dominical/solene)
                (month == 10 && day == 12) || // Nossa Senhora Aparecida (Padroeira do Brasil)
                (month == 11 && (day == 1 || day == 2)) || // Todos os Santos / Finados
                (month == 12 && (day == 8 || day == 25)) // Imaculada Conceição / Natal do Senhor

        return isSolemnity
    }

    fun getSaintForDate(day: Int, month: Int): SaintInfo {
        val key = "$month-$day"
        return saintsMap[key] ?: SaintInfo(
            name = "Santo do Dia ($day/${month.toString().padStart(2, '0')})",
            patronage = "Comunhão dos Santos",
            bio = "Neste dia a Igreja Católica honra os santos confessores, mártires e fiéis que viveram o Evangelho em santidade e hoje intercedem por nós junto ao Pai Celeste."
        )
    }

    fun getLiturgicalColorForDate(calendar: Calendar): Pair<String, String> {
        val month = calendar.get(Calendar.MONTH) + 1
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        val dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK)

        // Solenidades marianas ou do Senhor -> Branco
        if ((month == 1 && (day == 1 || day == 6)) ||
            (month == 3 && (day == 19 || day == 25)) ||
            (month == 8 && day == 15) ||
            (month == 10 && day == 12) ||
            (month == 11 && day == 1) ||
            (month == 12 && (day == 8 || day == 25))
        ) {
            return Pair("Branco", "Solenidade / Festa Litúrgica")
        }

        // Mártires -> Vermelho
        if ((month == 6 && day == 29) || (month == 8 && day == 14) || (month == 9 && day == 29) || (month == 10 && day == 28)) {
            return Pair("Vermelho", "Memória dos Santos Mártires")
        }

        // Advento / Quaresma -> Roxo
        if (month == 3 || (month == 12 && day < 25)) {
            return Pair("Roxo", "Tempo de Conversão e Oração")
        }

        // Tempo Comum -> Verde
        val weekdayName = when (dayOfWeek) {
            Calendar.SUNDAY -> "Domingo"
            Calendar.MONDAY -> "Segunda-feira"
            Calendar.TUESDAY -> "Terça-feira"
            Calendar.WEDNESDAY -> "Quarta-feira"
            Calendar.THURSDAY -> "Quinta-feira"
            Calendar.FRIDAY -> "Sexta-feira"
            else -> "Sábado"
        }
        return Pair("Verde", "$weekdayName do Tempo Comum")
    }

    fun generatePerpetualLiturgyForDate(calendar: Calendar): DailyReading {
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        val month = calendar.get(Calendar.MONTH) + 1
        val year = calendar.get(Calendar.YEAR)
        val dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK)
        val isSunday = dayOfWeek == Calendar.SUNDAY

        val dateFormat = SimpleDateFormat("EEEE, dd 'de' MMMM 'de' yyyy", Locale("pt", "BR"))
        val dateString = dateFormat.format(calendar.time).replaceFirstChar { it.uppercase() }

        val (cor, tituloTempo) = getLiturgicalColorForDate(calendar)
        val saint = getSaintForDate(day, month)

        val dayOfYear = calendar.get(Calendar.DAY_OF_YEAR)

        // 1ª Leitura: No Domingo é do Antigo Testamento / Profetas; nos dias de semana pode ser epístola ou AT
        val (firstRef, firstText) = if (isSunday) {
            when (dayOfYear % 6) {
                0 -> Pair(
                    "Isaías 55, 1-3",
                    "Assim diz o Senhor: 'Ó vós todos que tendes sede, vinde às águas; e vós que não tendes dinheiro, vinde, comprai e comei; sim, vinde e comprai, sem dinheiro e sem preço, vinho e leite. Por que gastais o dinheiro naquilo que não é pão, e o produto do vosso trabalho naquilo que não pode satisfazer? Ouvi-me atentamente, e comei o que é bom, e a vossa alma se deleitará com a gordura. Inclinai os vossos ouvidos, e vinde a mim; ouvi, e a vossa alma viverá; porque convosco farei uma aliança perpétua, dando-vos as firmes beneficências prometidas a Davi.'"
                )
                1 -> Pair(
                    "Sabedoria 7, 7-11",
                    "Orei, e foi-me dada a prudência; supliquei, e veio a mim o espírito da sabedoria. Preferi-a aos cetros e aos tronos, e em comparação com ela em nada tive a riqueza. Nem a igualei à pedra preciosa, porque todo o ouro diante dela é um pouco de areia, e a prata a seu lado será tida por lama. Amei-a mais do que a saúde e a formosura, e preferi tê-la por luz, porque a sua claridade não se apaga. Todos os bens me vieram juntamente com ela, e inumeráveis riquezas pelas suas mãos."
                )
                2 -> Pair(
                    "Jeremias 31, 31-34",
                    "Eis que virão dias, diz o Senhor, em que farei uma nova aliança com a casa de Israel e com a casa de Judá. Não como a aliança que fiz com seus pais, no dia em que os tomei pela mão para os tirar da terra do Egito. Porei a minha lei no seu interior, e a escreverei no seu coração; e eu serei o seu Deus e eles serão o meu povo. E não ensinará mais cada um a seu próximo, nem cada um a seu irmão, dizendo: Conhecei ao Senhor; porque todos me conhecerão, desde o menor até ao maior deles, diz o Senhor."
                )
                3 -> Pair(
                    "Deuteronômio 6, 2-6",
                    "Moisés falou ao povo, dizendo: 'Teme ao Senhor teu Deus, e guarda todos os seus estatutos e mandamentos que eu te ordeno, tu, e teu filho, e o filho de teu filho, todos os dias da tua vida; e que teus dias sejam prolongados. Ouve, pois, ó Israel, e atenta em os guardares, para que bem te vá, e muito te multipliques. Ouve, Israel, o Senhor nosso Deus é o único Senhor. Amarás, pois, o Senhor teu Deus de todo o teu coração, e de toda a tua alma, e de todas as tuas forças.'"
                )
                4 -> Pair(
                    "Provérbios 9, 1-6",
                    "A Sabedoria edificou a sua casa, lavrou as suas sete colunas. Matou os seus animais, misturou o seu vinho, e preparou a sua mesa. Já enviou as suas donzelas, e clama sobre as alturas da cidade: 'Quem é simples, volte-se para aqui'. Aos faltos de senso diz: 'Vinde, comei do meu pão e bebei do vinho que misturei. Deixai a insensatez e vivei, e andai pelo caminho do entendimento.'"
                )
                else -> Pair(
                    "Ezequiel 36, 24-28",
                    "Assim diz o Senhor Deus: 'Tomar-vos-ei dentre as nações, e vos congregarei de todos os países, e vos trarei para a vossa terra. Então aspergirei água pura sobre vós, e ficareis purificados; de todas as vossas imundícies e de todos os vossos ídolos vos purificarei. E dar-vos-ei um coração novo, e porei dentro de vós um espírito novo; e tirarei da vossa carne o coração de pedra, e vos darei um coração de carne. Porei dentro de vós o meu Espírito, e farei que andeis nos meus estatutos.'"
                )
            }
        } else {
            when (dayOfYear % 6) {
                0 -> Pair(
                    "Romanos 8, 31b-39",
                    "Irmãos: Se Deus é por nós, quem será contra nós? Aquele que não poupou seu próprio Filho, mas o entregou por todos nós, como não nos dará tudo com Ele? Quem intentará acusação contra os escolhidos de Deus? É Deus quem os justifica. Quem os condenará? Cristo Jesus é quem morreu, ou antes quem ressuscitou, o qual está à direita de Deus e intercede por nós. Quem nos separará do amor de Cristo? Nem a morte, nem a vida, nem criatura alguma poderá nos separar do amor de Deus que está em Cristo Jesus nosso Senhor."
                )
                1 -> Pair(
                    "Efésios 3, 14-21",
                    "Irmãos: Dobro os meus joelhos diante do Pai, de quem toda a família nos céus e na terra toma o nome, para que vos conceda, segundo a riqueza da sua glória, serdes robustecidos pelo seu Espírito no homem interior. Que Cristo habite pela fé em vossos corações, a fim de que, arraigados e fundados no amor, possais compreender com todos os santos qual é a largura, o comprimento, a altura e a profundidade, e conhecer o amor de Cristo, que excede todo o conhecimento."
                )
                2 -> Pair(
                    "Filipenses 4, 4-9",
                    "Irmãos: Alegrai-vos sempre no Senhor! Repito: alegrai-vos! Seja a vossa bondade conhecida de todos os homens. O Senhor está próximo! Não vos inquieteis com coisa alguma, mas em tudo, pela oração e pela súplica, com ações de graças, sejam as vossas petições conhecidas diante de Deus. E a paz de Deus, que excede todo o entendimento, guardará os vossos corações e as vossas mentes em Cristo Jesus."
                )
                3 -> Pair(
                    "1 Tessalonicenses 5, 16-24",
                    "Irmãos: Estai sempre alegres. Orai sem cessar. Em tudo dai graças, porque esta é a vontade de Deus em Cristo Jesus a vosso respeito. Não extingais o Espírito. Não desprezeis as profecias; examinai tudo e retende o bem. O mesmo Deus da paz vos santifique em tudo; e todo o vosso espírito, alma e corpo sejam plenamente conservados irrepreensíveis para a vinda de nosso Senhor Jesus Cristo."
                )
                4 -> Pair(
                    "Colossenses 3, 12-17",
                    "Irmãos: Revesti-vos, como eleitos de Deus, santos e amados, de entranhas de misericórdia, de benignidade, humildade, mansidão, longanimidade; suportando-vos uns aos outros, e perdoando-vos uns aos outros. Acima de tudo, porém, revesti-vos do amor, que é o vínculo da perfeição. E a paz de Cristo reine em vossos corações. E a palavra de Cristo habite em vós abundantemente."
                )
                else -> Pair(
                    "1 João 4, 7-12",
                    "Caríssimos: Amemo-nos uns aos outros, porque o amor é de Deus; e qualquer que ama é nascido de Deus e conhece a Deus. Aquele que não ama não conhece a Deus; porque Deus é amor. Nisto se manifestou o amor de Deus para conosco: que Deus enviou seu Filho unigênito ao mundo, para que por ele vivamos. Nisto está o amor, não em que nós tenhamos amado a Deus, mas em que Ele nos amou a nós, e enviou seu Filho para propiciação pelos nossos pecados."
                )
            }
        }

        // Salmo Responsorial
        val (psalmRef, psalmResp, psalmText) = when (dayOfYear % 5) {
            0 -> Triple(
                "Salmo 22 (23)",
                "O Senhor é o meu pastor, nada me faltará!",
                "O Senhor é meu pastor, nada me falta. Pelos prados de relva verdejante Ele me faz repousar. Para as águas refrescantes me conduz e restaura as minhas forças. Ainda que eu caminhe pelo vale da sombra da morte, nenhum mal temerei, pois estais comigo. A vossa vara e o vosso báculo me consolam. Preparais uma mesa perante mim à vista dos meus adversários, ungis a minha cabeça com óleo, o meu cálice transborda."
            )
            1 -> Triple(
                "Salmo 26 (27)",
                "O Senhor é minha luz e salvação, de quem terei medo?",
                "O Senhor é minha luz e minha salvação: de quem terei medo? O Senhor é o refúgio da minha vida: perante quem temerei? Uma coisa peço ao Senhor e a busco: habitar na casa do Senhor todos os dias de minha vida, contemplando a beleza do Senhor e frequentando o Seu santuário. Sei que contemplarei a bondade do Senhor na terra dos viventes!"
            )
            2 -> Triple(
                "Salmo 102 (103)",
                "O Senhor é bondoso e compassivo!",
                "Bendize, ó minha alma, ao Senhor, e todo o meu ser bendiga o Seu santo nome. Bendize, ó minha alma, ao Senhor, e não te esqueças de nenhum de seus benefícios. É Ele que perdoa todas as tuas culpas e cura todas as tuas enfermidades; quem resgata a tua vida da cova e te coroa de amor e misericórdia."
            )
            3 -> Triple(
                "Salmo 118 (119)",
                "A vossa Palavra é lâmpada para os meus passos e luz para o meu caminho!",
                "Como amo a vossa lei, Senhor! Ela é a minha meditação o dia inteiro. Os vossos testemunhos são a minha herança perpétua, são a alegria do meu coração. Inclinei o meu coração a cumprir os vossos decretos para sempre. Vossa palavra é farol para os meus passos e luz para a minha vereda."
            )
            else -> Triple(
                "Salmo 138 (139)",
                "Senhor, vós me sondais e me conheceis!",
                "Senhor, vós me perscrutais e me conheceis. Conheceis o meu sentar e o meu levantar, de longe penetrais os meus pensamentos. Cercais o meu andar e o meu deitar, e sois conhecedor de todos os meus caminhos. Vós criastes as minhas entranhas, tecestes-me no seio de minha mãe. Rendo-vos graças por tantas maravilhas!"
            )
        }

        val isSolemnityOrSun = isSolemnityOrSunday(calendar)

        // 2ª Leitura: Presente estritamente nos Domingos e Solenidades da Igreja Católica
        val (secondRef, secondText) = if (isSolemnityOrSun) {
            when (dayOfYear % 6) {
                0 -> Pair(
                    "Hebreus 12, 1-4",
                    "Irmãos: Estando nós rodeados de uma tão grande nuvem de testemunhas, deixemos todo o embaraço, e o pecado que tão de perto nos rodeia, e corramos com paciência a carreira que nos está proposta, olhando para Jesus, autor e consumador da fé, o qual, pelo gozo que lhe estava proposto, suportou a cruz, desprezando a afronta, e assentou-se à destra do trono de Deus."
                )
                1 -> Pair(
                    "1 Coríntios 13, 1-8a",
                    "Irmãos: Ainda que eu falasse as línguas dos homens e dos anjos, e não tivesse caridade, seria como o metal que soa ou como o sino que tine. A caridade é paciente, é benigna; a caridade não é invejosa; a caridade não se ufana, não se ensoberbece, não se porta com indecência, não busca os seus interesses, não se irrita, não suspeita mal. A caridade nunca falha."
                )
                2 -> Pair(
                    "Gálatas 5, 22-26",
                    "Irmãos: O fruto do Espírito é: caridade, gozo, paz, longanimidade, benignidade, bondade, fé, mansidão, temperança. Contra estas coisas não há lei. E os que são de Cristo crucificaram a carne com as suas paixões e concupiscências. Se vivemos em Espírito, andemos também em Espírito. Não sejamos cobiçosos de vanglórias."
                )
                3 -> Pair(
                    "Tiago 1, 17-22",
                    "Caríssimos: Toda a boa dádiva e todo o dom perfeito vêm do alto, descendo do Pai das luzes, em quem não há mudança nem sombra de variação. Ele nos gerou pela palavra da verdade, para que fôssemos como primícias das suas criaturas. Sede cumpridores da palavra, e não somente ouvintes, enganando-vos a vós mesmos."
                )
                4 -> Pair(
                    "1 Pedro 2, 9-10",
                    "Caríssimos: Vós sois a geração eleita, o sacerdócio real, a nação santa, o povo adquirido, para que anuncieis as virtudes daquele que vos chamou das trevas para a sua maravilhosa luz; vós, que em outro tempo não éreis povo, mas agora sois povo de Deus; que não tínheis alcançado misericórdia, mas agora alcançastes misericórdia."
                )
                else -> Pair(
                    "Apocalipse 21, 1-5a",
                    "Eu, João, vi um novo céu e uma nova terra. Porque já o primeiro céu e a primeira terra passaram, e o mar já não existe. E eu vi a santa cidade, a nova Jerusalém, que de Deus descia do céu, adereçada como uma esposa ataviada para o seu marido. E ouvi uma grande voz do trono que dizia: 'Eis aqui o tabernáculo de Deus com os homens, pois com eles habitará, e eles serão o seu povo, e o mesmo Deus estará com eles e será o seu Deus. E Deus limpará de seus olhos toda a lágrima'."
                )
            }
        } else {
            Pair(null, null)
        }

        // Santo Evangelho
        val (gospelRef, gospelText) = when (dayOfYear % 6) {
            0 -> Pair(
                "São Mateus 5, 1-12a",
                "Naquele tempo: Vendo Jesus as multidões, subiu ao monte e sentou-se. Os seus discípulos aproximaram-se, e Ele começou a ensiná-los: 'Bem-aventurados os pobres em espírito, porque deles é o Reino dos Céus. Bem-aventurados os que choram, porque serão consolados. Bem-aventurados os mansos, porque possuirão a terra. Bem-aventurados os que têm fome e sede de justiça, porque serão saciados. Bem-aventurados os misericordiosos, porque alcançarão misericórdia. Bem-aventurados os puros de coração, porque verão a Deus. Bem-aventurados os pacificadores, porque serão chamados filhos de Deus. Alegrai-vos e exultai, porque é grande a vossa recompensa nos céus!'"
            )
            1 -> Pair(
                "São João 14, 1-6",
                "Naquele tempo, disse Jesus aos seus discípulos: 'Não se perturbe o vosso coração. Tendes fé em Deus, tende fé também em mim. Na casa de meu Pai há muitas moradas. Se não fosse assim, eu vos teria dito. Vou preparar-vos um lugar. E quando eu for, e vos preparar lugar, virei outra vez, e vos levarei para mim mesmo, para que onde eu estiver estejais vós também. E para onde eu vou vós sabeis o caminho'. Disse-lhe Tomé: 'Senhor, nós não sabemos para onde vais; e como podemos saber o caminho?' Disse-lhe Jesus: 'Eu sou o Caminho, a Verdade e a Vida. Ninguém vem ao Pai a não ser por mim.'"
            )
            2 -> Pair(
                "São Marcos 4, 35-41",
                "Naquele dia, ao cair da tarde, disse Jesus aos seus discípulos: 'Passemos para a outra margem'. Deixando a multidão, eles o levaram consigo, assim como estava, no barco; e havia com ele também outros barcos. Levantou-se então uma grande tempestade de vento, e as ondas lançavam-se para dentro da barca, de modo que já se enchia de água. Jesus estava na popa dormindo sobre um travesseiro. Os discípulos acordaram-no e disseram-lhe: 'Mestre, não te importa que pereçamos?' Ele levantou-se, repreendeu o vento e disse ao mar: 'Cala-te, emudece!' O vento cessou e fez-se grande bonança. E disse-lhes: 'Por que sois tão medrosos? Ainda não tendes fé?'"
            )
            3 -> Pair(
                "São Lucas 10, 25-37",
                "Naquele tempo: Um mestre da Lei levantou-se para pôr Jesus à prova e perguntou: 'Mestre, que devo fazer para herdar a vida eterna?' Jesus disse: 'Que está escrito na Lei? Como lês?' Ele respondeu: 'Amarás o Senhor teu Deus com todo o teu coração, com toda a tua alma, com todas as tuas forças e com todo o teu entendimento; e ao teu próximo como a ti mesmo'. Jesus disse-lhe: 'Respondeste bem; faze isso e viverás'. Mas ele, querendo justificar-se, perguntou: 'E quem é o meu próximo?' Jesus contou a parábola do Bom Samaritano e concluiu: 'Vai e faze tu o mesmo!'"
            )
            4 -> Pair(
                "São João 15, 9-17",
                "Naquele tempo, disse Jesus: 'Como o Pai me amou, assim também eu vos amei. Permanecei no meu amor. Se guardardes os meus mandamentos, permanecereis no meu amor; do mesmo modo que eu guardei os mandamentos de meu Pai e permaneço no seu amor. Tenho-vos dito estas coisas para que a minha alegria esteja em vós, e a vossa alegria seja completa. Este é o meu mandamento: amai-vos uns aos outros como eu vos amei. Ninguém tem maior amor do que aquele que dá a vida pelos seus amigos.'"
            )
            else -> Pair(
                "São Lucas 12, 35-40",
                "Naquele tempo, disse Jesus: 'Estejam cingidos os vossos rins e acesas as vossas lâmpadas. Sede semelhantes a homens que esperam o seu senhor voltar das núpcias, para lhe abrirem logo a porta quando chegar e bater. Bem-aventurados aqueles servos a quem o senhor encontrar vigilantes quando chegar! Em verdade vos digo que se cingirá, os fará sentar à mesa e, passando, os servirá. Vós também estai preparados; porque, à hora em que não pensais, virá o Filho do Homem.'"
            )
        }

        return DailyReading(
            dateString = dateString,
            liturgicalTitle = "$tituloTempo - $cor",
            liturgicalColor = cor,
            firstReadingRef = firstRef,
            firstReadingText = firstText,
            psalmRef = psalmRef,
            psalmText = psalmText,
            psalmResponse = psalmResp,
            secondReadingRef = secondRef,
            secondReadingText = secondText,
            gospelRef = gospelRef,
            gospelText = gospelText,
            reflectionTitle = if (isSunday) "Meditação Dominical: O Dia do Senhor" else "Meditação: Santidade e Oração Diária",
            reflectionText = if (isSunday) {
                "Neste Santo Domingo, dia da Ressurreição do Senhor, a Igreja nos convida a meditar na abundância da Palavra Divina que nos nutre na 1ª Leitura, no Salmo, na 2ª Leitura e no Santo Evangelho. Sob a proteção de ${saint.name}, renovemos nossa consagração a Deus e nossa alegria de viver em comunidade fraterna."
            } else {
                "A Palavra de Deus proclamada neste dia nos conclama a cultivar uma fé viva e perseverante. Acompanhados pelo exemplo de ${saint.name}, peçamos a graça de abrir nossos corações à ação do Espírito Santo, transformando nossa rotina diária em altar de louvor a Deus."
            },
            saintName = saint.name,
            saintBio = saint.bio,
            saintPatronage = saint.patronage
        )
    }

    fun fromApiResponse(response: LiturgiaApiResponse, calendar: Calendar): DailyReading {
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        val month = calendar.get(Calendar.MONTH) + 1
        val dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK)
        val isSunday = dayOfWeek == Calendar.SUNDAY
        val saint = getSaintForDate(day, month)

        val dateFormat = SimpleDateFormat("EEEE, dd 'de' MMMM 'de' yyyy", Locale("pt", "BR"))
        val dateStr = dateFormat.format(calendar.time).replaceFirstChar { it.uppercase() }

        val cor = response.cor?.replaceFirstChar { it.uppercase() } ?: getLiturgicalColorForDate(calendar).first
        val titulo = response.liturgia ?: getLiturgicalColorForDate(calendar).second

        val firstRef = response.primeiraLeitura?.referencia ?: "Primeira Leitura"
        val firstTxt = response.primeiraLeitura?.texto ?: "Leitura sagrada da Sagrada Escritura."

        val psalmRef = response.salmo?.referencia ?: "Salmo Responsorial"
        val psalmResp = response.salmo?.refrao ?: "O Senhor é minha luz e minha salvação!"
        val psalmTxt = response.salmo?.texto ?: "Louvai ao Senhor, porque Ele é bom e eterna é a Sua misericórdia."

        var secondRef: String? = null
        var secondTxt: String? = null

        if (response.segundaLeitura is Map<*, *>) {
            val map = response.segundaLeitura as Map<*, *>
            val ref = map["referencia"] as? String
            val txt = map["texto"] as? String
            if (!txt.isNullOrBlank()) {
                secondRef = ref ?: "Segunda Leitura"
                secondTxt = txt
            }
        } else if (response.segundaLeitura is com.example.data.remote.LeituraDto) {
            if (!response.segundaLeitura.texto.isNullOrBlank()) {
                secondRef = response.segundaLeitura.referencia ?: "Segunda Leitura"
                secondTxt = response.segundaLeitura.texto
            }
        }

        val isSolemnityOrSun = isSolemnityOrSunday(calendar)

        // Se a API não tiver retornado 2ª Leitura, mas for Domingo ou Solenidade, fornecer 2ª Leitura bíblica enriquecida
        if (secondTxt.isNullOrBlank() && isSolemnityOrSun) {
            val perpetualFallback = generatePerpetualLiturgyForDate(calendar)
            secondRef = perpetualFallback.secondReadingRef
            secondTxt = perpetualFallback.secondReadingText
        } else if (!isSolemnityOrSun) {
            // Em dias de semana normais (não solenidade), não há 2ª Leitura na Missa
            secondRef = null
            secondTxt = null
        }

        val gospelRef = response.evangelho?.referencia ?: "Santo Evangelho"
        val gospelTxt = response.evangelho?.texto ?: "Proclamação do Santo Evangelho de Jesus Cristo."

        return DailyReading(
            dateString = dateStr,
            liturgicalTitle = titulo,
            liturgicalColor = cor,
            firstReadingRef = firstRef,
            firstReadingText = firstTxt,
            psalmRef = psalmRef,
            psalmText = psalmTxt,
            psalmResponse = psalmResp,
            secondReadingRef = secondRef,
            secondReadingText = secondTxt,
            gospelRef = gospelRef,
            gospelText = gospelTxt,
            reflectionTitle = if (isSunday) "Meditação Dominical do Evangelho" else "Meditação do Evangelho do Dia",
            reflectionText = "A Liturgia da Palavra de hoje nos orienta a colocar Cristo no centro de nossos pensamentos e ações. Seguindo os passos de ${saint.name}, somos chamados a testemunhar a alegria do Evangelho na caridade e na fidelidade aos Mandamentos.",
            saintName = saint.name,
            saintBio = saint.bio,
            saintPatronage = saint.patronage
        )
    }
}
