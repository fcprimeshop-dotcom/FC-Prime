package com.example.data.repository

import com.example.data.model.CatholicNovena
import com.example.data.model.NovenaCategory
import com.example.data.model.NovenaDay

object CatholicNovenaRepository {

    val allNovenas: List<CatholicNovena> = listOf(
        // 1. Novena a São José
        CatholicNovena(
            id = "novena_sao_jose",
            saintName = "São José",
            title = "Novena a São José",
            subtitle = "Patrono Universal da Igreja, das Famílias e dos Trabalhadores",
            patronage = "Família, Trabalho, Casa própria, Pais e Boa Morte",
            feastDay = "19 de Março / 1º de Maio",
            category = NovenaCategory.SANTOS,
            introText = "São José é o homem justo escolhido por Deus para ser pai adotivo de Jesus Cristo e castíssimo guardião da Santíssima Virgem Maria. Santa Teresa de Ávila afirmava: 'Nunca pedi coisa alguma a São José que ele não me tenha alcançado'.",
            openingPrayer = "Em nome do Pai, do Filho e do Espírito Santo. Amém.\n\nÓ glorioso São José, a quem Deus confiou a custódia da mais santa e pura família da terra: sede também o guardião e protetor da nossa alma e das nossas famílias. Alcançai-nos do Vosso Divino Filho adotivo a graça que com tanta confiança Vos pedimos nesta novena.",
            closingPrayer = "Lembrai-vos, ó puríssimo esposo da Virgem Maria, meu doce protetor São José, que jamais se ouviu dizer que alguém tivesse invocado a vossa proteção sem ter sido consolado. Cheio de confiança, recorro a vós. Não desprezeis a minha súplica, ó pai nutrício do Redentor, mas atendei-a piedosamente. Amém.\n\n(Rezar 1 Pai Nosso, 1 Ave Maria e 1 Glória ao Pai)",
            days = (1..9).map { day ->
                when (day) {
                    1 -> NovenaDay(
                        1,
                        "São José, Homem Justo e Fiel",
                        "Mateus 1, 19",
                        "A Escritura chama José de 'homem justo'. A sua justiça era a docilidade aos desígnios de Deus e a fé inabalável em meio ao mistério.",
                        "Ó glorioso São José, concedei-me a virtude da retidão de coração e a graça de cumprir em tudo a vontade do Pai celeste.",
                        "Pratique a escuta e o silêncio interior antes de falar hoje."
                    )
                    2 -> NovenaDay(
                        2,
                        "São José, Castíssimo Esposo de Maria",
                        "Lucas 1, 27",
                        "Com amor reverente e virginal, São José guardou a dignidade da Mãe de Deus, tornando-se modelo supremo de respeito e zelo conjugal.",
                        "São José castíssimo, guardai a pureza do meu corpo e da minha mente, e protegei todas as famílias cristãs contra a dissolução dos costumes.",
                        "Reze 3 Ave Marias pedindo a virtude da santa pureza."
                    )
                    3 -> NovenaDay(
                        3,
                        "São José, Protetor do Menino Jesus",
                        "Mateus 2, 13-14",
                        "No perigo da perseguição de Herodes, José ergueu-se de noite e levou o Menino e sua Mãe para o Egito, arriscando tudo pela vida do Salvador.",
                        "Ó Santo patriarca, protegei a nossa casa e os nossos filhos contra todo perigo espiritual e material.",
                        "Dedique um tempo especial de diálogo carinhoso com seus familiares."
                    )
                    4 -> NovenaDay(
                        4,
                        "São José Operário, Modelo dos Trabalhadores",
                        "Mateus 13, 55",
                        "Na oficina de Nazaré, São José santificou o suor do trabalho diário, ensinando ao Criador do Universo o ofício de carpinteiro.",
                        "São José Trabalhador, abençoai o nosso pão de cada dia, concedei emprego aos desempregados e dignidade ao nosso labor.",
                        "Ofereça todo o seu cansaço do trabalho a Deus com alegria e sem queixas."
                    )
                    5 -> NovenaDay(
                        5,
                        "São José, Mestre da Oração e do Silêncio",
                        "Lucas 2, 19",
                        "Nenhuma palavra de São José foi registrada nos Evangelhos; toda a sua vida foi adoração contínua, silêncio operoso e oração oculta.",
                        "Ensinai-me, ó Santo Patriarca, a amar o silêncio da oração e a reconhecer a voz de Deus no segredo do meu coração.",
                        "Fique 15 minutos em completo silêncio contemplando a presença divina."
                    )
                    6 -> NovenaDay(
                        6,
                        "São José, Terror dos Demônios",
                        "Salmo 91, 11-12",
                        "Pela sua pureza perfeita e humildade, São José faz tremer as hostes infernais e dissipa todas as ilusões do inimigo das almas.",
                        "Terror dos demônios, livrai-me das tentações do maligno, dos vícios e de todo desânimo na vida espiritual.",
                        "Reze a oração a São Miguel Arcanjo em união com São José."
                    )
                    7 -> NovenaDay(
                        7,
                        "São José, Providência nas Dificuldades",
                        "Gênesis 41, 55",
                        "Assim como o antigo José alimentou o povo no Egito, o novo José foi feito administrador dos tesouros de Deus para os Seus devotos.",
                        "Socorrei-me, ó Pai bondoso, em minhas aflições materiais e espirituais (mencione a graça desejada). Confio em vossa intercessão!",
                        "Faça uma doação ou esmola aos mais necessitados em honra a São José."
                    )
                    8 -> NovenaDay(
                        8,
                        "São José, Patrono da Boa Morte",
                        "Lucas 2, 29",
                        "São José teve a suprema dita de expirar suavemente nos braços consoladores de Jesus e de Maria Santíssima.",
                        "Alcançai-me, meu doce advogado, a graça de uma santa morte, munido dos Santos Sacramentos e em paz com Deus.",
                        "Reze pelas almas dos falecidos e agonizantes de hoje."
                    )
                    else -> NovenaDay(
                        9,
                        "São José, Padroeiro da Santa Igreja Católica",
                        "Efésios 5, 25-27",
                        "O Papa Pio IX proclamou São José Patrono Universal da Igreja Católica para que ele a defendesse das tempestades do mundo.",
                        "Ó São José glorioso, sustentai a Igreja, o Papa, os Bispos e Sacerdotes, e concedei-me a perseverança final até o Céu. Amém.",
                        "Agradeça a Deus por todas as graças recebidas durante estes 9 dias."
                    )
                }
            }
        ),

        // 2. Novena a Santa Rita de Cássia
        CatholicNovena(
            id = "novena_santa_rita",
            saintName = "Santa Rita de Cássia",
            title = "Novena a Santa Rita de Cássia",
            subtitle = "Advogada das Causas Impossíveis e Desesperadas",
            patronage = "Causas impossíveis, Casamentos difíceis, Mães aflitas e Feridas",
            feastDay = "22 de Maio",
            category = NovenaCategory.CAUSAS_URGENTES,
            introText = "Santa Rita é conhecida mundialmente como a 'Santa dos Impossíveis'. Esposa, mãe, viúva e monja agostiniana estigmatizada com o espinho da Paixão de Cristo, ela suportou todas as dores com amor incondicional e perdão heroico.",
            openingPrayer = "Ó poderosa Santa Rita, chamada Advogada das causas sem esperança e dos casos impossíveis: sob o peso das angústias que me oprimem, recorro a vós com a mais viva confiança. Vinde em meu socorro e apresentai diante de Jesus Crucificado a minha prece aflita.",
            closingPrayer = "Ó Santa Rita de Cássia, sede a minha intercessora junto a Deus. Que pela virtude da santa Cruz, eu receba o consolo nas minhas aflições e a firme esperança da salvação eterna. Amém.\n\n(Rezar 1 Pai Nosso, 1 Ave Maria e 1 Glória ao Pai)",
            days = (1..9).map { day ->
                NovenaDay(
                    dayNumber = day,
                    dayTitle = "Dia $day: A Paciência Heroica e o Perfume das Rosas",
                    scriptureRef = "Romanos 12, 12",
                    meditation = "Alegres na esperança, pacientes na tribulação, perseverantes na oração. Santa Rita transformou sofrimentos em rosas de santidade.",
                    prayerText = "Santa Rita amável, que soubestes perdoar os assassinos de vosso esposo e orar pela conversão dos vossos filhos: alcançai-me a graça de nunca desanimar diante das portas fechadas do mundo.",
                    virtueOrPractice = "Perdoe sinceramente alguém que tenha lhe ofendido."
                )
            }
        ),

        // 3. Novena a Santo Expedito
        CatholicNovena(
            id = "novena_santo_expedito",
            saintName = "Santo Expedito",
            title = "Novena a Santo Expedito",
            subtitle = "Mártir da Fé e Santo das Causas Justas e Urgentes",
            patronage = "Causas urgentes, Processos judiciais, Concursos e Jovens",
            feastDay = "19 de Abril",
            category = NovenaCategory.CAUSAS_URGENTES,
            introText = "Santo Expedito era comandante da Legião Romana de Melitene. Ao decidir se converter ao Cristianismo, o demônio apareceu em forma de corvo gritando 'Cras!' (Amanhã!). Expedito pisoteou o corvo dizendo 'Hodie!' (Hoje!). Mártir por não adiar a entrega a Deus.",
            openingPrayer = "Meu Santo Expedito das causas justas e urgentes, socorrei-me nesta hora de aflição e desespero. Intercedei por mim junto a Nosso Senhor Jesus Cristo, vós que sois um guerreiro santo e consolador dos aflitos.",
            closingPrayer = "Santo Expedito, eu vos prometo propagar a vossa devoção e agradecer a Deus a graça que sei que pela vossa intercessão alcançarei. Hodie, Hoje mesmo, dai-me paz e vitória! Amém.",
            days = (1..9).map { day ->
                NovenaDay(
                    dayNumber = day,
                    dayTitle = "Dia $day: A Prontidão e a Decisão por Cristo (Hodie!)",
                    scriptureRef = "Hebreus 3, 15",
                    meditation = "Se hoje ouvirdes a sua voz, não endureçais os vossos corações. Não deixes para amanhã a tua conversão nem a tua oração.",
                    prayerText = "Santo Expedito, ajudai-me a superar a procrastinação espiritual, a preguiça e a ansiedade. Que Deus apresse o socorro para a minha urgente necessidade.",
                    virtueOrPractice = "Cumpra imediatamente uma obrigação que você vinha adiando."
                )
            }
        ),

        // 4. Novena a Nossa Senhora Desatadora dos Nós
        CatholicNovena(
            id = "novena_desatadora_nos",
            saintName = "Nossa Senhora Desatadora dos Nós",
            title = "Novena a N. Sra. Desatadora dos Nós",
            subtitle = "Mãe Compassiva que Desata os Nós da Nossa Vida",
            patronage = "Conflitos familiares, Dívidas, Vícios, Relacionamentos e Tribulações",
            feastDay = "8 de Dezembro / 28 de Setembro",
            category = NovenaCategory.MARIANAS,
            introText = "Santo Irineu de Lyon (séc. II) escreveu: 'O nó da desobediência de Eva foi desatado pela obediência de Maria'. Esta devoção mariana especial é amada pelo Papa Francisco para desatar os nós insolúveis do pecado, das mágoas e dos conflitos.",
            openingPrayer = "Santa Maria cheia da presença de Deus, durante os dias de vossa vida aceitastes com grande humildade a santa vontade do Pai: vinde desatar os nós que asfixiam a minha alma e perturbam a minha paz.",
            closingPrayer = "Maria, Mãe do Belo Amor e Desatadora dos Nós, eu confio em vossas mãos maternais este nó da minha vida (mencione o nó). Ninguém que a vós recorreu jamais ficou desamparado. Amém.\n\n(Rezar a Salve Rainha)",
            days = (1..9).map { day ->
                NovenaDay(
                    dayNumber = day,
                    dayTitle = "Dia $day: Desatando o Nó do Desânimo e da Angústia",
                    scriptureRef = "Lucas 1, 38",
                    meditation = "Eis aqui a serva do Senhor; faça-se em mim segundo a tua palavra. Nas mãos de Maria, nenhuma fita permanece embaraçada.",
                    prayerText = "Mãe amada, recebei este nó que me causa insônia e dor. Pela Vossa graça e pela Cruz de Vosso Filho, desatai-o para sempre.",
                    virtueOrPractice = "Faça um ato de profunda confiança, entregando o seu maior problema a Maria."
                )
            }
        ),

        // 5. Novena a São Miguel Arcanjo
        CatholicNovena(
            id = "novena_sao_miguel",
            saintName = "São Miguel Arcanjo",
            title = "Novena a São Miguel Arcanjo",
            subtitle = "Príncipe da Milícia Celeste e Defensor do Povo de Deus",
            patronage = "Combate espiritual, Libertação, Proteção dos enfermos e Polícia",
            feastDay = "29 de Setembro / 8 de Maio",
            category = NovenaCategory.ARCANJOS,
            introText = "São Miguel Arcanjo é o comandante supremo dos exércitos de Deus. O seu grito 'Quis ut Deus?' (Quem é como Deus?) derrubou Lúcifer dos céus. A novena a São Miguel é uma poderosa arma de proteção e vitória espiritual.",
            openingPrayer = "São Miguel Arcanjo, defendei-nos no combate; sede o nosso refúgio contra as maldades e ciladas do demônio. Ordene-lhe Deus, instantemente o pedimos, e vós, príncipe da milícia celeste, pela virtude divina, precipitai no inferno a Satanás.",
            closingPrayer = "Glorioso São Miguel, que com vosso escudo e espada defendeis a honra do Senhor: velai sobre mim, minha família e a Igreja Católica neste mundo tenebroso. Rogai por nós agora e na hora da nossa morte. Amém.",
            days = (1..9).map { day ->
                NovenaDay(
                    dayNumber = day,
                    dayTitle = "Dia $day: O Escudo da Fé e a Luz da Verdade",
                    scriptureRef = "Apocalipse 12, 7",
                    meditation = "Houve combate no céu: Miguel e os seus anjos batalhavam contra o dragão. A vitória de Deus é certa para quem persevera.",
                    prayerText = "São Miguel Arcanjo, livrai-me das artimanhas do pecado, das línguas maldizentes e de todas as tentações contra a fé.",
                    virtueOrPractice = "Abstenha-se de comentários negativos e faça um ato de louvor a Deus."
                )
            }
        ),

        // 6. Novena das Rosas de Santa Teresinha do Menino Jesus
        CatholicNovena(
            id = "novena_santa_teresinha",
            saintName = "Santa Teresinha do Menino Jesus",
            title = "Novena Milagrosa das Rosas",
            subtitle = "Doutora da Igreja e Padroeira das Missões",
            patronage = "Missões, Tuberculose, Floristas, Perda dos pais e Pequena Via de Amor",
            feastDay = "1º de Outubro",
            category = NovenaCategory.SANTOS,
            introText = "Santa Teresinha de Lisieux prometeu antes de morrer: 'Passarei o meu céu fazendo o bem sobre a terra. Farei cair uma chuva de rosas'. Quem reza esta novena com amor muitas vezes recebe como sinal a flor ou a consolação de sua prece atendida.",
            openingPrayer = "Santíssima Trindade, Pai, Filho e Espírito Santo, eu Vos agradeço todos os favores com que enriquecestes a alma de Santa Teresinha durante os seus 24 anos nesta terra. Pelos seus méritos de amor, concedei-me a graça que ardentemente Vos peço.",
            closingPrayer = "Santa Teresinha do Menino Jesus, que prometestes fazer cair do Céu uma chuva de rosas: lançai sobre o meu coração a vossa rosa de consolação e santidade. Fazei-me amar a Jesus como vós O amastes. Amém.\n\n(Rezar 24 'Glórias ao Pai' pelos 24 anos de sua vida na terra)",
            days = (1..9).map { day ->
                NovenaDay(
                    dayNumber = day,
                    dayTitle = "Dia $day: A Pequena Via da Infância Espiritual",
                    scriptureRef = "Mateus 18, 3",
                    meditation = "Se não vos converterdes e não vos tornardes como crianças, não entrareis no Reino dos Céus. O amor nas pequenas coisas vale mais que grandes obras sem amor.",
                    prayerText = "Minha querida Santa Teresinha, ensinai-me a ser pequenino aos olhos do Pai e a confiar cegamente na Sua infinita misericórdia.",
                    virtueOrPractice = "Faça uma pequena gentileza oculta a alguém sem esperar reconhecimento."
                )
            }
        ),

        // 7. Novena a Santo Antônio de Pádua
        CatholicNovena(
            id = "novena_santo_antonio",
            saintName = "Santo Antônio de Pádua",
            title = "Novena a Santo Antônio de Pádua",
            subtitle = "Doutor Evangélico, Amigo dos Pobres e Santo dos Milagres",
            patronage = "Objetos perdidos, Casamentos, Pobres, Pães e Pregadores",
            feastDay = "13 de Junho",
            category = NovenaCategory.SANTOS,
            introText = "Frei franciscano, profundo conhecedor das Sagradas Escrituras e pregador ardente, Santo Antônio é um dos santos mais populares e amados da Cristandade, cujas mãos seguram o Menino Jesus e os lírios da pureza.",
            openingPrayer = "Ó admirável e amável Santo Antônio de Pádua, vosso amor a Deus e a vossa caridade para com os homens vos tornaram digno de possuir poderes miraculosos nesta terra. Olhai para a minha aflição e vinde socorrer-me.",
            closingPrayer = "Santo Antônio glorioso, alcançai-me o que vos peço se for para maior glória de Deus e salvação da minha alma. E dai-me sempre um coração generoso com os mais pobres e necessitados. Amém.\n\n(Rezar o Responsorio: 'Se milagres desejais...')",
            days = (1..9).map { day ->
                NovenaDay(
                    dayNumber = day,
                    dayTitle = "Dia $day: O Pão dos Pobres e a Caridade Fraterna",
                    scriptureRef = "1 Coríntios 13, 13",
                    meditation = "Agora permanecem estas três virtudes: a fé, a esperança e o amor. Mas a maior delas é o amor.",
                    prayerText = "Santo Antônio, que fostes a voz dos sem voz e socorro dos necessitados: fazei-me participante da vossa bondade e concedei-me a graça que peço.",
                    virtueOrPractice = "Separe alimentos ou faça a doação do 'Pão de Santo Antônio' a uma pessoa pobre."
                )
            }
        ),

        // 8. Novena a São Judas Tadeu
        CatholicNovena(
            id = "novena_sao_judas",
            saintName = "São Judas Tadeu",
            title = "Novena a São Judas Tadeu",
            subtitle = "Apóstolo do Senhor e Padroeiro dos Casos Desesperados",
            patronage = "Causas sem esperança, Hospitais, Funcionários públicos e Concursos",
            feastDay = "28 de Outubro",
            category = NovenaCategory.CAUSAS_URGENTES,
            introText = "São Judas Tadeu era primo carnal de Jesus e irmão de São Tiago Menor. Na sua carta apostólica, exorta os fiéis a combaterem pela fé. A Igreja o invoca universalmente como o grande padroeiro das causas mais difíceis e desesperadas.",
            openingPrayer = "São Judas Tadeu, apóstolo glorioso e servo fiel de Jesus: a Igreja vos honra e invoca universalmente como patrono dos casos desesperados e das coisas quase sem remédio. Vinde em meu socorro nesta grande aflição.",
            closingPrayer = "Prometo-vos, ó bendito São Judas, lembrar-me sempre deste grande favor, honrar-vos sempre como meu especial e poderoso padroeiro e encorajar com gratidão a vossa devoção. Amém.",
            days = (1..9).map { day ->
                NovenaDay(
                    dayNumber = day,
                    dayTitle = "Dia $day: A Esperança Contra Toda a Esperança",
                    scriptureRef = "Judas 1, 20-21",
                    meditation = "Edificai-vos a vós mesmos sobre a vossa santíssima fé, orando no Espírito Santo, conservai-vos no amor de Deus.",
                    prayerText = "São Judas Tadeu, concedei-me alívio em minhas tribulações espirituais e temporais. Apressai o vosso socorro junto ao Sagrado Coração de Jesus.",
                    virtueOrPractice = "Renove sua esperança acendendo uma vela ou fazendo uma prece com confiança absoluta."
                )
            }
        ),

        // 9. Novena ao Sagrado Coração de Jesus
        CatholicNovena(
            id = "novena_sagrado_coracao",
            saintName = "Sagrado Coração de Jesus",
            title = "Novena ao Sagrado Coração de Jesus",
            subtitle = "Fornalha Ardente de Amor e Misericórdia Divina",
            patronage = "Paz interior, Perdão dos pecados, Consagração dos lares e Graças espirituais",
            feastDay = "Sexta-feira após a Solenidade de Corpus Christi",
            category = NovenaCategory.JESUS,
            introText = "Revelado a Santa Margarida Maria Alacoque com a promessa de 12 grandes graças para aqueles que honrarem o Seu Coração Divino, ferido e transpassado de amor pela humanidade.",
            openingPrayer = "Ó meu Jesus, dissestes: 'Pedi e recebereis, buscai e achareis, batei e abrir-se-vos-á'. Eis que aqui venho bater, buscar e pedir a graça que me é tão necessária ao Vosso Sagrado Coração.",
            closingPrayer = "Sagrado Coração de Jesus, eu coloco toda a minha confiança em Vós. Doce Coração de Jesus, sede o meu amor! Doce Coração de Maria, sede a minha salvação! Amém.",
            days = (1..9).map { day ->
                NovenaDay(
                    dayNumber = day,
                    dayTitle = "Dia $day: Vinde a Mim Todos Vós que Estais Cansados",
                    scriptureRef = "Mateus 11, 28-29",
                    meditation = "Vinde a mim, todos os que estais cansados e oprimidos, e eu vos aliviarei. Tomai sobre vós o meu jugo e aprendei de mim, porque sou manso e humilde de coração.",
                    prayerText = "Coração Eucarístico de Jesus, abrasai a minha frieza com as chamas da Vossa caridade infinita.",
                    virtueOrPractice = "Faça uma visita ou adoração ao Santíssimo Sacramento hoje."
                )
            }
        ),

        // 10. Novena de Nossa Senhora Aparecida
        CatholicNovena(
            id = "novena_nsra_aparecida",
            saintName = "Nossa Senhora Aparecida",
            title = "Novena de Nossa Senhora Aparecida",
            subtitle = "Rainha e Padroeira do Brasil",
            patronage = "Brasil, Famílias brasileiras, Pescadores e Crianças",
            feastDay = "12 de Outubro",
            category = NovenaCategory.MARIANAS,
            introText = "Encontrada em 1717 nas águas do Rio Paraíba do Sul por humildes pescadores, a imagem da Imaculada Conceição de cor morena operou incontáveis milagres de libertação e fé por todo o Brasil.",
            openingPrayer = "Ó Virgem Aparecida, Mãe amável e soberana do Brasil: a vós consagramos o nosso coração, o nosso país e as nossas famílias. Olhai com amor para o vosso povo que a vós clama.",
            closingPrayer = "Nossa Senhora da Conceição Aparecida, rogai por nós, pelo Brasil e por todas as nossas famílias. Amém.\n\n(Rezar 1 Pai Nosso e 3 Ave Marias)",
            days = (1..9).map { day ->
                NovenaDay(
                    dayNumber = day,
                    dayTitle = "Dia $day: As Redes Cheias de Fé e Esperança",
                    scriptureRef = "Lucas 5, 5",
                    meditation = "Mestre, havendo trabalhado toda a noite, nada apanhamos; mas sobre a tua palavra lançarei as redes.",
                    prayerText = "Mãe Aparecida, enchei as nossas redes com as bênçãos do céu, o trabalho digno e a paz em nossos lares.",
                    virtueOrPractice = "Reze uma Ave Maria em intenção de todas as famílias do Brasil."
                )
            }
        )
    )

    fun getNovenaById(id: String): CatholicNovena? {
        return allNovenas.firstOrNull { it.id == id }
    }

    fun getNovenasByCategory(category: NovenaCategory): List<CatholicNovena> {
        if (category == NovenaCategory.TODAS) return allNovenas
        return allNovenas.filter { it.category == category }
    }
}
