package com.example.data.repository

import com.example.data.model.CatholicLentPeriod
import com.example.data.model.LentMeditationDay
import com.example.data.model.LentPrayer
import java.util.Calendar

object CatholicLentRepository {

    val allLents: List<CatholicLentPeriod> = listOf(
        // 1. Quaresma Litúrgica Pascal (Fevereiro / Março / Abril)
        CatholicLentPeriod(
            id = "lent_paschal",
            title = "Grande Quaresma Pascal",
            subtitle = "Tempo Forte de Conversão e Preparação para a Páscoa",
            patron = "Nosso Senhor Jesus Cristo",
            periodDescription = "Quarta-feira de Cinzas até a Quinta-feira Santa (Tríduo Pascal)",
            monthsCovered = listOf(2, 3, 4), // Fev, Mar, Abr
            startDayMonthStr = "Quarta-feira de Cinzas",
            endDayMonthStr = "Quinta-feira Santa",
            originAndHistory = "Instituída pela Igreja desde os primeiros séculos em memória dos 40 dias de jejum e provação de Jesus Cristo no deserto. É o tempo litúrgico penitencial por excelência de toda a cristandade católica.",
            spiritualPurpose = "Conversão do coração, purificação dos sentidos, arrependimento sincero dos pecados e acolhimento da vitória de Cristo na Santa Páscoa.",
            recommendedPractices = listOf(
                "Jejum e Abstinência de carne (obrigatório na Quarta de Cinzas e Sexta-feira Santa)",
                "Oração diária mais intensa (Via Sacra e Santo Terço)",
                "Esmola generosa e caridade fraterna",
                "Santa Confissão Sacramental",
                "Mortificação voluntária de doces, entretenimento e vícios"
            ),
            specialPrayers = listOf(
                LentPrayer(
                    title = "Ato de Contrição Perfeita",
                    latinTitle = "Actus Contritionis",
                    textPt = "Meu Deus, eu me arrependo de todo o meu coração de Vos ter ofendido, porque sois tão bom e amável. Prometo firmemente, com a ajuda da Vossa graça, não mais pecar e fugir de todas as ocasiões de pecado. Amém.",
                    textLa = "Deus meus, ex toto corde me paenitet omnium meorum peccatorum, ea detestor, quia te tantopere bonum offendi. Firmiter propono, adiuvante gratia tua, de cetero non peccare et fovere nullam peccandi occasionem. Amen."
                ),
                LentPrayer(
                    title = "Oração a Jesus Crucificado",
                    latinTitle = "En Ego, O Bone et Dulcissime Iesu",
                    textPt = "Eis-me aqui, ó bom e dulcíssimo Jesus! Prostrado de joelhos na Vossa presença, peço-Vos e suplico-Vos com o mais ardente fervor do meu coração, que imprimais na minha alma sentimentos de fé, de esperança e de caridade, e um verdadeiro arrependimento dos meus pecados, com o propósito firmíssimo de me emendar.",
                    textLa = "En ego, o bone et dulcissime Iesu, ante conspectum tuum genibus me provolvo, ac te rogo atque obtestor, ut vivum in me cordis tui affectum imprimas, et veram peccatorum meorum paenitentiam concedas."
                )
            ),
            dailyMeditations = listOf(
                LentMeditationDay(1, "O Pó e a Cinza", "Gênesis 3, 19", "Lembra-te que és pó e ao pó hás de voltar. A vida presente é passageira; a eternidade é certa.", "Ofereça um ato de renúncia e mortificação da língua hoje."),
                LentMeditationDay(2, "A Oração Secreta", "Mateus 6, 6", "Entra no teu quarto, fecha a porta e reza a teu Pai em segredo. Deus vê o íntimo do teu coração.", "Reze 10 Ave Marias pelas almas do purgatório."),
                LentMeditationDay(3, "O Jejum Agradável a Deus", "Isaías 58, 6-7", "O verdadeiro jejum é quebrar as correntes da injustiça e repartir o pão com o faminto.", "Faça uma doação ou ajude alguém necessitado sem alarde."),
                LentMeditationDay(4, "As Tentações no Deserto", "Mateus 4, 1-11", "Não só de pão vive o homem, mas de toda a palavra que sai da boca de Deus. Vence as seduções com a Palavra.", "Evite usar redes sociais por pelo menos 3 horas como jejum."),
                LentMeditationDay(5, "A Cruz de Cada Dia", "Lucas 9, 23", "Se alguém quer vir após mim, negue-se a si mesmo, tome cada dia a sua cruz e siga-me.", "Aceite com paciência uma contrariedade de hoje sem reclamar.")
            )
        ),

        // 2. Quaresma de São Bento (Janeiro e Fevereiro / Julho)
        CatholicLentPeriod(
            id = "lent_st_benedict",
            title = "Quaresma de São Bento",
            subtitle = "Combate Espiritual e Vitória sobre asciladas do Mal",
            patron = "São Bento Abade",
            periodDescription = "Janeiro a Março (preparação para 21 de Março) ou 1º de Junho a 11 de Julho",
            monthsCovered = listOf(1, 2, 3, 6, 7), // Jan, Fev, Mar, Jun, Jul
            startDayMonthStr = "1º de Fevereiro / 1º de Junho",
            endDayMonthStr = "21 de Março (Morte) / 11 de Julho (Festa)",
            originAndHistory = "Tradição beneditina dos monges do Monte Cassino que dedicavam 40 dias de oração rigorosa, silêncio e jejum pedindo a proteção de São Bento contra as forças das trevas e a firmeza na santidade monástica.",
            spiritualPurpose = "Proteção espiritual para a família, libertação de vícios e tentações, cultivo do silêncio interior e fidelidade à Regra de Cristo: Ora et Labora (Reza e Trabalha).",
            recommendedPractices = listOf(
                "Reza diária da Oração da Medalha da Cruz Sagrada de São Bento",
                "Meditação da Regra de São Bento (Silêncio, Humildade e Obediência)",
                "Jejum de conversas frívolas e fofocas",
                "Uso piedoso da Medalha de São Bento abençoada"
            ),
            specialPrayers = listOf(
                LentPrayer(
                    title = "Oração da Medalha da Cruz Sagrada",
                    latinTitle = "Crux Sacra Sit Mihi Lux",
                    textPt = "A Cruz Sagrada seja a minha luz! Não seja o dragão meu guia! Retira-te, Satanás! Nunca me aconselhes coisas vãs! É mau o que me ofereces: bebe tu mesmo o teu veneno! Em nome do Pai, do Filho e do Espírito Santo. Amém.",
                    textLa = "Crux Sacra Sit Mihi Lux! Non Draco Sit Mihi Dux! Vade Retro Satana! Numquam Suade Mihi Vana! Sunt Mala Quae Libas: Ipse Venena Bibas! Amen."
                )
            ),
            dailyMeditations = listOf(
                LentMeditationDay(1, "Ora et Labora", "Colossenses 3, 23", "Tudo quanto fizerdes, fazei-o de bom coração, como para o Senhor e não para os homens.", "Comece o dia com o sinal da cruz consciente e 5 minutos de silêncio."),
                LentMeditationDay(2, "A Armadura de Deus", "Efésios 6, 11", "Revesti-vos da armadura de Deus para resistir às ciladas do diabo.", "Reze o Salmo 91 pedindo a proteção dos anjos sobre sua casa."),
                LentMeditationDay(3, "A Paz Interior", "Filipenses 4, 7", "A paz de Deus, que excede todo o entendimento, guardará os vossos corações em Cristo Jesus.", "Pratique o perdão a quem lhe causou aborrecimento recente.")
            )
        ),

        // 3. Quaresma dos Santos Apóstolos Pedro e Paulo (Maio / Junho)
        CatholicLentPeriod(
            id = "lent_apostles",
            title = "Quaresma dos Santos Apóstolos (Pedro e Paulo)",
            subtitle = "Fortalecimento da Fé e Fidelidade à Santa Igreja",
            patron = "São Pedro e São Paulo Apóstolos",
            periodDescription = "Do 8º dia após Pentecostes até a Solenidade de Pedro e Paulo (29 de Junho)",
            monthsCovered = listOf(5, 6), // Maio, Junho
            startDayMonthStr = "Segunda-feira pós-Pentecostes",
            endDayMonthStr = "29 de Junho",
            originAndHistory = "Uma das quaresmas mais antigas de toda a Igreja Cristã, documentada desde o século IV por Santo Atanásio. Os fiéis jejuavam 40 dias para agradecer o dom do Espírito Santo e pedir a fortaleza apostólica na missão.",
            spiritualPurpose = "Orar pelo Santo Padre o Papa, pelos Bispos e Sacerdotes, pela unidade e pureza da doutrina católica e pela coragem de anunciar o Evangelho sem medo.",
            recommendedPractices = listOf(
                "Oferecer um terço diário pelas intenções do Papa e pelas vocações sacerdotais",
                "Leitura contínua dos Atos dos Apóstolos e das Cartas Paulinas",
                "Jejum nas quartas e sextas-feiras pelas missões da Igreja",
                "Apoio material e espiritual à sua paróquia"
            ),
            specialPrayers = listOf(
                LentPrayer(
                    title = "Oração pelos Santos Apóstolos Pedro e Paulo",
                    latinTitle = "Oratio pro Sanctis Apostolis Petro et Paulo",
                    textPt = "Ó Deus todo-poderoso, que edificastes a Vossa Igreja sobre a rocha da fé apostólica de São Pedro e sobre o zelo missionário de São Paulo, concedei-nos a graça de perseverar inabaláveis na fé da Igreja una, santa, católica e apostólica. Por Cristo nosso Senhor. Amém.",
                    textLa = "Deus, qui hodiernam diem Apostolorum tuorum Petri et Pauli solemnitate consecrasti: da Ecclesiae tuae, eorum in omnibus sequi praeceptum, per quos religionis sumpsit exordium. Per Christum Dominum nostrum. Amen."
                )
            ),
            dailyMeditations = listOf(
                LentMeditationDay(1, "Tu és Pedro", "Mateus 16, 18", "Tu és Pedro, e sobre esta pedra edificarei a minha Igreja, e as portas do inferno não prevalecerão contra ela.", "Reze um Pai Nosso e três Ave Marias pelo Papa."),
                LentMeditationDay(2, "Combati o Bom Combate", "2 Timóteo 4, 7", "Combati o bom combate, terminei a corrida, guardei a fé. Que bela coroa nos aguarda nos céus!", "Seja testemunha da fé em seu trabalho ou família hoje.")
            )
        ),

        // 4. Quaresma da Assunção de Nossa Senhora (Agosto)
        CatholicLentPeriod(
            id = "lent_assumption",
            title = "Quaresma da Assunção de Nossa Senhora",
            subtitle = "Filial Amor e Devoção à Mãe de Deus",
            patron = "Santíssima Virgem Maria Assunta ao Céu",
            periodDescription = "1º de Agosto a 14 de Agosto (ou até a Festa do Imaculado Coração)",
            monthsCovered = listOf(8), // Agosto
            startDayMonthStr = "1º de Agosto",
            endDayMonthStr = "15 de Agosto (Solenidade da Assunção)",
            originAndHistory = "Praticada tradicionalmente no Oriente e Ocidente (Dormição da Theotokos) como 15 a 40 dias de penitência mariana em preparação para a gloriosa entrada da Virgem Maria no Céu.",
            spiritualPurpose = "Desapegar o coração das vaidades do mundo, cultivar a pureza de alma e corpo, e confiar na intercessão maternal de Maria diante do Trono da Santíssima Trindade.",
            recommendedPractices = listOf(
                "Reza diária do Santo Rosário ou Terço Mariano",
                "Canto diário da Salve Rainha ou Magnificat",
                "Consagração diária a Nossa Senhora",
                "Pequenos sacrifícios diários dedicados ao Imaculado Coração"
            ),
            specialPrayers = listOf(
                LentPrayer(
                    title = "Oração a Nossa Senhora Assunta",
                    latinTitle = "Oratio ad Virginem Assumptam",
                    textPt = "Ó Virgem Imaculada, Mãe de Deus e Mãe nossa, nós cremos com todo o fervor da nossa fé na vossa Assunção triunfante em corpo e alma ao Céu, onde sois aclamada Rainha por todos os coros celestes. Olhai com misericórdia para nós, pobres pecadores, e guiai nossos passos rumo à pátria eterna. Amém.",
                    textLa = "Virgo Maria, Mater Dei, in caelum assumpta, ora pro nobis Deum, ut ad caeli gaudia pertingere mereamur. Amen."
                )
            ),
            dailyMeditations = listOf(
                LentMeditationDay(1, "A Arca no Céu", "Apocalipse 11, 19", "Abriu-se o templo de Deus que está no céu e apareceu a arca da sua aliança. Maria é a arca viva que nos precede.", "Reze o Angelus com fervor."),
                LentMeditationDay(2, "Cheia de Graça", "Lucas 1, 28", "Alegra-te, cheia de graça, o Senhor é contigo! A humildade de Maria atrai as graças do Alto.", "Faça uma visita a uma capela ou imagem de Nossa Senhora.")
            )
        ),

        // 5. Quaresma de São Miguel Arcanjo (Agosto e Setembro)
        CatholicLentPeriod(
            id = "lent_st_michael",
            title = "Quaresma de São Miguel Arcanjo",
            subtitle = "Tradição Franciscana de Combate e Vitória Angélica",
            patron = "São Miguel Arcanjo e os Santos Anjos",
            periodDescription = "15 de Agosto (Assunção) até 29 de Setembro (Festa dos Santos Arcanjos)",
            monthsCovered = listOf(8, 9), // Agosto e Setembro
            startDayMonthStr = "15 de Agosto",
            endDayMonthStr = "29 de Setembro",
            originAndHistory = "Iniciada por São Francisco de Assis no Monte Alverne em 1224. Foi durante essa quaresma que São Francisco recebeu os Santos Estigmas de Cristo. Milhões de católicos realizam esses 40 dias de penitência militar espiritual.",
            spiritualPurpose = "Rompimento de amarras espirituais, libertação de vícios e pecados enraizados, socorro da Igreja e das famílias nas batalhas contra o maligno.",
            recommendedPractices = listOf(
                "Rezar diariamente a Ladainha de São Miguel e a Consagração aos Arcanjos",
                "Rezar a Oração do Papa Leão XIII: 'São Miguel Arcanjo, defendei-nos no combate...'",
                "Praticar uma penitência diária (jejum, abstinência de doce/álcool, dormir sem travesseiro macio)",
                "Acender uma vela ou manter imagem de São Miguel no oratório"
            ),
            specialPrayers = listOf(
                LentPrayer(
                    title = "Oração do Papa Leão XIII a São Miguel Arcanjo",
                    latinTitle = "Sancte Michael Archangele",
                    textPt = "São Miguel Arcanjo, defendei-nos no combate; sede o nosso refúgio contra as maldades e ciladas do demônio. Ordene-lhe Deus, instantemente o pedimos, e vós, príncipe da milícia celeste, pela virtude divina, precipitai no inferno a Satanás e a todos os espíritos malignos que andam pelo mundo para perder as almas. Amém.",
                    textLa = "Sancte Míchael Archángele, defénde nos in proélio; contra nequítiam et insídias diáboli esto praesídium. Imperet illi Deus, súpplices deprecámur: tuque, Princeps milítiae caeléstis, Sátanam aliósque spíritus malígnos, qui ad perditiónem animárum pervagántur in mundo, divína virtúte in inférnum detrúde. Amen."
                ),
                LentPrayer(
                    title = "Consagração a São Miguel Arcanjo",
                    latinTitle = "Consecratio Sancto Michaeli",
                    textPt = "Ó nobilíssimo Príncipe dos Anjos, valoroso guerreiro do Altíssimo, zeloso defensor da glória do Senhor, terror dos anjos rebeldes, amor e delícia de todos os anjos justos: meu diletíssimo Arcanjo São Miguel, desejando eu fazer parte do número dos vossos devotos e servos, a vós hoje me consagro, me dou e me ofereço. Amém."
                )
            ),
            dailyMeditations = listOf(
                LentMeditationDay(1, "Quem como Deus?", "Apocalipse 12, 7-8", "Houve uma batalha no céu: Miguel e os seus anjos pelejavam contra o dragão. O brado 'Quis ut Deus?' ecoa para sempre.", "Reze a oração de São Miguel com a família."),
                LentMeditationDay(2, "A Armadura Espiritual", "Efésios 6, 14-17", "Estai, pois, firmes, cingindo-vos com a verdade e vestindo a couraça da justiça. Empunhai o escudo da fé.", "Abstenha-se de bebidas açucaradas ou refrigerantes como penitência."),
                LentMeditationDay(3, "O Guardião do Povo de Deus", "Daniel 12, 1", "Naquele tempo se levantará Miguel, o grande príncipe que se conserva junto aos filhos do teu povo.", "Faça uma oração especial pelo seu Anjo da Guarda.")
            )
        ),

        // 6. Quaresma de São Francisco de Assis / Todos os Santos (Outubro)
        CatholicLentPeriod(
            id = "lent_st_francis",
            title = "Quaresma de Todos os Santos (São Francisco)",
            subtitle = "Pobreza Evangélica, Paz e Santidade",
            patron = "São Francisco de Assis e Todos os Santos",
            periodDescription = "4 de Outubro (Festa de São Francisco) até 1º de Novembro (Todos os Santos)",
            monthsCovered = listOf(10, 11), // Outubro, Novembro
            startDayMonthStr = "4 de Outubro",
            endDayMonthStr = "1º de Novembro",
            originAndHistory = "Outra das 5 quaresmas praticadas pela Ordem Franciscana de Santa Maria dos Anjos. Francisco jejuava 40 dias em honra à corte celestial e para preparar a festa de Todos os Santos da Igreja.",
            spiritualPurpose = "Desapego dos bens materiais, imitação das virtudes dos santos canonizados e renovação da caridade com os pobres e enfermos.",
            recommendedPractices = listOf(
                "Leitura diária da vida de um Santo da Igreja",
                "Reza da Ladainha de Todos os Santos",
                "Desapego: doar roupas ou objetos que não usa mais",
                "Oração pela paz e reconciliação nas famílias"
            ),
            specialPrayers = listOf(
                LentPrayer(
                    title = "Oração da Paz de São Francisco",
                    latinTitle = "Instrumentum Pacis",
                    textPt = "Senhor, fazei de mim um instrumento de vossa paz. Onde houver ódio, que eu leve o amor; onde houver ofensa, que eu leve o perdão; onde houver discórdia, que eu leve a união; onde houver dúvida, que eu leve a fé. Ó Mestre, fazei que eu procure mais consolar que ser consolado; compreender que ser compreendido; amar que ser amado.",
                    textLa = "Domine, fac me instrumentum pacis tuae: ubi est odium, faciam amorem; ubi iniuria, veniam; ubi dubium, fidem; ubi desperatio, spem; ubi tenebrae, lucem. Amen."
                )
            ),
            dailyMeditations = listOf(
                LentMeditationDay(1, "Paz e Bem", "Gálatas 6, 14", "Longe de mim gloriar-me a não ser na cruz de nosso Senhor Jesus Cristo.", "Ofereça um sorriso e uma palavra bondosa a alguém difícil."),
                LentMeditationDay(2, "A Perfeita Alegria", "Mateus 5, 3-10", "Bem-aventurados os pobres de espírito, porque deles é o Reino dos Céus.", "Faça uma visita a um idoso ou doente.")
            )
        ),

        // 7. Quaresma do Santo Natal / Advento (Novembro e Dezembro)
        CatholicLentPeriod(
            id = "lent_advent_philippian",
            title = "Quaresma do Natal (Quaresma Filipina / Advento)",
            subtitle = "Doce Espera da Encarnação do Menino Jesus",
            patron = "São José, Virgem Maria e Menino Jesus",
            periodDescription = "15 de Novembro (Festa de São Filipe no Oriente / Santo André) até 24 de Dezembro (Véspera do Natal)",
            monthsCovered = listOf(11, 12), // Novembro e Dezembro
            startDayMonthStr = "15 de Novembro (ou início do Advento)",
            endDayMonthStr = "24 de Dezembro",
            originAndHistory = "Conhecida como Quaresma de Santo André no Ocidente e Quaresma de São Filipe no rito bizantino. Desde o século VI (Concílio de Tours), os cristãos guardavam 40 dias de preparação penitencial e alegre para o Natal do Senhor.",
            spiritualPurpose = "Purificar a morada do nosso coração para que o Menino Jesus nasça em nós; vigiar em oração e aguardar a segunda vinda gloriosa de Cristo.",
            recommendedPractices = listOf(
                "Montagem do Presépio e Coroa do Advento em casa",
                "Reza da Novena de Natal",
                "Confissão Sacramental antes do Natal",
                "Obras de misericórdia para crianças e famílias pobres",
                "Oração diária a São José"
            ),
            specialPrayers = listOf(
                LentPrayer(
                    title = "Oração do Advento ao Menino Jesus",
                    latinTitle = "Veni, Domine Iesu",
                    textPt = "Vinde, Senhor Jesus, e não tardeis! Purificai o nosso coração com o Vosso amor, para que possamos acolher-Vos dignamente na gruta humilde da nossa alma. Concedei paz às nossas famílias e ao mundo inteiro. Amém.",
                    textLa = "Veni, Domine Iesu, noli tardare: relaxa facinora plebis tuae. Amen."
                ),
                LentPrayer(
                    title = "Oração a São José no Advento",
                    latinTitle = "Ad Te Beate Ioseph",
                    textPt = "A vós, bem-aventurado São José, recorremos em nossa tribulação. Guardai a nossa família assim como guardastes o Menino Jesus e a Virgem Maria na noite santa de Belém. Amém."
                )
            ),
            dailyMeditations = listOf(
                LentMeditationDay(1, "A Luz que Brilha nas Trevas", "Isaías 9, 1", "O povo que andava nas trevas viu uma grande luz. Sobre os que habitavam na terra da sombra da morte resplandeceu a luz.", "Acenda uma vela e faça 10 minutos de oração silenciosa."),
                LentMeditationDay(2, "A Voz no Deserto", "Lucas 3, 4", "Preparai o caminho do Senhor, endireitai as suas veredas. Todo vale será aterrado, e todo monte será aplainado.", "Faça um bom exame de consciência para se confessar.")
            )
        )
    )

    fun getLentsForMonth(month1Indexed: Int): List<CatholicLentPeriod> {
        return allLents.filter { it.monthsCovered.contains(month1Indexed) }
    }

    fun getCurrentMonthLents(): List<CatholicLentPeriod> {
        val currentMonth = Calendar.getInstance().get(Calendar.MONTH) + 1 // 1-indexed
        return getLentsForMonth(currentMonth)
    }

    fun getActiveLentPeriodForToday(): CatholicLentPeriod? {
        val currentMonth = Calendar.getInstance().get(Calendar.MONTH) + 1
        // Return first matching current month or default to Paschal
        return allLents.firstOrNull { it.monthsCovered.contains(currentMonth) } ?: allLents.first()
    }
}
