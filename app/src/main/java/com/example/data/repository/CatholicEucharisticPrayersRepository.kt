package com.example.data.repository

import com.example.data.model.EucharisticPrayer
import com.example.data.model.EucharisticPrayerSection
import com.example.data.model.LiturgicalDialogueItem
import com.example.data.model.LiturgicalRole

object CatholicEucharisticPrayersRepository {

    val allPrayers: List<EucharisticPrayer> = listOf(
        // ==========================================
        // ORAÇÃO EUCARÍSTICA I (Cânon Romano)
        // ==========================================
        EucharisticPrayer(
            id = "oracao_eucaristica_1",
            number = "I",
            title = "Oração Eucarística I",
            subtitle = "Cânon Romano",
            description = "A mais venerável e antiga oração eucarística da Igreja Católica de Rito Romano. Caracterizada pela solene comemoração dos Apóstolos, Mártires e Santos da Igreja primitiva.",
            tags = listOf("Solene", "Tradicional", "Cânon Romano", "Santos Mártires"),
            sections = listOf(
                EucharisticPrayerSection(
                    id = "oe1_dialogo",
                    title = "Diálogo Inicial & Prefácio",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "O Senhor esteja convosco."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Ele está no meio de nós."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Corações ao alto."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "O nosso coração está em Deus."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Demos graças ao Senhor, nosso Deus."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "É nosso dever e nossa salvação."),
                        LiturgicalDialogueItem(LiturgicalRole.TODOS, "Santo, Santo, Santo, Senhor, Deus do universo! O céu e a terra proclamam a vossa glória. Hosana nas alturas! Bendito o que vem em nome do Senhor! Hosana nas alturas!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe1_oferta",
                    title = "Suplica e Oferenda Inicial",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Pai de misericórdia, a quem sobem nossos louvores, nós vos pedimos por Jesus Cristo, vosso Filho e Senhor nosso, que abençoeis estas oferendas, este santo e imaculado sacrifício. Nós as oferecemos antes de tudo pela vossa Igreja santa e católica: concedei-lhe a paz, protegei-a, conservai-a na unidade e governai-a por toda a terra, em comunhão com o vosso servo o Papa, o nosso Bispo e todos os que guardam a fé católica e apostólica."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Abençoai, Senhor, as nossas ofertas!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe1_vivos",
                    title = "Memento dos Vivos & Comunhão com os Santos",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Lembrai-vos, ó Pai, dos vossos filhos e filhas e de todos os que aqui estão reunidos, cuja fé e dedicação conheceis... Em comunhão com toda a Igreja, celebramos o dia em que Cristo venceu a morte e nos fez participantes de sua vida imortal. Veneramos a memória da gloriosa e sempre Virgem Maria, Mãe de Deus e de nosso Senhor Jesus Cristo, de seu esposo São José, dos vossos santos Apóstolos e Mártires: Pedro e Paulo, André, Tiago e João, Tomé, Tiago e Filipe, Bartolomeu e Mateus, Simão e Tadeu; Lino, Cleto, Clemente, Sisto, Cornélio e Cipriano, Lourenço e Crisógono, João e Paulo, Cosme e Damião, e de todos os vossos Santos. Por seus méritos e preces concedei-nos em tudo a vossa proteção."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Em comunhão com os santos vos louvamos, Senhor!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe1_epiclese",
                    title = "Epiclese (Invocação do Espírito Santo)",
                    rubric = "O celebrante estende as mãos sobre as oferendas.",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Recebei, ó Pai, com bondade, a oferenda dos vossos servos e de toda a vossa família; dai-nos a vossa paz nesta vida, livrai-nos da condenação eterna e acolhei-nos entre os vossos eleitos. Dignai-vos, ó Deus, abençoar e santificar estas oferendas, para que se tornem para nós o Corpo e o Sangue de vosso amado Filho, nosso Senhor Jesus Cristo.")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe1_consagracao",
                    title = "Narrativa da Instituição e Consagração",
                    isConsecration = true,
                    rubric = "As palavras do Senhor devem ser proferidas de modo claro e audível.",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Na noite em que ia ser entregue, ele tomou o pão em suas mãos santas e veneráveis, elevou os olhos ao céu, a vós, ó Deus, seu Pai todo-poderoso, deu graças, benzeu-o, partiu-o e deu-o a seus discípulos, dizendo:"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "TOMAI, TODOS, E COMEI: ISTO É O MEU CORPO, QUE SERÁ ENTREGUE POR VÓS.", rubric = "Mostra a hóstia consagrada ao povo, pousa-a sobre a patena e faz genuflexão em adoração."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Do mesmo modo, ao fim da ceia, ele tomou este magnífico cálice em suas mãos santas e veneráveis, deu graças novamente, benzeu-o e deu-o a seus discípulos, dizendo:"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "TOMAI, TODOS, E BEBEI: ESTE É O CÁLICE DO MEU SANGUE, O SANGUE DA NOVA E ETERNA ALIANÇA, QUE SERÁ DERRAMADO POR VÓS E POR TODOS PARA REMISSÃO DOS PECADOS. FAZEI ISTO EM MEMÓRIA DE MIM.", rubric = "Mostra o cálice ao povo, pousa-o sobre o corporal e faz genuflexão em adoração.")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe1_aclamacao",
                    title = "Aclamação Memorial",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Eis o mistério da fé!"),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Anunciamos, Senhor, a vossa morte e proclamamos a vossa ressurreição. Vinde, Senhor Jesus!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe1_falecidos",
                    title = "Memento dos Falecidos & Santos",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Lembrai-vos também, ó Pai, dos vossos filhos e filhas que partiram antes de nós com o sinal da fé e agora descansam no sono da paz. A eles, ó Pai, e a todos os que adormeceram no Cristo, concedei o repouso, a luz e a paz... E a nós, pecadores, vossos servos, que confiamos na vossa infinita misericórdia, concedei uma parte na comunidade dos vossos santos Apóstolos e Mártires: João Batista, Estêvão, Matias, Barnabé, Inácio, Alexandre, Marcelino e Pedro, Felicidade e Perpétua, Águeda, Luzia, Inês, Cecília, Anastácia e de todos os vossos santos."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Concedei-lhes, ó Senhor, a luz eterna!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe1_doxologia",
                    title = "Doxologia Solene Final",
                    rubric = "O sacerdote eleva o cálice e a patena.",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Por Cristo, com Cristo, em Cristo, a vós, Deus Pai todo-poderoso, na unidade do Espírito Santo, toda a honra e toda a glória, agora e por todos os séculos dos séculos."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Amém! Amém! Amém!")
                    )
                )
            )
        ),

        // ==========================================
        // ORAÇÃO EUCARÍSTICA II
        // ==========================================
        EucharisticPrayer(
            id = "oracao_eucaristica_2",
            number = "II",
            title = "Oração Eucarística II",
            subtitle = "Tradição Apostólica de Santo Hipólito",
            description = "Inspirada na anáfora da Tradição Apostólica atribuída a Santo Hipólito de Roma (séc. III). É a mais concisa e frequentemente utilizada nos dias de semana e celebrações comunitárias.",
            tags = listOf("Mais Usada", "Hipólito de Roma", "Dias de Semana", "Clássica"),
            sections = listOf(
                EucharisticPrayerSection(
                    id = "oe2_dialogo",
                    title = "Prefácio Próprio & Diálogo",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "O Senhor esteja convosco."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Ele está no meio de nós."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Corações ao alto."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "O nosso coração está em Deus."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Demos graças ao Senhor, nosso Deus."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "É nosso dever e nossa salvação."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Na verdade, é justo e necessário, é nosso dever e salvação dar-vos graças, sempre e em todo o lugar, a vós, Pai santo, por vosso amado Filho, Jesus Cristo. Ele é a vossa Palavra, pela qual tudo criastes. Ele é o nosso Salvador e Redentor, que se encarnou pelo Espírito Santo e nasceu da Virgem Maria. Ele, para cumprir a vossa vontade e reunir um povo santo para vós, estendeu os braços na cruz, destruiu a morte e manifestou a ressurreição. Por isso, com os anjos e todos os santos, proclamamos a vossa glória, dizendo com uma só voz:"),
                        LiturgicalDialogueItem(LiturgicalRole.TODOS, "Santo, Santo, Santo, Senhor, Deus do universo! O céu e a terra proclamam a vossa glória. Hosana nas alturas! Bendito o que vem em nome do Senhor! Hosana nas alturas!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe2_epiclese",
                    title = "Santificação das Oferendas (Epiclese)",
                    rubric = "O sacerdote estende as mãos sobre as oferendas.",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Na verdade, ó Pai, vós sois santo e fonte de toda a santidade. Santificai, pois, estas oferendas, derramando sobre elas o vosso Espírito, a fim de que se tornem para nós o Corpo e o Sangue de Jesus Cristo, vosso Filho e Senhor nosso."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Santificai a nossa oferenda, ó Senhor!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe2_consagracao",
                    title = "Narrativa da Instituição e Consagração",
                    isConsecration = true,
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Estando para ser entregue e abraçando livremente a paixão, Jesus tomou o pão, deu graças, partiu-o e o deu a seus discípulos, dizendo:"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "TOMAI, TODOS, E COMEI: ISTO É O MEU CORPO, QUE SERÁ ENTREGUE POR VÓS.", rubric = "Mostra a hóstia consagrada ao povo, pousa-a sobre a patena e faz genuflexão."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Do mesmo modo, ao fim da ceia, ele tomou o cálice em suas mãos, deu graças novamente e o deu a seus discípulos, dizendo:"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "TOMAI, TODOS, E BEBEI: ESTE É O CÁLICE DO MEU SANGUE, O SANGUE DA NOVA E ETERNA ALIANÇA, QUE SERÁ DERRAMADO POR VÓS E POR TODOS PARA REMISSÃO DOS PECADOS. FAZEI ISTO EM MEMÓRIA DE MIM.", rubric = "Mostra o cálice ao povo, pousa-o sobre o corporal e faz genuflexão.")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe2_aclamacao",
                    title = "Mistério da Fé",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Eis o mistério da fé!"),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Todas as vezes que comemos deste pão e bebemos deste cálice, anunciamos, Senhor, a vossa morte, enquanto esperamos a vossa vinda!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe2_intercessoes",
                    title = "Memorial, Oferta e Intercessões",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Celebrando, pois, a memória da morte e ressurreição do vosso Filho, nós vos oferecemos, ó Pai, o Pão da vida e o Cálice da salvação; e vos agradecemos porque nos tornastes dignos de estar aqui na vossa presença e vos servir."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Recebei, ó Senhor, a nossa oferta!"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "E nós vos suplicamos que, participando do Corpo e Sangue de Cristo, sejamos reunidos pelo Espírito Santo num só corpo. Lembrai-vos, ó Pai, da vossa Igreja que se espalha por todo o mundo: fazei-a crescer na caridade, em comunhão com o Papa, com o nosso Bispo e todos os ministros do vosso povo."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Lembrai-vos, ó Pai, da vossa Igreja!"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Lembrai-vos também dos nossos irmãos e irmãs que morreram na esperança da ressurreição e de todos os que partiram desta vida: acolhei-os junto a vós na luz da vossa face. Enfim, nós vos pedimos, tende misericórdia de todos nós, e dai-nos participar da vida eterna, com a Virgem Maria, Mãe de Deus, São José, seu esposo, os santos Apóstolos e todos os que neste mundo vos serviram na amizade, a fim de vos louvarmos e glorificarmos por Jesus Cristo, vosso Filho."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Concedei-nos o convívio dos eleitos!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe2_doxologia",
                    title = "Doxologia Final",
                    rubric = "O sacerdote eleva a patena com a hóstia e o cálice.",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Por Cristo, com Cristo, em Cristo, a vós, Deus Pai todo-poderoso, na unidade do Espírito Santo, toda a honra e toda a glória, agora e por todos os séculos dos séculos."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Amém! Amém! Amém!")
                    )
                )
            )
        ),

        // ==========================================
        // ORAÇÃO EUCARÍSTICA III
        // ==========================================
        EucharisticPrayer(
            id = "oracao_eucaristica_3",
            number = "III",
            title = "Oração Eucarística III",
            subtitle = "Recomendada para Domingos e Festas",
            description = "Composta após o Concílio Vaticano II, possui uma teologia profunda da história da salvação, do sacrifício perfeito que se oferece do nascer ao pôr do sol e da unidade do Corpo Místico de Cristo.",
            tags = listOf("Domingos", "Festas Litúrgicas", "Solene", "Universal"),
            sections = listOf(
                EucharisticPrayerSection(
                    id = "oe3_dialogo",
                    title = "Diálogo & Louvor Cósmico",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "O Senhor esteja convosco."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Ele está no meio de nós."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Corações ao alto."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "O nosso coração está em Deus."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Demos graças ao Senhor, nosso Deus."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "É nosso dever e nossa salvação."),
                        LiturgicalDialogueItem(LiturgicalRole.TODOS, "Santo, Santo, Santo, Senhor, Deus do universo! O céu e a terra proclamam a vossa glória. Hosana nas alturas! Bendito o que vem em nome do Senhor! Hosana nas alturas!"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Na verdade, vós sois santo, ó Deus do universo, e tudo o que criastes proclama o vosso louvor, porque, por Jesus Cristo, vosso Filho e Senhor nosso, e pela força do Espírito Santo, dais vida e santidade a todas as coisas e não cessais de reunir para vós um povo que vos ofereça em toda parte, do nascer ao pôr do sol, um sacrifício perfeito."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Santificai e reuni o vosso povo!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe3_epiclese",
                    title = "Epiclese para a Consagração",
                    rubric = "O celebrante estende as mãos sobre as oferendas.",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Por isso, nós vos suplicamos, ó Pai: santificai pelo Espírito Santo as oferendas que vos apresentamos para serem consagradas, a fim de que se tornem o Corpo e o Sangue de vosso Filho, nosso Senhor Jesus Cristo, que nos mandou celebrar estes mistérios.")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe3_consagracao",
                    title = "Consagração do Pão e do Vinho",
                    isConsecration = true,
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Na noite em que ia ser entregue, Jesus tomou o pão, deu graças, partiu-o e o deu a seus discípulos, dizendo:"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "TOMAI, TODOS, E COMEI: ISTO É O MEU CORPO, QUE SERÁ ENTREGUE POR VÓS."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Do mesmo modo, ao fim da ceia, ele tomou o cálice em suas mãos, deu graças novamente e o deu a seus discípulos, dizendo:"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "TOMAI, TODOS, E BEBEI: ESTE É O CÁLICE DO MEU SANGUE, O SANGUE DA NOVA E ETERNA ALIANÇA, QUE SERÁ DERRAMADO POR VÓS E POR TODOS PARA REMISSÃO DOS PECADOS. FAZEI ISTO EM MEMÓRIA DE MIM.")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe3_aclamacao",
                    title = "Aclamação da Assembleia",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Eis o mistério da fé!"),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Salvador do mundo, salvai-nos, vós que nos libertastes pela cruz e ressurreição!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe3_intercessoes",
                    title = "Intercessões pela Igreja e Falecidos",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Celebrando agora, ó Pai, a memória da paixão redentora do vosso Filho, da sua gloriosa ressurreição e ascensão ao céu, e enquanto esperamos a sua segunda vinda, nós vos oferecemos em ação de graças este sacrifício vivo e santo. Olhai com bondade a oferenda da vossa Igreja e reconhecei nela o Cordeiro imolado..."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Recebei, ó Senhor, o nosso sacrifício!"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Que ele faça de nós uma oferenda perfeita para alcançarmos a vida eterna com os vossos eleitos: a Virgem Maria, Mãe de Deus, São José, seu esposo, os vossos santos Apóstolos e gloriosos Mártires, e todos os Santos... Acolhei com bondade no vosso reino os nossos irmãos e irmãs que partiram desta vida e todos os que morreram na vossa amizade."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "A todos dai, Senhor, a vossa paz!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe3_doxologia",
                    title = "Doxologia",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Por Cristo, com Cristo, em Cristo, a vós, Deus Pai todo-poderoso, na unidade do Espírito Santo, toda a honra e toda a glória, agora e por todos os séculos dos séculos."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Amém!")
                    )
                )
            )
        ),

        // ==========================================
        // ORAÇÃO EUCARÍSTICA IV
        // ==========================================
        EucharisticPrayer(
            id = "oracao_eucaristica_4",
            number = "IV",
            title = "Oração Eucarística IV",
            subtitle = "A Grande Síntese da História da Salvação",
            description = "Possui um prefácio inseparável que narra de forma grandiosa toda a História Sagrada: a criação do universo, a aliança, a fidelidade de Deus e a plenitude dos tempos em Jesus Cristo.",
            tags = listOf("História da Salvação", "Criação", "Aliança", "Rica Teologia"),
            sections = listOf(
                EucharisticPrayerSection(
                    id = "oe4_prefacio",
                    title = "Prefácio da Criação",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "O Senhor esteja convosco."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Ele está no meio de nós."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Corações ao alto."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "O nosso coração está em Deus."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Demos graças ao Senhor, nosso Deus."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "É nosso dever e nossa salvação."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Na verdade, é justo e necessário, é nosso dever e salvação dar-vos graças, Pai santo, porque sois o único Deus vivo e verdadeiro, que existis antes de todos os séculos e permaneceis para sempre, habitando numa luz inacessível. Criastes o universo com sabedoria e amor..."),
                        LiturgicalDialogueItem(LiturgicalRole.TODOS, "Santo, Santo, Santo, Senhor, Deus do universo! O céu e a terra proclamam a vossa glória. Hosana nas alturas! Bendito o que vem em nome do Senhor! Hosana nas alturas!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe4_consagracao",
                    title = "Consagração Eucarística",
                    isConsecration = true,
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Tendo amado os seus que estavam no mundo, amou-os até o fim. E, enquanto ceavam, tomou o pão, deu graças, partiu-o e o deu a seus discípulos, dizendo:"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "TOMAI, TODOS, E COMEI: ISTO É O MEU CORPO, QUE SERÁ ENTREGUE POR VÓS."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Do mesmo modo, tomou o cálice com o fruto da videira, deu graças novamente e o deu a seus discípulos, dizendo:"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "TOMAI, TODOS, E BEBEI: ESTE É O CÁLICE DO MEU SANGUE, O SANGUE DA NOVA E ETERNA ALIANÇA, QUE SERÁ DERRAMADO POR VÓS E POR TODOS PARA REMISSÃO DOS PECADOS. FAZEI ISTO EM MEMÓRIA DE MIM.")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe4_aclamacao",
                    title = "Aclamação",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Eis o mistério da fé!"),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Anunciamos, Senhor, a vossa morte e proclamamos a vossa ressurreição. Vinde, Senhor Jesus!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe4_doxologia",
                    title = "Doxologia",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Por Cristo, com Cristo, em Cristo, a vós, Deus Pai todo-poderoso, na unidade do Espírito Santo, toda a honra e toda a glória, agora e por todos os séculos dos séculos."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Amém!")
                    )
                )
            )
        ),

        // ==========================================
        // ORAÇÃO EUCARÍSTICA V (Congresso de Manaus)
        // ==========================================
        EucharisticPrayer(
            id = "oracao_eucaristica_5",
            number = "V",
            title = "Oração Eucarística V",
            subtitle = "Congresso Eucarístico Nacional de Manaus (1975)",
            description = "Aprovada para o Brasil pela Santa Sé, com viva participação e ricas respostas cantadas ou recitadas pela assembleia.",
            tags = listOf("Brasil", "Congresso de Manaus", "Participativa", "Pastoral"),
            sections = listOf(
                EucharisticPrayerSection(
                    id = "oe5_dialogo",
                    title = "Prefácio e Respostas Vivas",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "O Senhor esteja convosco."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Ele está no meio de nós."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Corações ao alto."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "O nosso coração está em Deus."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Demos graças ao Senhor, nosso Deus."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "É nosso dever e nossa salvação."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Senhor, vós que sempre quisestes ficar muito perto de nós, vivendo conosco no Cristo, falando conosco por ele, mandai vosso Espírito Santo, a fim de que as nossas ofertas se mudem no Corpo e no Sangue de nosso Senhor Jesus Cristo."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Mandai vosso Espírito Santo!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe5_consagracao",
                    title = "Consagração",
                    isConsecration = true,
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Na noite em que ia ser entregue, Jesus tomou o pão, benzeu-o, partiu-o e o deu a seus discípulos, dizendo:"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "TOMAI, TODOS, E COMEI: ISTO É O MEU CORPO, QUE SERÁ ENTREGUE POR VÓS."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Meu Senhor e meu Deus!"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Do mesmo modo, ao fim da ceia, ele tomou o cálice em suas mãos, deu graças novamente e o deu a seus discípulos, dizendo:"),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "TOMAI, TODOS, E BEBEI: ESTE É O CÁLICE DO MEU SANGUE, O SANGUE DA NOVA E ETERNA ALIANÇA, QUE SERÁ DERRAMADO POR VÓS E POR TODOS PARA REMISSÃO DOS PECADOS. FAZEI ISTO EM MEMÓRIA DE MIM."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Bendito sejais, Senhor Jesus!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe5_aclamacao",
                    title = "Aclamação da Assembleia",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Tudo isto é mistério da fé!"),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Toda vez que se come deste Pão, toda vez que se bebe deste Vinho, se recorda a paixão de Jesus Cristo e se fica esperando sua volta!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe5_doxologia",
                    title = "Doxologia",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Por Cristo, com Cristo, em Cristo, a vós, Deus Pai todo-poderoso, na unidade do Espírito Santo, toda a honra e toda a glória, agora e por todos os séculos dos séculos."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Amém! Louvor a vós, nosso Deus!")
                    )
                )
            )
        ),

        // ==========================================
        // ORAÇÃO EUCARÍSTICA SOBRE A RECONCILIAÇÃO I
        // ==========================================
        EucharisticPrayer(
            id = "oracao_reconciliacao_1",
            number = "Rec. I",
            title = "Oração Eucarística da Reconciliação I",
            subtitle = "O Caminho da Reconciliação e da Paz",
            description = "Destinada a tempos de penitência, Quaresma e celebrações pela paz e concórdia fraterna.",
            tags = listOf("Reconciliação", "Perdão", "Quaresma", "Paz"),
            sections = listOf(
                EucharisticPrayerSection(
                    id = "oer1_dialogo",
                    title = "Prefácio da Reconciliação",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Nós vos damos graças, Deus Pai todo-poderoso, porque não cessais de nos chamar a uma vida mais plena de amor e de perdão..."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "O vosso amor nos reconcilia convosco!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe_rec1_consagracao",
                    title = "Consagração",
                    isConsecration = true,
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "TOMAI, TODOS, E COMEI: ISTO É O MEU CORPO, QUE SERÁ ENTREGUE POR VÓS."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "TOMAI, TODOS, E BEBEI: ESTE É O CÁLICE DO MEU SANGUE, O SANGUE DA NOVA E ETERNA ALIANÇA...")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe_rec1_doxologia",
                    title = "Doxologia",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Por Cristo, com Cristo, em Cristo..."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Amém!")
                    )
                )
            )
        ),

        // ==========================================
        // ORAÇÃO EUCARÍSTICA SOBRE A RECONCILIAÇÃO II
        // ==========================================
        EucharisticPrayer(
            id = "oracao_reconciliacao_2",
            number = "Rec. II",
            title = "Oração Eucarística da Reconciliação II",
            subtitle = "A Reconciliação com Deus e os Irmãos",
            description = "Focada na reconciliação pelo mistério da Cruz e Ressurreição de Jesus, inspirando o perdão das ofensas e a unidade.",
            tags = listOf("Perdão Mútuo", "Unidade", "Cruz Redentora"),
            sections = listOf(
                EucharisticPrayerSection(
                    id = "oer2_dialogo",
                    title = "Diálogo e Invocação",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Pai santo, nós vos bendizemos por vosso Filho Jesus Cristo, que veio ao mundo para salvar os pecadores e reunir num só corpo os vossos filhos dispersos..."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Glória e louvor a vós, Senhor!")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe_rec2_consagracao",
                    title = "Consagração",
                    isConsecration = true,
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "TOMAI, TODOS, E COMEI: ISTO É O MEU CORPO, QUE SERÁ ENTREGUE POR VÓS."),
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "TOMAI, TODOS, E BEBEI: ESTE É O CÁLICE DO MEU SANGUE...")
                    )
                ),
                EucharisticPrayerSection(
                    id = "oe_rec2_doxologia",
                    title = "Doxologia",
                    dialogue = listOf(
                        LiturgicalDialogueItem(LiturgicalRole.PRESIDENTE, "Por Cristo, com Cristo, em Cristo..."),
                        LiturgicalDialogueItem(LiturgicalRole.ASSEMBLEIA, "Amém!")
                    )
                )
            )
        )
    )

    fun getPrayerById(id: String): EucharisticPrayer? {
        return allPrayers.find { it.id == id }
    }
}
