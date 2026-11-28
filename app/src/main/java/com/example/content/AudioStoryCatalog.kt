package com.example.content

import androidx.compose.ui.graphics.Color
import com.example.model.AudioStoryPage
import com.example.model.AudioStorySpec
import com.example.model.PropVisualKind
import com.example.model.SoundCue
import com.example.model.StoryProp
import com.example.model.StoryWorldId
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnBrown
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnRed
import com.example.ui.theme.LearnTeal
import com.example.ui.theme.LearnYellow

object AudioStoryCatalog {

    private fun prop(
        id: String,
        kind: PropVisualKind,
        primary: Color,
        secondary: Color = Color.White,
        cue: SoundCue = SoundCue.CHIME
    ) = StoryProp(
        id = id,
        visualKind = kind,
        tintColor = primary,
        secondaryColor = secondary,
        label = lt(id, id, id, id, id, id),
        spokenPhrase = lt(id, id, id, id, id, id),
        soundCue = cue
    )

    val stories: List<AudioStorySpec> = listOf(
        // 1. Rainbow Meadow
        AudioStorySpec(
            id = "audio_pipo_rainbow",
            worldId = StoryWorldId.RAINBOW_MEADOW,
            title = lt(
                "Pipo și Fluturele Fără Culori",
                "Pipo and the Shy Butterfly",
                "Pipo et le Papillon Timide",
                "Pipo y la Mariposa Tímida",
                "Pipo und der kleine Falter",
                "Pipo e la Farfalla Timida"
            ),
            synopsis = lt(
                "Cum își recapătă un mic fluture aripile curcubeu prin bunătate.",
                "How a tiny butterfly finds its rainbow wings through kindness.",
                "Comment un papillon retrouve ses jolies couleurs.",
                "Cómo una mariposa recupera sus colores mágicos.",
                "Wie ein Schmetterling seine bunten Flügel findet.",
                "Come una farfallina ritrova i colori con la gentilezza."
            ),
            moralTag = lt("Bunătate", "Kindness", "Gentillesse", "Bondad", "Freundlichkeit", "Gentilezza"),
            durationMinutes = 2,
            coverProp = prop("cov_1", PropVisualKind.BUTTERFLY, LearnPink, LearnYellow),
            pages = listOf(
                AudioStoryPage(
                    text = lt(
                        "Într-o dimineață senină în Poiana Curcubeului, micul cameleon Pipo a auzit un oftat ușor sub o floare de mac.",
                        "One sunny morning in Rainbow Meadow, little Pipo heard a soft sigh beneath a bright red poppy.",
                        "Un matin ensoleillé, le petit Pipo entendit un doux soupir sous un coquelicot rouge.",
                        "Una mañana soleada en la Pradera Arcoíris, Pipo escuchó un suspiro bajo una amapola.",
                        "An einem sonnigen Morgen hörte Pipo ein leises Seufzen unter einer roten Blume.",
                        "Una mattina di sole nel Prato Arcobaleno, il piccolo Pipo sentì un sospiro sotto un papavero."
                    ),
                    prop = prop("p1_flower", PropVisualKind.FLOWER, LearnRed, LearnYellow)
                ),
                AudioStoryPage(
                    text = lt(
                        "Era o buburuză și un fluture alb care își rătăcise culorile după o ploaie scurtă de vară.",
                        "It was a tiny white butterfly who had misplaced its bright spots after a gentle summer shower.",
                        "C'était un petit papillon blanc qui avait perdu ses couleurs après la pluie d'été.",
                        "Era una mariposa blanca que había perdido sus colores tras la lluvia de verano.",
                        "Es war ein weißer Schmetterling, der nach dem Sommerregen seine Farben suchte.",
                        "Era una piccola farfalla bianca che aveva smarrito i suoi colori dopo la pioggia."
                    ),
                    prop = prop("p1_ladybug", PropVisualKind.MEADOW_LADYBUG, LearnRed, LearnYellow)
                ),
                AudioStoryPage(
                    text = lt(
                        "Pipo a luat pensula sa fermecată și a dăruit fluturelui câte o picătură de galben solar, albastru ceresc și roz vesel.",
                        "Pipo gently waved his magic paintbrush and shared drops of sunny yellow, sky blue, and cheerful pink.",
                        "Pipo prit son pinceau magique et offrit au papillon du jaune soleil, du bleu ciel et du rose joyeux.",
                        "Pipo usó su pincel mágico para regalarle gotas de amarillo sol, azul cielo y rosa alegre.",
                        "Pipo nahm seinen Zauberpinsel und schenkte ihm Sonnengelb, Himmelblau und Rosa.",
                        "Pipo prese il suo pennello magico e donò alla farfalla gocce di giallo sole, blu cielo e rosa."
                    ),
                    prop = prop("p1_paint", PropVisualKind.PAINT_SPLASH, LearnPurple, LearnYellow)
                ),
                AudioStoryPage(
                    text = lt(
                        "Împreună au dansat spre cascada curcubeului, iar prietenia lor a luminat întreaga poiană! Noapte bună sau zbor plăcut!",
                        "Together they danced over the meadow blooms, learning that sharing colors makes the whole world brighter.",
                        "Ensemble, ils dansèrent sur la prairie : partager ses couleurs rend le monde plus beau.",
                        "Juntos bailaron sobre las flores, descubriendo que compartir hace el mundo más brillante.",
                        "Gemeinsam tanzten sie über die Wiese, denn Teilen macht die Welt viel bunter!",
                        "Insieme danzarono sui fiori del prato: condividere i colori rende tutto più luminoso!"
                    ),
                    prop = prop("p1_rainbow", PropVisualKind.RAINBOW_ARC, LearnRed, LearnPurple)
                )
            )
        ),

        // 2. Coral Lagoon
        AudioStorySpec(
            id = "audio_otto_pearl",
            worldId = StoryWorldId.CORAL_LAGOON,
            title = lt(
                "Otto și Scoica Cântătoare",
                "Otto and the Singing Shell",
                "Otto et le Coquillage Chantant",
                "Otto y la Concha Cantora",
                "Otto und die singende Muschel",
                "Otto e la Conchiglia Canterina"
            ),
            synopsis = lt(
                "O aventură blândă sub valuri în căutarea cântecului pierdut.",
                "A gentle ocean journey to reunite a musical shell with the reef.",
                "Une douce aventure marine à la recherche d'une mélodie.",
                "Una aventura bajo el mar buscando una canción perdida.",
                "Eine sanfte Reise unter Wasser auf der Suche nach Musik.",
                "Un dolce viaggio sotto le onde alla ricerca di una melodia."
            ),
            moralTag = lt("Curiozitate", "Curiosity", "Curiosité", "Curiosidad", "Neugier", "Curiosità"),
            durationMinutes = 2,
            coverProp = prop("cov_2", PropVisualKind.ANIMAL_OCTOPUS, LearnPurple, LearnPink),
            pages = listOf(
                AudioStoryPage(
                    text = lt(
                        "În adâncurile calme ale Lagunei de Coral, căpitanul Otto număra bulele argintii dimineața.",
                        "Deep in the calm waters of Coral Lagoon, Captain Otto loved counting silvery morning bubbles.",
                        "Dans les eaux calmes du Lagon, le capitaine Otto adorait compter les bulles du matin.",
                        "En las aguas tranquilas de la Laguna, el capitán Otto contaba burbujas plateadas.",
                        "In den ruhigen Fluten der Korallenlagune zählte Kapitän Otto fröhlich die Blasen.",
                        "Nelle acque calme della Laguna, il capitano Otto contava le bollicine argentate."
                    ),
                    prop = prop("p2_bubbles", PropVisualKind.BUBBLE_GROUP, LearnBlue, LearnTeal)
                ),
                AudioStoryPage(
                    text = lt(
                        "Un căluț de mare curios i-a arătat o scoică roz care fredona încetișor un cântec ca o poveste de leagăn.",
                        "A curious seahorse showed him a pink sea shell humming a soft ocean lullaby.",
                        "Un hippocampe curieux lui montra un coquillage rose qui fredonnait une berceuse.",
                        "Un caballito de mar le mostró una concha rosa que tarareaba una dulce canción.",
                        "Ein neugieriges Seepferdchen zeigte ihm eine rosa Muschel, die ein Schlaflied summte.",
                        "Un cavalluccio marino gli mostrò una conchiglia rosa che canticchiava una ninna nanna."
                    ),
                    prop = prop("p2_seahorse", PropVisualKind.SEA_SEAHORSE, LearnYellow, LearnOrange)
                ),
                AudioStoryPage(
                    text = lt(
                        "Otto și micul peștișor clovn au urmat stelele de mare până la castelul de corali unde lipsea tocmai nota lor de aur.",
                        "Otto and a bright clownfish followed friendly starfish to the coral castle missing that exact tune.",
                        "Otto et le poisson-clown suivirent les étoiles de mer jusqu'au château de corail.",
                        "Otto y el pez payaso siguieron las estrellas de mar hasta el castillo de coral.",
                        "Otto und der Clownfisch folgten den Seesternen bis zum fröhlichen Korallenschloss.",
                        "Otto e il pesce pagliaccio seguirono le stelle marine fino al castello di corallo."
                    ),
                    prop = prop("p2_starfish", PropVisualKind.SEA_STARFISH, LearnOrange, LearnRed)
                ),
                AudioStoryPage(
                    text = lt(
                        "Când scoica s-a întors acasă, întreaga lagună a răsunat de bule muzicale și zâmbete fericite!",
                        "When the shell returned home, the whole reef shimmered with happy bubbles and peaceful music.",
                        "Quand le coquillage rentra chez lui, tout le récif chanta joyeusement.",
                        "Al volver a casa, todo el arrecife brilló con burbujas musicales y sonrisas.",
                        "Als die Muschel wieder zu Hause war, funkelte das ganze Riff voller Freude!",
                        "Quando la conchiglia tornò a casa, tutta la barriera brillò di bolle musicali!"
                    ),
                    prop = prop("p2_whale", PropVisualKind.ANIMAL_WHALE, LearnBlue, Color.White)
                )
            )
        ),

        // 3. Enchanted Forest
        AudioStorySpec(
            id = "audio_bruno_acorns",
            worldId = StoryWorldId.ENCHANTED_FOREST,
            title = lt(
                "Bruno și Petrecerea cu Ghinde",
                "Bruno's Woodland Picnic",
                "Le Pique-Nique de Bruno",
                "El Picnic de Bruno",
                "Brunos Waldpicknick",
                "Il Picnic di Bruno"
            ),
            synopsis = lt(
                "O poveste caldă despre prietenia dintre ursuleț, veveriță și arici.",
                "A cozy forest tale about sharing hazelnuts, acorns, and warm hugs.",
                "Une histoire chaleureuse sur le partage entre les amis des bois.",
                "Una historia cálida sobre compartir entre amigos del bosque.",
                "Eine gemütliche Geschichte über Teilen im Zauberwald.",
                "Una dolce storia sull'amicizia tra orsetto, scoiattolo e riccio."
            ),
            moralTag = lt("Prietenie", "Friendship", "Amitié", "Amistad", "Freundschaft", "Amicizia"),
            durationMinutes = 3,
            coverProp = prop("cov_3", PropVisualKind.ANIMAL_BEAR, LearnBrown, LearnOrange),
            pages = listOf(
                AudioStoryPage(
                    text = lt(
                        "Toamna așternuse covoare de frunze aurii în Pădurea Fermecată, iar ursulețul Bruno pregătea o pătură mare de picnic.",
                        "Golden leaves covered the paths of Enchanted Forest as Bruno laid out a big cozy picnic blanket.",
                        "Dans la Forêt Enchantée, Bruno installa une grande couverture de pique-nique.",
                        "En el Bosque Encantado, Bruno preparó una manta grande para un picnic acogedor.",
                        "Bunte Blätter bedeckten den Zauberwald, als Bär Bruno seine Picknickdecke ausbreitete.",
                        "Nel Bosco Incantato, l'orsetto Bruno stese una grande coperta per il picnic."
                    ),
                    prop = prop("p3_mushroom", PropVisualKind.FOREST_MUSHROOM, LearnRed, Color.White)
                ),
                AudioStoryPage(
                    text = lt(
                        "Veverița iute a adus cinci ghinde lucioase, iar ariciul simpatic a rostogolit mere roșii și conuri de brad.",
                        "Quick little Squirrel brought five shiny acorns, while friendly Hedgehog carried fragrant pinecones.",
                        "L'Écureuil apporta cinq glands brillants et le Hérisson roula de jolies pommes de pin.",
                        "La Ardilla trajo cinco bellotas brillantes y el Erizo llevó piñas olorosas.",
                        "Das flinke Eichhörnchen brachte fünf glänzende Eicheln und der liebe Igel Tannenzapfen.",
                        "Lo Scoiattolo portò cinque ghiande lucide e il Riccio rotolò pigne profumate."
                    ),
                    prop = prop("p3_squirrel", PropVisualKind.FOREST_SQUIRREL, LearnBrown, LearnOrange)
                ),
                AudioStoryPage(
                    text = lt(
                        "De sus din stejar, bufnița înțeleaptă a cântat un Hu-Hu blând, chemând și vulpița la masa prieteniei.",
                        "From the high oak branch, wise Owl hooted a gentle tune to invite little Red Fox as well.",
                        "Du haut du chêne, le sage Hibou invita aussi le petit Renard roux à la fête.",
                        "Desde el roble alto, el sabio Búho cantó para invitar también al Zorro.",
                        "Hoch oben rief die schlaue Eule auch den kleinen Fuchs zur fröhlichen Runde.",
                        "Dalla quercia alta, il saggio Gufo chiamò anche il piccolo Volpacchiotto."
                    ),
                    prop = prop("p3_fox", PropVisualKind.FOREST_FOX, LearnOrange, LearnRed)
                ),
                AudioStoryPage(
                    text = lt(
                        "Toți prietenii au râs împreună, simțind că o masă împărțită cu drag este cel mai dulce cadou din pădure.",
                        "Everyone giggled together, knowing a meal shared with friends tastes twice as sweet.",
                        "Tous rirent ensemble, car un repas partagé entre amis est le plus beau trésor.",
                        "Todos rieron juntos, sabiendo que compartir con amigos sabe el doble de dulce.",
                        "Alle lachten zusammen, denn geteilte Freude schmeckt doppelt so gut!",
                        "Tutti risero insieme: condividere con gli amici è il regalo più dolce del bosco."
                    ),
                    prop = prop("p3_hedgehog", PropVisualKind.FOREST_HEDGEHOG, LearnBrown, LearnYellow)
                )
            )
        ),

        // 4. Cloud Kingdom
        AudioStorySpec(
            id = "audio_noriko_kite",
            worldId = StoryWorldId.CLOUD_KINGDOM,
            title = lt(
                "Noriko și Zmeul Somnoros",
                "Noriko and the Dreamy Kite",
                "Noriko et le Cerf-Volant Rêveur",
                "Noriko y la Cometa Soñadora",
                "Noriko und der Traumdrachen",
                "Noriko e l'Aquilone Sognatore"
            ),
            synopsis = lt(
                "O călătorie liniștită printre nori pufoși înainte de somn.",
                "A soothing sky ride through cotton clouds as evening stars wake up.",
                "Un doux voyage parmi les nuages quand les étoiles s'éveillent.",
                "Un viaje tranquilo por las nubes cuando despiertan las estrellas.",
                "Eine ruhige Reise durch weiche Wolken bis zur Schlafenszeit.",
                "Un viaggio sereno tra nuvole soffici mentre si svegliano le stelle."
            ),
            moralTag = lt("Liniște", "Calm", "Calme", "Calma", "Ruhe", "Calma"),
            durationMinutes = 3,
            coverProp = prop("cov_4", PropVisualKind.SKY_KITE, LearnPink, LearnBlue),
            pages = listOf(
                AudioStoryPage(
                    text = lt(
                        "Deasupra munților albaștri, Noriko a ridicat un zmeu roz cu panglici aurii ca să prindă adierea serii.",
                        "High above the blue hills, Noriko launched a pink kite with golden ribbons to greet the evening breeze.",
                        "Au-dessus des nuages, Noriko lança un cerf-volant rose aux rubans dorés.",
                        "Sobre las colinas azules, Noriko lanzó una cometa rosa con lazos dorados.",
                        "Hoch über den Wolken ließ Noriko einen rosa Drachen mit goldenen Bändern steigen.",
                        "Sopra le colline blu, Noriko lanciò un aquilone rosa dai nastri dorati."
                    ),
                    prop = prop("p4_balloon", PropVisualKind.SKY_HOT_AIR_BALLOON, LearnRed, LearnYellow)
                ),
                AudioStoryPage(
                    text = lt(
                        "Un nor pufos i-a împrumutat o pernă albă de nea, iar vântul a șoptit blând: e timpul să încetinim pasul.",
                        "A fluffy cloud offered a soft snowy pillow while the wind whispered: time to slow down gently.",
                        "Un nuage doux offrit un oreiller de coton et murmura : il est temps de se reposer.",
                        "Una nube suave ofreció una almohada y susurró: es hora de descansar.",
                        "Eine flauschige Wolke bot ein Kissen an und flüsterte: Zeit zum Ausruhen.",
                        "Una nuvola soffice offrì un cuscino e sussurrò: è ora di riposare dolcemente."
                    ),
                    prop = prop("p4_cloud", PropVisualKind.CLOUD_BIG, LearnBlue, Color.White)
                ),
                AudioStoryPage(
                    text = lt(
                        "Noriko și-a periat dințișorii cu periuța turcoaz, a pus cartea cu poze pe noptieră și a zâmbit spre cer.",
                        "Noriko brushed her teeth, tucked her favorite picture book beside the bed, and smiled at the sky.",
                        "Noriko se brossa les dents, posa son livre d'images et sourit aux nuages.",
                        "Noriko se cepilló los dientes, guardó su libro favorito y sonrió al cielo.",
                        "Noriko putzte die Zähne, legte ihr Bilderbuch bereit und lächelte in den Himmel.",
                        "Noriko si lavò i dentini, sistemò il libro delle fiabe e sorrise al cielo."
                    ),
                    prop = prop("p4_book", PropVisualKind.ROUTINE_BOOK, LearnOrange, LearnYellow)
                ),
                AudioStoryPage(
                    text = lt(
                        "Luna aurie a aprins un felinar blând, iar toți norișorii au închis ochii cu un zâmbet senin. Somn ușor!",
                        "The golden moon lit a warm lantern, and every cloud closed its eyes peacefully. Sweet dreams!",
                        "La lune d'or alluma sa lanterne et tous les nuages s'endormirent. Doux rêves !",
                        "La luna dorada encendió su farol y todas las nubes cerraron sus ojos en paz.",
                        "Der goldene Mond zündete seine Laterne an und alle Wolken träumten süß.",
                        "La luna d'oro accese la sua lanterna e tutte le nuvole si addormentarono felici."
                    ),
                    prop = prop("p4_moon", PropVisualKind.MOON_NIGHT, LearnPurple, LearnYellow)
                )
            )
        ),

        // 5. Star Galaxy
        AudioStorySpec(
            id = "audio_nova_comet",
            worldId = StoryWorldId.STAR_GALAXY,
            title = lt(
                "Nova și Cometa Încurcată",
                "Nova and the Lost Little Comet",
                "Nova et la Petite Comète",
                "Nova y el Cometa Perdido",
                "Nova und der kleine Komet",
                "Nova e la Piccola Cometa"
            ),
            synopsis = lt(
                "O călătorie printre stele pentru a ajuta o cometă să-și găsească familia.",
                "A gentle space adventure helping a tiny comet find its shining constellation.",
                "Un voyage spatial pour aider une comète à retrouver sa famille.",
                "Un viaje espacial para ayudar a un cometa a volver a su constelación.",
                "Eine Sternenreise, um einem Kometen zurück zu den Sternen zu helfen.",
                "Un viaggio tra le stelle per aiutare una piccola cometa."
            ),
            moralTag = lt("Curaj", "Courage", "Courage", "Valentía", "Mut", "Coraggio"),
            durationMinutes = 3,
            coverProp = prop("cov_5", PropVisualKind.ROCKET, LearnRed, LearnYellow),
            pages = listOf(
                AudioStoryPage(
                    text = lt(
                        "Prin telescopul mov din observator, micul astronaut Nova a zărit o cometă mititică făcând piruete stinghere.",
                        "Through her purple telescope, little astronaut Nova spotted a tiny comet spinning all alone.",
                        "À travers son télescope violet, Nova aperçut une petite comète toute seule.",
                        "Por su telescopio morado, la astronauta Nova vio un pequeño cometa solito.",
                        "Durch ihr lila Teleskop entdeckte Astronautin Nova einen kleinen einsamen Kometen.",
                        "Dal suo telescopio viola, la piccola Nova vide una cometa solitaria fare capriole."
                    ),
                    prop = prop("p5_telescope", PropVisualKind.SPACE_TELESCOPE, LearnPurple, LearnYellow)
                ),
                AudioStoryPage(
                    text = lt(
                        "Nova și-a pus casca albastră, a pornit racheta roșie și a zburat ușor pe lângă inelele strălucitoare ale lui Saturn.",
                        "Nova put on her blue helmet, hopped in her red rocket, and glided past Saturn's glowing rings.",
                        "Nova mit son casque bleu, monta dans sa fusée rouge et passa près de Saturne.",
                        "Nova se puso su casco azul y viajó en su cohete rojo junto a Saturno.",
                        "Nova setzte ihren Helm auf und flog mit der Rakete sanft an Saturn vorbei.",
                        "Nova mise il casco blu e volò col razzo rosso oltre gli anelli di Saturno."
                    ),
                    prop = prop("p5_saturn", PropVisualKind.PLANET_SATURN, LearnOrange, LearnYellow)
                ),
                AudioStoryPage(
                    text = lt(
                        "Un extraterestru vesel din farfuria OZN le-a făcut cu mâna și le-a arătat harta stelelor unite.",
                        "A cheerful alien buddy in a glowing saucer waved hello and pointed toward the star map.",
                        "Un gentil petit alien dans sa soucoupe leur montra la carte des étoiles.",
                        "Un simpático extraterrestre saludó y les mostró el mapa de estrellas.",
                        "Ein lieber Alien-Freund winkte fröhlich und zeigte auf die Sternenkarte.",
                        "Un simpatico alieno sull'UFO li salutò e mostrò la mappa delle costellazioni."
                    ),
                    prop = prop("p5_alien", PropVisualKind.ALIEN_FRIEND, LearnGreen, LearnYellow)
                ),
                AudioStoryPage(
                    text = lt(
                        "Curând cometa și-a regăsit surorile în constelația mare, iar spațiul a scânteiat de bucurie!",
                        "Soon the little comet rejoined its sparkling family, lighting up the galaxy with joyful trails!",
                        "Bientôt, la comète retrouva sa famille en faisant briller toute la galaxie !",
                        "¡Pronto el cometa volvió con su familia, iluminando toda la galaxia!",
                        "Bald fand der Komet seine Sternenfamilie wieder und alles funkelte hell!",
                        "Presto la cometa ritrovò la sua famiglia illuminando tutta la galassia!"
                    ),
                    prop = prop("p5_constellation", PropVisualKind.SPACE_CONSTELLATION, LearnYellow, LearnPurple)
                )
            )
        ),

        // 6. Dino Valley
        AudioStorySpec(
            id = "audio_rex_nest",
            worldId = StoryWorldId.DINO_VALLEY,
            title = lt(
                "Rex și Oul Întârziat",
                "Rex and the Whispering Egg",
                "Rex et l'Œuf Mystérieux",
                "Rex y el Huevo Dormilón",
                "Rex und das Schlaf-Ei",
                "Rex e l'Uovo Addormentato"
            ),
            synopsis = lt(
                "Răbdarea îl ajută pe Rex să întâmpine un pui de triceratops.",
                "Patience helps Rex welcome a playful baby triceratops.",
                "La patience aide Rex à accueillir un bébé tricératops.",
                "La paciencia ayuda a Rex a conocer a un bebé triceratops.",
                "Geduld hilft Rex, ein süßes Dino-Baby zu begrüßen.",
                "La pazienza aiuta Rex ad accogliere un cucciolo di triceratopo."
            ),
            moralTag = lt("Răbdare", "Patience", "Patience", "Paciencia", "Geduld", "Pazienza"),
            durationMinutes = 2,
            coverProp = prop("cov_6", PropVisualKind.DINO_TREX, LearnGreen, LearnYellow),
            pages = listOf(
                AudioStoryPage(
                    text = lt(
                        "În Valea Dinozaurilor, sub ferigile uriașe, puiul Rex veghea cu grijă asupra unui ou cu buline aurii.",
                        "Beneath tall prehistoric ferns, little Rex gently watched over a speckled golden egg.",
                        "Sous les grandes fougères, le petit Rex veillait doucement sur un œuf doré.",
                        "Bajo los helechos altos, el pequeño Rex cuidaba un huevo con motas doradas.",
                        "Unter großen Farnen passte der kleine Rex liebevoll auf ein goldenes Ei auf.",
                        "Sotto le grandi felci, il piccolo Rex vegliava con cura su un uovo dorato."
                    ),
                    prop = prop("p6_egg", PropVisualKind.DINO_EGG, LearnYellow, LearnOrange)
                ),
                AudioStoryPage(
                    text = lt(
                        "Uriașul gât-lung a adus frunze proaspete de palmier pentru ca prietenii să aibă umbră răcoroasă.",
                        "Tall Longneck carried fresh palm leaves to shade the cozy nest from the warm afternoon sun.",
                        "Le grand Diplodocus apporta des feuilles de palmier pour garder le nid au frais.",
                        "El Cuello Largo trajo hojas de palmera para dar sombra fresca al nido.",
                        "Der liebe Langhals brachte frische Palmblätter für angenehmen Schatten.",
                        "Il dolce Diplodoco portò foglie di palma per tenere il nido all'ombra."
                    ),
                    prop = prop("p6_longneck", PropVisualKind.DINO_LONGNECK, LearnTeal, LearnGreen)
                ),
                AudioStoryPage(
                    text = lt(
                        "Toc-toc! Deodată coaja a crăpat ușor și a ieșit un pui drăgălaș de triceratops cu trei cornițe mici.",
                        "Tap-tap! Suddenly the shell wobbled open and out popped a cheerful baby triceratops!",
                        "Toc-toc ! Soudain la coquille s'ouvrit pour révéler un adorable bébé tricératops !",
                        "¡Toc-toc! ¡De pronto el cascarón se abrió y nació un tierno triceratops!",
                        "Klopf-klopf! Plötzlich öffnete sich die Schale und ein süßer Triceratops schlüpfte!",
                        "Toc-toc! All'improvviso il guscio si aprì ed uscì un dolce cucciolo di triceratopo!"
                    ),
                    prop = prop("p6_tri", PropVisualKind.DINO_TRICERATOPS, LearnBlue, LearnYellow)
                ),
                AudioStoryPage(
                    text = lt(
                        "Chiar și vulcanul vesel a trimis confeti de lumină pe cer pentru noul prieten din vale!",
                        "Even the friendly volcano puffed colorful sky sparkles to welcome the newest valley friend!",
                        "Même le volcan joyeux lança des étincelles colorées pour fêter son arrivée !",
                        "¡Hasta el volcán feliz lanzó chispas de colores para celebrar su llegada!",
                        "Sogar der fröhliche Vulkan sprühte bunte Funken für den neuen Freund!",
                        "Perfino il vulcano allegro mandò scintille colorate per festeggiare il nuovo amico!"
                    ),
                    prop = prop("p6_volcano", PropVisualKind.VOLCANO_HAPPY, LearnBrown, LearnOrange)
                )
            )
        ),

        // 7. Music Town
        AudioStorySpec(
            id = "audio_maestro_train",
            worldId = StoryWorldId.MUSIC_TOWN,
            title = lt(
                "Trenulețul Care Cânta Din Clopoțel",
                "The Singing Choo-Choo Parade",
                "Le Petit Train Qui Chantait",
                "El Tren Que Cantaba Feliz",
                "Der singende Musikzug",
                "Il Trenino Che Cantava"
            ),
            synopsis = lt(
                "Cum se adună instrumentele din orășel pentru marele concert de seară.",
                "How every instrument in Music Town joins a joyful evening parade.",
                "Comment tous les instruments forment une grande fanfare.",
                "Cómo todos los instrumentos se unen al desfile musical.",
                "Wie alle Instrumente gemeinsam ein großes Konzert spielen.",
                "Come tutti gli strumenti si uniscono alla grande parata."
            ),
            moralTag = lt("Cooperare", "Teamwork", "Esprit d'équipe", "Trabajo en equipo", "Zusammenhalt", "Collaborazione"),
            durationMinutes = 3,
            coverProp = prop("cov_7", PropVisualKind.TRAIN_CHOO, LearnBlue, LearnRed),
            pages = listOf(
                AudioStoryPage(
                    text = lt(
                        "În Orășelul Muzical, fiecare stradă suna ca un cântec, dar trenulețul albastru își pierduse ritmul vesel.",
                        "In Music Town every street hummed a song, yet the little blue train felt too quiet today.",
                        "À Ville Musicale, chaque rue chantait, mais le petit train bleu était tout silencieux.",
                        "En Ciudad Musical cada calle cantaba, pero el tren azul había perdido su ritmo.",
                        "In Musikstadt klang jede Straße fröhlich, doch der kleine Zug war heute ganz still.",
                        "Nella Città della Musica ogni via suonava, ma il trenino blu era rimasto silenzioso."
                    ),
                    prop = prop("p7_train", PropVisualKind.TRAIN_CHOO, LearnBlue, LearnRed)
                ),
                AudioStoryPage(
                    text = lt(
                        "Maestro i-a dat o tobă roșie care făcea Bum-Bum și un xilofon cu plăcuțe în culorile curcubeului.",
                        "Maestro invited a red Drum going Boom-Boom and a rainbow Xylophone to ride in the first wagon.",
                        "Maestro invita le Tambour rouge et un Xylophone arc-en-ciel dans le premier wagon.",
                        "Maestro invitó al Tambor rojo y al Xilófono arcoíris a subir al primer vagón.",
                        "Maestro lud die rote Trommel und ein buntes Xylophon in den ersten Waggon ein.",
                        "Maestro invitò il Tamburo rosso e uno Xilofono arcobaleno sul primo vagone."
                    ),
                    prop = prop("p7_xylo", PropVisualKind.XYLOPHONE, LearnPurple, LearnPink)
                ),
                AudioStoryPage(
                    text = lt(
                        "Chitara portocalie și clopoțelul auriu au urcat și ele, umplând piața de acorduri vesele.",
                        "Bright Guitar and Golden Bell climbed aboard too, filling the sunny plaza with dancing notes.",
                        "La Guitare et la Clochette dorée montèrent aussi pour jouer sur la grand-place.",
                        "La Guitarra y la Campanita dorada también subieron llenando la plaza de música.",
                        "Die fröhliche Gitarre und das goldene Glöckchen stiegen ein und musizierten mit.",
                        "Anche la Chitarra allegra e la Campanella d'oro salirono riempiendo la piazza di note."
                    ),
                    prop = prop("p7_guitar", PropVisualKind.GUITAR, LearnOrange, LearnBrown)
                ),
                AudioStoryPage(
                    text = lt(
                        "Cu toții împreună au cântat cel mai frumos concert! Când lucrăm împreună, melodia devine magie.",
                        "Together they played the happiest town concert ever! Teamwork turns simple notes into magic.",
                        "Ensemble ils jouèrent le plus beau concert ! L'équipe rend la musique magique.",
                        "¡Juntos tocaron el mejor concierto! En equipo la música se vuelve magia.",
                        "Zusammen spielten sie das schönste Konzert! Im Team wird Musik zu Magie.",
                        "Insieme suonarono il concerto più bello! Collaborare trasforma le note in magia."
                    ),
                    prop = prop("p7_piano", PropVisualKind.MUSIC_PIANO, LearnBlue, LearnTeal)
                )
            )
        ),

        // 8. Sweet Bakery
        AudioStorySpec(
            id = "audio_pippin_cake",
            worldId = StoryWorldId.SWEET_BAKERY,
            title = lt(
                "Pippin și Tortul Surpriză",
                "Pippin's Kindness Cupcakes",
                "Les Cupcakes de Pippin",
                "Los Cupcakes de Pippin",
                "Pippins Freundschafts-Cupcakes",
                "I Cupcake di Pippin"
            ),
            synopsis = lt(
                "Un desert făcut cu zâmbete și fructe proaspete pentru toți vecinii.",
                "Baking warm cupcakes & fruit tarts to surprise friendly neighbors.",
                "Préparer de doux gâteaux à offrir à tous les voisins.",
                "Hornear pastelitos con fruta fresca para sorprender a los vecinos.",
                "Süße Cupcakes und Obsttörtchen backen für alle Nachbarn.",
                "Sfornare cupcake caldi e crostate alla frutta per tutti gli amici."
            ),
            moralTag = lt("Generozitate", "Sharing", "Partage", "Generosidad", "Teilen", "Generosità"),
            durationMinutes = 2,
            coverProp = prop("cov_8", PropVisualKind.CUPCAKE, LearnPink, LearnYellow),
            pages = listOf(
                AudioStoryPage(
                    text = lt(
                        "Dis-de-dimineață, în Cofetăria Magică mirosea a gofre calde cu miere și cornulețe cu unt.",
                        "Early in the morning, Sweet Bakery smelled deliciously of warm honey waffles and croissants.",
                        "Tôt le matin, la Pâtisserie sentait bon les gaufres dorées et les croissants chauds.",
                        "Muy temprano, la Pastelería olía delicioso a gofres con miel y cruasanes.",
                        "Früh am Morgen duftete die Zauberbäckerei nach warmen Waffeln und Hörnchen.",
                        "Di buon mattino, la Pasticceria Magica profumava di waffle caldi e cornetti."
                    ),
                    prop = prop("p8_croissant", PropVisualKind.BAKERY_CROISSANT, LearnOrange, LearnYellow)
                ),
                AudioStoryPage(
                    text = lt(
                        "Pippin a ales mere crocante, banane dulci și afine zemoase ca să decoreze cele mai frumoase brioșe.",
                        "Pippin picked crisp apples, sweet bananas, and juicy berries to decorate cheerful cupcakes.",
                        "Pippin choisit des pommes croquantes et des myrtilles pour décorer ses cupcakes.",
                        "Pippin eligió manzanas, plátanos dulces y arándanos para decorar las magdalenas.",
                        "Pippin wählte knackige Äpfel, Bananen und Blaubeeren für fröhliche Cupcakes.",
                        "Pippin scelse mele croccanti, banane dolci e mirtilli per decorare i cupcake."
                    ),
                    prop = prop("p8_berry", PropVisualKind.FRUIT_BERRY, LearnBlue, LearnPurple)
                ),
                AudioStoryPage(
                    text = lt(
                        "A așezat pe fiecare platou câte un covrig cald și o gogoașă cu bombonele colorate.",
                        "He added a warm crispy pretzel and a sprinkle donut onto each colorful gift tray.",
                        "Il ajouta un bretzel chaud et un beignet sucré sur chaque joli plateau.",
                        "Puso un pretzel tibio y una rosquilla con chispas en cada bandeja de regalo.",
                        "Er legte eine warme Brezel und einen bunten Donut auf jedes Geschenktablett.",
                        "Aggiunse un brezel caldo e una ciambella colorata su ogni vassoio regalo."
                    ),
                    prop = prop("p8_donut", PropVisualKind.DONUT, LearnPink, LearnYellow)
                ),
                AudioStoryPage(
                    text = lt(
                        "Când vecinii au deschis ușile și au primit darurile dulci, bucuria s-a dublat în tot orășelul!",
                        "When neighbors opened their doors to sweet surprises, joy doubled across the whole town!",
                        "Quand les voisins ouvrirent leur porte, la joie se multiplia dans toute la ville !",
                        "¡Al recibir las sorpresas dulces, la alegría se multiplicó en toda la ciudad!",
                        "Als die Nachbarn die süßen Überraschungen sahen, strahlte die ganze Stadt vor Freude!",
                        "Quando gli amici aprirono le porte ai dolcetti, la gioia raddoppiò ovunque!"
                    ),
                    prop = prop("p8_cake", PropVisualKind.BIRTHDAY_CAKE, LearnPink, LearnYellow)
                )
            )
        ),

        // 9. Bedtime Bonus 1
        AudioStorySpec(
            id = "audio_bedtime_moon_lullaby",
            worldId = StoryWorldId.CLOUD_KINGDOM,
            title = lt(
                "Cântecul de Noapte Bună al Lunii",
                "Moonlight Lullaby Blanket",
                "La Berceuse de la Lune",
                "La Canción de la Luna",
                "Das Schlaflied des Mondes",
                "La Ninna Nanna della Luna"
            ),
            synopsis = lt(
                "O poveste calmă de adormit, unde fiecare norișor își găsește steaua.",
                "A peaceful bedtime story as every little cloud finds its gentle star.",
                "Une histoire calme du soir où chaque nuage trouve son étoile.",
                "Un cuento tranquilo para dormir mientras cada nube abraza su estrella.",
                "Eine ruhige Gutenachtgeschichte für alle müden kleinen Wolken.",
                "Una dolce storia della buonanotte tra nuvolette e stelle."
            ),
            moralTag = lt("Somn Ușor", "Bedtime", "Dodo", "Dormir", "Schlafenszeit", "Buonanotte"),
            durationMinutes = 2,
            coverProp = prop("cov_9", PropVisualKind.MOOD_SLEEPY, LearnPurple, LearnBlue),
            pages = listOf(
                AudioStoryPage(
                    text = lt(
                        "Soarele portocaliu a căscat lung și s-a ascuns lin după dealurile pufoase ale regatului.",
                        "The orange sun gave a soft yawn and tucked itself behind the fluffy hills.",
                        "Le soleil orange bâilla doucement et s'endormit derrière les collines.",
                        "El sol naranja bostezó suavemente y se escondió tras las colinas.",
                        "Die orange Sonne gähnte leise und kuschelte sich hinter die weichen Hügel.",
                        "Il sole arancione fece un lungo sbadiglio e si nascose dietro le colline."
                    ),
                    prop = prop("p9_sun", PropVisualKind.SUN_DAY, LearnYellow, LearnOrange)
                ),
                AudioStoryPage(
                    text = lt(
                        "Picăturile de rouă au stins felinarele florilor, iar fulgii moi de bumbac au pregătit păturicile.",
                        "Gentle raindrops dimmed the flower lanterns while fluffy flakes fluffed the bedtime blankets.",
                        "Les gouttes de rosée éteignirent les fleurs pendant que les nuages préparaient les lits.",
                        "Las gotitas de rocío apagaron las luces mientras los copos preparaban las mantas.",
                        "Sanfte Tropfen machten das Licht aus und weiche Flocken schüttelten die Kissen auf.",
                        "Le goccioline spensero le lanterne mentre soffici fiocchi preparavano le coperte."
                    ),
                    prop = prop("p9_flake", PropVisualKind.SNOWFLAKE, LearnTeal, Color.White)
                ),
                AudioStoryPage(
                    text = lt(
                        "Norișorul mic s-a cuibărit lângă norișorul mare, ascultând șoaptele liniștite ale vântului de seară.",
                        "Little cloud curled up close to big cloud, listening to the quiet whisper of the night breeze.",
                        "Le petit nuage se blottit contre le gros nuage en écoutant le vent du soir.",
                        "La nube pequeña se acurrucó junto a la grande escuchando la brisa nocturna.",
                        "Das kleine Wölkchen kuschelte sich an die große Wolke und lauschte dem Abendwind.",
                        "La nuvoletta piccola si strinse alla nuvola grande ascoltando la brezza della sera."
                    ),
                    prop = prop("p9_csmall", PropVisualKind.CLOUD_SMALL, LearnBlue, Color.White)
                ),
                AudioStoryPage(
                    text = lt(
                        "Luna zâmbitoare veghează somnul tuturor copiilor cuminți. Închide ochișorii încet și visează frumos!",
                        "The smiling moon watches over every sleepy child. Close your eyes gently and dream sweetly!",
                        "La lune veille sur les beaux rêves de tous les enfants. Dors bien !",
                        "La luna sonriente cuida tus sueños. ¡Cierra los ojos y sueña bonito!",
                        "Der lächelnde Mond bewacht deine Träume. Schließ die Augen und schlaf schön!",
                        "La luna sorridente veglia sui tuoi sogni. Chiudi gli occhi e dormi sereno!"
                    ),
                    prop = prop("p9_sleepy", PropVisualKind.MOOD_SLEEPY, LearnPurple, LearnBlue)
                )
            )
        ),

        // 10. Bedtime Bonus 2
        AudioStorySpec(
            id = "audio_meadow_windmill_wish",
            worldId = StoryWorldId.RAINBOW_MEADOW,
            title = lt(
                "Moara de Vânt și Floarea-Soarelui",
                "The Windmill and the Golden Sunflower",
                "Le Moulin et le Tournesol Doré",
                "El Molino y el Girasol Dorado",
                "Die Windmühle und die Sonnenblume",
                "Il Mulino e il Girasole d'Oro"
            ),
            synopsis = lt(
                "O poveste blândă despre cum ne ajutăm unii pe alții în fiecare zi.",
                "A heartwarming story about helping friends turn wind into happy songs.",
                "Une tendre histoire sur l'entraide au cœur de la prairie.",
                "Una tierna historia sobre ayudarse cada día en la pradera.",
                "Eine herzerwärmende Geschichte über gegenseitige Hilfe auf der Wiese.",
                "Una tenera storia su come aiutarsi ogni giorno nel prato."
            ),
            moralTag = lt("Ajutor", "Helping", "Entraide", "Ayuda", "Hilfe", "Aiuto"),
            durationMinutes = 2,
            coverProp = prop("cov_10", PropVisualKind.MEADOW_WINDMILL, LearnTeal, LearnOrange),
            pages = listOf(
                AudioStoryPage(
                    text = lt(
                        "La marginea Poienii Curcubeului stătea o moară de vânt veselă cu aripi portocalii și turcoaz.",
                        "At the edge of Rainbow Meadow stood a cheerful windmill with bright teal and orange sails.",
                        "Au bord de la prairie se dressait un joli moulin aux ailes turquoise et orange.",
                        "En el borde de la pradera había un alegre molino con aspas turquesas y naranjas.",
                        "Am Rand der Regenbogenwiese stand eine bunte Windmühle mit fröhlichen Flügeln.",
                        "Ai margini del Prato Arcobaleno sorgeva un allegro mulino dalle pale colorate."
                    ),
                    prop = prop("p10_windmill", PropVisualKind.MEADOW_WINDMILL, LearnTeal, LearnOrange)
                ),
                AudioStoryPage(
                    text = lt(
                        "Într-o zi fără vânt, floarea-soarelui și micul balon verde și-au unit forțele să facă o adiere jucăușă.",
                        "On a calm windless day, tall Sunflower and a green balloon teamed up to make a playful breeze.",
                        "Par un jour sans vent, le Tournesol et un ballon vert créèrent une douce brise.",
                        "Un día sin viento, el Girasol y un globo verde crearon juntos una brisa suave.",
                        "An einem windstillen Tag zauberten die Sonnenblume und ein Ballon eine leichte Brise.",
                        "In un giorno senza vento, il Girasole e un palloncino verde crearono una dolce brezza."
                    ),
                    prop = prop("p10_sunflower", PropVisualKind.MEADOW_SUNFLOWER, LearnYellow, LearnBrown)
                ),
                AudioStoryPage(
                    text = lt(
                        "Moara a început să se învârtă lin, împrăștiind sclipici de culori peste toate creioanele lui Pipo.",
                        "The windmill began spinning smoothly, sprinkling shimmering sparkles over Pipo's color crayons.",
                        "Le moulin se mit à tourner en répandant des paillettes sur les crayons de Pipo.",
                        "El molino empezó a girar suavemente, esparciendo chispas sobre los lápices de Pipo.",
                        "Die Mühle drehte sich sanft und streute Glitzer über Pipos Buntstifte.",
                        "Il mulino riprese a girare dolcemente spargendo scintille sui pastelli di Pipo."
                    ),
                    prop = prop("p10_crayon", PropVisualKind.CRAYON, LearnOrange, LearnYellow)
                ),
                AudioStoryPage(
                    text = lt(
                        "Așa au învățat toți că un gest mic de ajutor face orice zi să se învârtă cu zâmbete!",
                        "And so everyone learned that one small helping hand keeps every day spinning with smiles!",
                        "Tous comprirent qu'un petit coup de pouce fait tourner la journée dans la joie !",
                        "¡Así aprendieron que una pequeña ayuda hace girar el día con sonrisas!",
                        "So lernten alle, dass eine kleine Hilfe jeden Tag zum Strahlen bringt!",
                        "Così tutti capirono che un piccolo aiuto fa girare la giornata con un sorriso!"
                    ),
                    prop = prop("p10_balloon", PropVisualKind.BALLOON, LearnGreen, LearnYellow)
                )
            )
        ),

        // 11. Sunny Farm Story
        AudioStorySpec(
            id = "audio_bella_harvest",
            worldId = StoryWorldId.SUNNY_FARM,
            title = lt(
                "Dimineața Veselă la Ferma Bellei",
                "Sunny Morning at Bella's Barn",
                "Matin Joyeux à la Ferme de Bella",
                "Mañana Alegre en la Granja de Bella",
                "Sonniger Morgen auf Bellas Hof",
                "Mattina Allegra alla Fattoria di Bella"
            ),
            synopsis = lt(
                "Cum muncesc împreună animalele fermei ca să adune recolta de aur!",
                "How farmyard friends work together to bring in the golden harvest!",
                "Comment les amis de la ferme s'entraident pour la récolte d'or !",
                "¡Cómo los amigos de la granja recogen juntos la cosecha dorada!",
                "Wie die Hoftiere gemeinsam die goldene Ernte einbringen!",
                "Come gli amici della fattoria raccolgono insieme i frutti dorati!"
            ),
            moralTag = lt("Hărnicie", "Teamwork", "Entraide", "Trabajo en equipo", "Teamarbeit", "Squadra"),
            durationMinutes = 2,
            coverProp = prop("cov_11", PropVisualKind.FARM_BARN, LearnRed, LearnBrown),
            pages = listOf(
                AudioStoryPage(
                    text = lt(
                        "Cucuriguuu! Cocoșul portocaliu a trezit întreaga fermă odată cu primele raze calde de soare.",
                        "Cock-a-doodle-doo! The bright orange rooster woke up the whole farm at sunrise.",
                        "Cocorico ! Le coq orange réveilla toute la ferme dès le lever du soleil.",
                        "¡Quiquiriquí! El gallo naranja despertó a toda la granja al amanecer.",
                        "Kikeriki! Der bunte Hahn weckte den ganzen Bauernhof im Morgenrot.",
                        "Chicchirichì! Il gallo arancione svegliò tutta la fattoria all'alba."
                    ),
                    prop = prop("p11_rooster", PropVisualKind.FARM_ROOSTER, LearnOrange, LearnRed, SoundCue.ANIMAL_ROOSTER)
                ),
                AudioStoryPage(
                    text = lt(
                        "Tractorul verde a pornit pufăind spre grădină, iar purcelușul a găsit morcovi crocanți și porumb dulce.",
                        "The green tractor chugged happily to the garden while Piglet gathered crunchy carrots and corn.",
                        "Le tracteur vert partit au jardin pendant que le cochon cueillait carottes et maïs.",
                        "El tractor verde fue al huerto mientras el cerdito recogía zanahorias y maíz.",
                        "Der grüne Traktor fuhr los und das Ferkel sammelte knackige Karotten und Mais.",
                        "Il trattore verde partì verso l'orto mentre il maialino raccoglieva carote e mais."
                    ),
                    prop = prop("p11_tractor", PropVisualKind.FARM_TRACTOR, LearnGreen, LearnYellow, SoundCue.TRACTOR_CHUG)
                ),
                AudioStoryPage(
                    text = lt(
                        "Văcuța Bella a pregătit ulcioare pline cu lapte proaspăt pentru micul dejun al tuturor puișorilor.",
                        "Bella the cow filled tall jugs with warm fresh milk for all the hungry little chicks.",
                        "Bella la vache prépara du lait tout frais pour le petit-déjeuner des poussins.",
                        "Bella la vaca preparó jarras de leche fresca para todos los pollitos.",
                        "Kuh Bella füllte frische Milch für das Frühstück der kleinen Küken ein.",
                        "La mucca Bella preparò brocche di latte fresco per tutti i pulcini."
                    ),
                    prop = prop("p11_milk", PropVisualKind.FARM_MILK_JUG, LearnBlue, LearnTeal, SoundCue.WATER_SPLASH)
                ),
                AudioStoryPage(
                    text = lt(
                        "Lângă hambarul roșu, pe baloții moi de fân, toți prietenii au sărbătorit cu zâmbete și cântece!",
                        "Beside the red barn on soft golden hay bales, every friend celebrated with happy songs!",
                        "Près de la grange rouge, sur le foin doré, tous fêtèrent la récolte en chantant !",
                        "Junto al granero rojo, sobre el heno dorado, ¡todos celebraron con canciones!",
                        "Neben der roten Scheune feierten alle Freunde fröhlich auf weichen Heuballen!",
                        "Accanto al fienile rosso, sul fieno dorato, tutti festeggiarono cantando!"
                    ),
                    prop = prop("p11_chick", PropVisualKind.FARM_CHICK, LearnYellow, LearnOrange, SoundCue.BIRD_CHIRP)
                )
            )
        ),

        // 12. Arctic Ice Story
        AudioStorySpec(
            id = "audio_pip_aurora",
            worldId = StoryWorldId.ARCTIC_ICE,
            title = lt(
                "Pip și Noaptea Aurorei Boreale",
                "Pip and the Dancing Aurora Night",
                "Pip et la Nuit des Aurores",
                "Pip y la Noche de la Aurora",
                "Pip und das Tanzende Polarlicht",
                "Pip e la Notte dell'Aurora"
            ),
            synopsis = lt(
                "O aventură sclipitoare sub cerul verde-violet al Nordului Înzăpezit!",
                "A sparkling adventure beneath the glowing green and violet northern sky!",
                "Une aventure scintillante sous les lumières dansantes du Grand Nord !",
                "¡Una brillante aventura bajo las luces mágicas del Norte helado!",
                "Ein glitzerndes Abenteuer unter dem leuchtenden Himmel des Nordens!",
                "Una scintillante avventura sotto le luci danzanti del Grande Nord!"
            ),
            moralTag = lt("Curaj", "Bravery", "Courage", "Valentía", "Mut", "Coraggio"),
            durationMinutes = 2,
            coverProp = prop("cov_12", PropVisualKind.ARCTIC_AURORA, LearnGreen, LearnPurple),
            pages = listOf(
                AudioStoryPage(
                    text = lt(
                        "Micul pinguin Pip și-a luat sania de lemn și a alunecat printre brazii înzăpeziți spre lacul de cristal.",
                        "Little penguin Pip hopped on his wooden sled and glided past snowy pines to the crystal bay.",
                        "Le petit pingouin Pip glissa en traîneau entre les sapins enneigés vers la baie.",
                        "El pingüino Pip tomó su trineo y se deslizó entre los pinos nevados.",
                        "Der kleine Pinguin Pip sauste mit dem Schlitten an verschneiten Tannen vorbei.",
                        "Il piccolo pinguino Pip salì sulla slitta e scivolò tra gli abeti innevati."
                    ),
                    prop = prop("p12_sled", PropVisualKind.ARCTIC_SLED, LearnBrown, LearnRed, SoundCue.WIND_WHOOSH)
                ),
                AudioStoryPage(
                    text = lt(
                        "Din apă a sărit narvalul cu corn auriu și foca jucăușă, salutându-l pe Pip cu stropeală veselă.",
                        "Out of the icy waves popped the golden-tusked narwhal and playful seal with a happy splash.",
                        "Hors des vagues surgirent le narval à corne d'or et le phoque joueur.",
                        "Del agua helada saltaron el narval dorado y la foca juguetona.",
                        "Aus dem Wasser sprangen der Narwal mit dem goldenen Horn und die kleine Robbe.",
                        "Dalle onde saltarono fuori il narvalo dorato e la foca giocherellona."
                    ),
                    prop = prop("p12_narwhal", PropVisualKind.ARCTIC_NARWHAL, LearnPurple, LearnYellow, SoundCue.WHALE_SONG)
                ),
                AudioStoryPage(
                    text = lt(
                        "Deodată, deasupra igloo-ului alb s-au aprins panglici verzi și mov: era magia Aurorei Boreale!",
                        "Suddenly, glowing green and purple ribbons danced above the white igloo: the northern aurora!",
                        "Soudain, des rubans verts et violets illuminèrent le ciel au-dessus de l'igloo !",
                        "¡De pronto, cintas verdes y moradas iluminaron el cielo sobre el iglú blanco!",
                        "Plötzlich tanzten grüne und lila Lichtbänder über dem weißen Iglu!",
                        "All'improvviso, nastri verdi e viola danzarono sopra l'igloo bianco!"
                    ),
                    prop = prop("p12_aurora", PropVisualKind.ARCTIC_AURORA, LearnGreen, LearnPurple, SoundCue.ICE_TINKLE)
                ),
                AudioStoryPage(
                    text = lt(
                        "Ursul polar l-a îmbrățișat pe Pip, privind împreună țurțurii strălucitori înainte de somnul liniștit.",
                        "Polar Bear gave Pip a warm hug as they watched the sparkling ice crystals before bedtime.",
                        "L'ours polaire serra Pip bien fort devant les glaçons étincelants avant dodo.",
                        "El oso polar abrazó a Pip mientras miraban los cristales de hielo antes de dormir.",
                        "Der Eisbär umarmte Pip liebevoll unter den glitzernden Eiszapfen zur guten Nacht.",
                        "L'orso polare abbracciò Pip guardando i cristalli di ghiaccio prima della nanna."
                    ),
                    prop = prop("p12_bear", PropVisualKind.ARCTIC_POLAR_BEAR, LearnTeal, LearnBlue, SoundCue.PENGUIN_CHIRP)
                )
            )
        )
    )

    fun findById(id: String): AudioStorySpec? = stories.firstOrNull { it.id == id }
}
