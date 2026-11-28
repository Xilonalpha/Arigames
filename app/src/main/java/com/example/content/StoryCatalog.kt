package com.example.content

import com.example.model.DifficultyLevel
import com.example.model.PropVisualKind
import com.example.model.SoundCue
import com.example.model.StoryBook
import com.example.model.StoryProp
import com.example.model.StoryScene
import com.example.model.StoryWorldId
import com.example.model.VisualClue
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnBrown
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnRed
import com.example.ui.theme.LearnTeal
import com.example.ui.theme.LearnYellow

object StoryCatalog {

    private val redWord = lt("Roșu", "Red", "Rouge", "Rojo", "Rot", "Rosso")
    private val blueWord = lt("Albastru", "Blue", "Bleu", "Azul", "Blau", "Blu")
    private val yellowWord = lt("Galben", "Yellow", "Jaune", "Amarillo", "Gelb", "Giallo")
    private val greenWord = lt("Verde", "Green", "Vert", "Verde", "Grün", "Verde")
    private val orangeWord = lt("Portocaliu", "Orange", "Orange", "Naranja", "Orange", "Arancione")
    private val purpleWord = lt("Mov", "Purple", "Violet", "Morado", "Lila", "Viola")
    private val pinkWord = lt("Roz", "Pink", "Rose", "Rosa", "Rosa", "Rosa")

    fun getStoryBook(
        world: StoryWorldId,
        difficulty: DifficultyLevel,
        chapterNumber: Int = 1
    ): StoryBook {
        if (chapterNumber <= 1) {
            return when (world) {
                StoryWorldId.RAINBOW_MEADOW -> buildRainbowMeadow(difficulty)
                StoryWorldId.CORAL_LAGOON -> buildCoralLagoon(difficulty)
                StoryWorldId.ENCHANTED_FOREST -> buildEnchantedForest(difficulty)
                StoryWorldId.CLOUD_KINGDOM -> buildCloudKingdom(difficulty)
                StoryWorldId.SUNNY_FARM -> buildSunnyFarm(difficulty)
                StoryWorldId.ARCTIC_ICE -> buildArcticIce(difficulty)
                StoryWorldId.STAR_GALAXY,
                StoryWorldId.DINO_VALLEY,
                StoryWorldId.MUSIC_TOWN,
                StoryWorldId.SWEET_BAKERY -> InfiniteStoryGenerator.generateChapter(world, 1, difficulty)
            }
        }
        return InfiniteStoryGenerator.generateChapter(world, chapterNumber, difficulty)
    }

    private fun buildRainbowMeadow(difficulty: DifficultyLevel): StoryBook {
        val title = lt("Cascada Curcubeului", "The Rainbow Waterfall", "La Cascade Arc-en-Ciel", "La Cascada Arcoíris", "Der Regenbogenfall", "La Cascata Arcobaleno")
        val subtitle = lt("Trezim culorile magice!", "Wake up the magical colors!", "Réveillons les couleurs !", "¡Despertemos los colores!", "Wecke die Zauberfarben!", "Svegliamo i colori magici!")

        val scenes = when (difficulty) {
            DifficultyLevel.DISCOVERY -> listOf(
                WorldSceneBuilders.buildPeekABooScene(
                    idPrefix = "rm_1_peek",
                    worldId = StoryWorldId.RAINBOW_MEADOW,
                    difficulty = DifficultyLevel.DISCOVERY,
                    rng = kotlin.random.Random(101)
                ),
                WorldSceneBuilders.buildMagicPotionMixScene(
                    idPrefix = "rm_1_mix",
                    worldId = StoryWorldId.RAINBOW_MEADOW,
                    rng = kotlin.random.Random(102)
                ),
                WorldSceneBuilders.buildMusicalJamScene(
                    idPrefix = "rm_1_jam",
                    worldId = StoryWorldId.RAINBOW_MEADOW,
                    difficulty = DifficultyLevel.DISCOVERY,
                    rng = kotlin.random.Random(103)
                )
            )
            DifficultyLevel.ADVENTURE -> listOf(
                StoryScene(
                    sceneId = "rm_2_1",
                    chapterTitle = lt("Prima rază din curcubeu", "First Ray of the Rainbow", "Premier rayon", "Primer rayo", "Erster Strahl", "Primo raggio"),
                    narration = lt(
                        "Cascada are nevoie de floarea ROȘIE! O găsești?",
                        "The waterfall needs the RED flower! Can you find it?",
                        "La cascade a besoin de la fleur ROUGE !",
                        "¡La cascada necesita la flor ROJA!",
                        "Der Wasserfall braucht die ROTE Blume!",
                        "La cascata ha bisogno del fiore ROSSO!"
                    ),
                    celebrationText = lt("Bravo! Ai găsit floarea ROȘIE!", "Yay! You found the RED flower!", "Bravo ! Fleur ROUGE !", "¡Genial! ¡Flor ROJA!", "Toll! Die ROTE Blume!", "Bravo! Ecco il fiore ROSSO!"),
                    props = listOf(
                        StoryProp("a_blue", PropVisualKind.FLOWER, LearnBlue, LearnTeal, blueWord, blueWord, soundCue = SoundCue.BOING),
                        StoryProp("a_red", PropVisualKind.FLOWER, LearnRed, LearnYellow, redWord, lt("Roșu! Super!", "Red! Awesome!", "Rouge ! Super !", "¡Rojo! ¡Genial!", "Rot! Super!", "Rosso! Super!"), soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("a_yellow", PropVisualKind.FLOWER, LearnYellow, LearnOrange, yellowWord, yellowWord, soundCue = SoundCue.BOING)
                    )
                ),
                StoryScene(
                    sceneId = "rm_2_2",
                    chapterTitle = lt("Fluturele smarald", "The Emerald Butterfly", "Papillon émeraude", "Mariposa esmeralda", "Smaragdschmetterling", "Farfalla smeraldo"),
                    narration = lt(
                        "Cheamă fluturele VERDE să picteze iarba!",
                        "Call the GREEN butterfly to paint the grass!",
                        "Appelle le papillon VERT !",
                        "¡Llama a la mariposa VERDE!",
                        "Ruf den GRÜNEN Schmetterling!",
                        "Chiama la farfalla VERDE per colorare l'erba!"
                    ),
                    celebrationText = lt("Iarba s-a făcut VERDE și veselă!", "The grass turned bright GREEN!", "L'herbe est toute VERTE !", "¡La hierba es VERDE!", "Das Gras ist wunderbar GRÜN!", "L'erba è diventata VERDE!"),
                    props = listOf(
                        StoryProp("a_purple", PropVisualKind.BUTTERFLY, LearnPurple, LearnPink, purpleWord, purpleWord, soundCue = SoundCue.BOING),
                        StoryProp("a_orange", PropVisualKind.BUTTERFLY, LearnOrange, LearnYellow, orangeWord, orangeWord, soundCue = SoundCue.BOING),
                        StoryProp("a_green", PropVisualKind.BUTTERFLY, LearnGreen, LearnYellow, greenWord, lt("Verde! Bravo!", "Green! Great job!", "Vert ! Bravo !", "¡Verde! ¡Bravo!", "Grün! Klasse!", "Verde! Bravo!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                ),
                StoryScene(
                    sceneId = "rm_2_3",
                    chapterTitle = lt("Stropul cerului", "Sky Splash", "Goutte du ciel", "Gota del cielo", "Himmelstropfen", "Goccia di cielo"),
                    narration = lt(
                        "Atinge balonul ALBASTRU ca să curgă cascada!",
                        "Tap the BLUE balloon to start the waterfall!",
                        "Touche le ballon BLEU pour la cascade !",
                        "¡Toca el globo AZUL para la cascada!",
                        "Tippe den BLAUEN Ballon an!",
                        "Tocca il palloncino BLU per la cascata!"
                    ),
                    celebrationText = lt("Splash! Cascada curcubeului curge!", "Splash! The rainbow waterfall flows!", "Plouf ! La cascade coule !", "¡Splash! ¡La cascada fluye!", "Platsch! Der Wasserfall fließt!", "Splash! La cascata scorre!"),
                    props = listOf(
                        StoryProp("a_pink", PropVisualKind.BALLOON, LearnPink, LearnYellow, pinkWord, pinkWord, soundCue = SoundCue.POP),
                        StoryProp("a_blue2", PropVisualKind.BALLOON, LearnBlue, LearnTeal, blueWord, lt("Albastru! Magie!", "Blue! Magic!", "Bleu ! Magie !", "¡Azul! ¡Magia!", "Blau! Magie!", "Blu! Magia!"), soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("a_yellow2", PropVisualKind.BALLOON, LearnYellow, LearnOrange, yellowWord, yellowWord, soundCue = SoundCue.POP)
                    )
                )
            )
            DifficultyLevel.KINDERGARTEN -> listOf(
                StoryScene(
                    sceneId = "rm_3_1",
                    chapterTitle = lt("Atelierul de amestecat culori", "Color Mixing Magic", "Mélange magique", "Mezcla mágica", "Farben mischen", "Magia dei colori"),
                    narration = lt(
                        "Dacă amestecăm ROȘU și GALBEN, ce culoare apare?",
                        "When we mix RED and YELLOW, what color appears?",
                        "Si on mélange ROUGE et JAUNE, quelle couleur apparaît ?",
                        "Si mezclamos ROJO y AMARILLO, ¿qué color sale?",
                        "Was entsteht aus ROT und GELB?",
                        "Se mescoliamo ROSSO e GIALLO, che colore appare?"
                    ),
                    celebrationText = lt("Exact! ROȘU + GALBEN = PORTOCALIU!", "Yes! RED + YELLOW = ORANGE!", "Oui ! ROUGE + JAUNE = ORANGE !", "¡Sí! ¡ROJO + AMARILLO = NARANJA!", "Ja! ROT + GELB = ORANGE!", "Esatto! ROSSO + GIALLO = ARANCIONE!"),
                    visualClue = VisualClue.ColorMix(LearnRed, LearnYellow),
                    props = listOf(
                        StoryProp("m_purple", PropVisualKind.PAINT_SPLASH, LearnPurple, LearnPink, purpleWord, purpleWord),
                        StoryProp("m_orange", PropVisualKind.PAINT_SPLASH, LearnOrange, LearnYellow, orangeWord, lt("Portocaliu!", "Orange!", "Orange !", "¡Naranja!", "Orange!", "Arancione!"), soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("m_green", PropVisualKind.PAINT_SPLASH, LearnGreen, LearnTeal, greenWord, greenWord),
                        StoryProp("m_blue", PropVisualKind.PAINT_SPLASH, LearnBlue, LearnTeal, blueWord, blueWord)
                    )
                ),
                StoryScene(
                    sceneId = "rm_3_2",
                    chapterTitle = lt("Poțiunea pădurii", "Forest Potion", "Potion de la forêt", "Poción del bosque", "Waldzauber", "Pozione del bosco"),
                    narration = lt(
                        "Amestecă ALBASTRU și GALBEN! Ce culoare obținem?",
                        "Mix BLUE and YELLOW! Which color do we get?",
                        "Mélange BLEU et JAUNE ! Quelle couleur obtient-on ?",
                        "¡Mezcla AZUL y AMARILLO! ¿Qué color obtenemos?",
                        "Mische BLAU und GELB! Welche Farbe kommt heraus?",
                        "Mescola BLU e GIALLO! Che colore otteniamo?"
                    ),
                    celebrationText = lt("Fantastic! ALBASTRU + GALBEN = VERDE!", "Awesome! BLUE + YELLOW = GREEN!", "Super ! BLEU + JAUNE = VERT !", "¡Genial! ¡AZUL + AMARILLO = VERDE!", "Super! BLAU + GELB = GRÜN!", "Fantastico! BLU + GIALLO = VERDE!"),
                    visualClue = VisualClue.ColorMix(LearnBlue, LearnYellow),
                    props = listOf(
                        StoryProp("m_green2", PropVisualKind.PAINT_SPLASH, LearnGreen, LearnYellow, greenWord, lt("Verde!", "Green!", "Vert !", "¡Verde!", "Grün!", "Verde!"), soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("m_red2", PropVisualKind.PAINT_SPLASH, LearnRed, LearnOrange, redWord, redWord),
                        StoryProp("m_pink2", PropVisualKind.PAINT_SPLASH, LearnPink, LearnPurple, pinkWord, pinkWord),
                        StoryProp("m_orange2", PropVisualKind.PAINT_SPLASH, LearnOrange, LearnYellow, orangeWord, orangeWord)
                    )
                ),
                StoryScene(
                    sceneId = "rm_3_3",
                    chapterTitle = lt("Culoarea reginei curcubeu", "Rainbow Crown Color", "Couronne magique", "Corona mágica", "Zauberkrone", "Corona magica"),
                    narration = lt(
                        "ROȘU + ALBASTRU fac o culoare regală! Care este?",
                        "RED + BLUE make a royal color! Which one is it?",
                        "ROUGE + BLEU font une couleur royale ! Laquelle ?",
                        "¡ROJO + AZUL hacen un color mágico! ¿Cuál es?",
                        "ROT + BLAU ergeben eine Zauberfarbe! Welche?",
                        "ROSSO + BLU fanno un colore regale! Qual è?"
                    ),
                    celebrationText = lt("Minunat! ROȘU + ALBASTRU = MOV!", "Magical! RED + BLUE = PURPLE!", "Magique ! ROUGE + BLEU = VIOLET !", "¡Mágico! ¡ROJO + AZUL = MORADO!", "Magisch! ROT + BLAU = LILA!", "Magico! ROSSO + BLU = VIOLA!"),
                    visualClue = VisualClue.ColorMix(LearnRed, LearnBlue),
                    props = listOf(
                        StoryProp("m_yellow3", PropVisualKind.PAINT_SPLASH, LearnYellow, LearnOrange, yellowWord, yellowWord),
                        StoryProp("m_green3", PropVisualKind.PAINT_SPLASH, LearnGreen, LearnTeal, greenWord, greenWord),
                        StoryProp("m_purple3", PropVisualKind.PAINT_SPLASH, LearnPurple, LearnPink, purpleWord, lt("Mov! Ești un maestru!", "Purple! You're a color wizard!", "Violet ! Bravo !", "¡Morado! ¡Eres un mago!", "Lila! Du bist ein Farbmagier!", "Viola! Sei un mago dei colori!"), soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("m_orange3", PropVisualKind.PAINT_SPLASH, LearnOrange, LearnYellow, orangeWord, orangeWord)
                    )
                )
            )
        }
        val extraScenes = when (difficulty) {
            DifficultyLevel.DISCOVERY -> listOf(
                WorldSceneBuilders.buildFloatingCatchScene(
                    idPrefix = "rm_1_catch",
                    worldId = StoryWorldId.RAINBOW_MEADOW,
                    difficulty = difficulty,
                    rng = kotlin.random.Random(101)
                ),
                MiniGameBuildersPack3.buildColorPaintFillScene(
                    idPrefix = "rm_1_paint",
                    worldId = StoryWorldId.RAINBOW_MEADOW,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildHoldToGrowScene(
                    idPrefix = "rm_1_grow",
                    worldId = StoryWorldId.RAINBOW_MEADOW,
                    difficulty = difficulty,
                    chapterNumber = 1
                )
            )
            DifficultyLevel.ADVENTURE -> listOf(
                AdvancedSceneBuilders.buildTracePathScene(
                    idPrefix = "rm_1_trace_adv",
                    worldId = StoryWorldId.RAINBOW_MEADOW,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildShadowMatchScene(
                    idPrefix = "rm_1_shadow_adv",
                    worldId = StoryWorldId.RAINBOW_MEADOW,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildSortBasketsScene(
                    idPrefix = "rm_1_sort_adv",
                    worldId = StoryWorldId.RAINBOW_MEADOW,
                    difficulty = difficulty,
                    chapterNumber = 1
                )
            )
            DifficultyLevel.KINDERGARTEN -> listOf(
                AdvancedSceneBuilders.buildMemoryMatchScene(
                    idPrefix = "rm_1_mem_k",
                    worldId = StoryWorldId.RAINBOW_MEADOW,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildColorPaintFillScene(
                    idPrefix = "rm_1_paint_k",
                    worldId = StoryWorldId.RAINBOW_MEADOW,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildSortBasketsScene(
                    idPrefix = "rm_1_sort_k",
                    worldId = StoryWorldId.RAINBOW_MEADOW,
                    difficulty = difficulty,
                    chapterNumber = 1
                )
            )
        }
        val allScenes = (scenes + extraScenes).mapIndexed { idx, s ->
            InfiniteStoryGenerator.enrichSceneDescription(s, StoryWorldId.RAINBOW_MEADOW, idx + 1)
        }
        return StoryBook(
            worldId = StoryWorldId.RAINBOW_MEADOW,
            chapterNumber = 1,
            difficulty = difficulty,
            title = title,
            subtitle = subtitle,
            storyIntro = InfiniteStoryGenerator.buildChapterIntro(StoryWorldId.RAINBOW_MEADOW, 1),
            scenes = allScenes
        )
    }

    private fun buildCoralLagoon(difficulty: DifficultyLevel): StoryBook {
        val title = lt("Comoara din Lagună", "Lagoon Treasure", "Le Trésor du Lagon", "Tesoro de la Laguna", "Schatz der Lagune", "Tesoro della Laguna")
        val subtitle = lt("Numărăm bule și potrivim forme!", "Count bubbles & match shapes!", "Comptons les bulles et formes !", "¡Contemos burbujas y formas!", "Zähle Blasen & Formen!", "Contiamo bolle e forme!")

        val circleW = lt("Cerc", "Circle", "Cercle", "Círculo", "Kreis", "Cerchio")
        val triangleW = lt("Triunghi", "Triangle", "Triangle", "Triángulo", "Dreieck", "Triangolo")
        val squareW = lt("Pătrat", "Square", "Carré", "Cuadrado", "Quadrat", "Quadrato")
        val starW = lt("Stea", "Star", "Étoile", "Estrella", "Stern", "Stella")
        val heartW = lt("Inimă", "Heart", "Cœur", "Corazón", "Herz", "Cuore")
        val diamondW = lt("Romb", "Diamond", "Losange", "Rombo", "Raute", "Rombo")

        val scenes = when (difficulty) {
            DifficultyLevel.DISCOVERY -> listOf(
                WorldSceneBuilders.buildPeekABooScene(
                    idPrefix = "cl_1_peek",
                    worldId = StoryWorldId.CORAL_LAGOON,
                    difficulty = DifficultyLevel.DISCOVERY,
                    rng = kotlin.random.Random(201)
                ),
                WorldSceneBuilders.buildFloatingCatchScene(
                    idPrefix = "cl_1_catch",
                    worldId = StoryWorldId.CORAL_LAGOON,
                    difficulty = DifficultyLevel.DISCOVERY,
                    rng = kotlin.random.Random(203)
                ),
                AdvancedSceneBuilders.buildBrushRevealScene(
                    idPrefix = "cl_1_brush",
                    worldId = StoryWorldId.CORAL_LAGOON,
                    difficulty = DifficultyLevel.DISCOVERY,
                    chapterNumber = 1
                )
            )
            DifficultyLevel.ADVENTURE -> listOf(
                StoryScene(
                    sceneId = "cl_2_1",
                    chapterTitle = lt("Cheia în formă de stea", "The Star Key", "La clé étoile", "La llave estrella", "Der Sternschlüssel", "La chiave stella"),
                    narration = lt(
                        "Cufărul se deschide cu o STEA aurie! Unde este?",
                        "The chest opens with a golden STAR! Where is it?",
                        "Le coffre s'ouvre avec une ÉTOILE !",
                        "¡El cofre se abre con una ESTRELLA!",
                        "Die Truhe öffnet sich mit einem STERN!",
                        "Lo scrigno si apre con una STELLA d'oro!"
                    ),
                    celebrationText = lt("Clic! Ai găsit STEAUA!", "Click! You found the STAR!", "Clic ! Tu as trouvé l'ÉTOILE !", "¡Clic! ¡Encontraste la ESTRELLA!", "Klick! Du hast den STERN gefunden!", "Clic! Hai trovato la STELLA!"),
                    props = listOf(
                        StoryProp("sh_c", PropVisualKind.SHAPE_CIRCLE, LearnBlue, LearnTeal, circleW, circleW),
                        StoryProp("sh_s", PropVisualKind.SHAPE_STAR, LearnYellow, LearnOrange, starW, starW, soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("sh_sq", PropVisualKind.SHAPE_SQUARE, LearnGreen, LearnTeal, squareW, squareW)
                    )
                ),
                StoryScene(
                    sceneId = "cl_2_2",
                    chapterTitle = lt("Petrecerea bulelor", "Bubble Party", "Fête des bulles", "Fiesta de burbujas", "Blasenparty", "Festa delle bolle"),
                    narration = lt(
                        "Găsește grupul cu 3 bule pentru peștișor!",
                        "Find the group with 3 bubbles for the little fish!",
                        "Trouve le groupe de 3 bulles !",
                        "¡Encuentra el grupo con 3 burbujas!",
                        "Finde die Gruppe mit 3 Blasen!",
                        "Trova il gruppo con 3 bolle per il pesciolino!"
                    ),
                    celebrationText = lt("1, 2, 3 bule perfecte!", "1, 2, 3 perfect bubbles!", "1, 2, 3 bulles parfaites !", "¡1, 2, 3 burbujas perfectas!", "1, 2, 3 perfekte Blasen!", "1, 2, 3 bolle perfette!"),
                    props = listOf(
                        StoryProp("cnt_1", PropVisualKind.BUBBLE_GROUP, LearnBlue, LearnTeal, lt("1", "1", "1", "1", "1", "1"), lt("Unu", "One", "Un", "Uno", "Eins", "Uno"), countBadge = 1, soundCue = SoundCue.POP),
                        StoryProp("cnt_3", PropVisualKind.BUBBLE_GROUP, LearnPink, LearnPurple, lt("3", "3", "3", "3", "3", "3"), lt("Trei! Bravo!", "Three! Yay!", "Trois ! Bravo !", "¡Tres! ¡Bravo!", "Drei! Super!", "Tre! Bravo!"), countBadge = 3, soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("cnt_2", PropVisualKind.BUBBLE_GROUP, LearnGreen, LearnTeal, lt("2", "2", "2", "2", "2", "2"), lt("Doi", "Two", "Deux", "Dos", "Zwei", "Due"), countBadge = 2, soundCue = SoundCue.POP)
                    )
                ),
                StoryScene(
                    sceneId = "cl_2_3",
                    chapterTitle = lt("Acoperișul coralilor", "Coral Roof", "Toit de corail", "Techo de coral", "Korallendach", "Tetto di corallo"),
                    narration = lt(
                        "Căsuța de coral are nevoie de un TRIUNGHI! Îl vezi?",
                        "The coral house needs a TRIANGLE! Do you see it?",
                        "La maison a besoin d'un TRIANGLE !",
                        "¡La casa necesita un TRIÁNGULO!",
                        "Das Korallenhaus braucht ein DREIECK!",
                        "La casetta di corallo cerca un TRIANGOLO!"
                    ),
                    celebrationText = lt("Triunghiul se potrivește perfect!", "The triangle fits right in!", "Le triangle est parfait !", "¡El triángulo encaja!", "Das Dreieck passt genau!", "Il triangolo è perfetto!"),
                    props = listOf(
                        StoryProp("sh_t", PropVisualKind.SHAPE_TRIANGLE, LearnOrange, LearnYellow, triangleW, triangleW, soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("sh_h", PropVisualKind.SHAPE_HEART, LearnRed, LearnPink, heartW, heartW),
                        StoryProp("sh_sq2", PropVisualKind.SHAPE_SQUARE, LearnPurple, LearnBlue, squareW, squareW)
                    )
                )
            )
            DifficultyLevel.KINDERGARTEN -> listOf(
                StoryScene(
                    sceneId = "cl_3_1",
                    chapterTitle = lt("Numărăm perlele", "Counting Pearls", "Compter les perles", "Contar perlas", "Perlen zählen", "Contiamo le perle"),
                    narration = lt(
                        "Căpitanul are 2 perle și mai găsește 3! Câte sunt în total?",
                        "Captain has 2 pearls and finds 3 more! How many in all?",
                        "2 perles plus 3 perles, combien ça fait ?",
                        "2 perlas más 3 perlas, ¿cuántas son?",
                        "2 Perlen plus 3 Perlen — wie viele sind es?",
                        "2 perle più 3 perle, quante sono in tutto?"
                    ),
                    celebrationText = lt("2 + 3 = 5 perle strălucitoare!", "2 + 3 = 5 sparkling pearls!", "2 + 3 = 5 perles !", "¡2 + 3 = 5 perlas!", "2 + 3 = 5 Perlen!", "2 + 3 = 5 perle!"),
                    props = listOf(
                        StoryProp("k_3", PropVisualKind.BUBBLE_GROUP, LearnBlue, LearnTeal, lt("3", "3", "3", "3", "3", "3"), lt("Trei", "Three", "Trois", "Tres", "Drei", "Tre"), countBadge = 3),
                        StoryProp("k_5", PropVisualKind.BUBBLE_GROUP, LearnYellow, LearnOrange, lt("5", "5", "5", "5", "5", "5"), lt("Cinci! Exact!", "Five! Spot on!", "Cinq ! Exact !", "¡Cinco! ¡Exacto!", "Fünf! Richtig!", "Cinque! Esatto!"), countBadge = 5, soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("k_4", PropVisualKind.BUBBLE_GROUP, LearnGreen, LearnTeal, lt("4", "4", "4", "4", "4", "4"), lt("Patru", "Four", "Quatre", "Cuatro", "Vier", "Quattro"), countBadge = 4),
                        StoryProp("k_6", PropVisualKind.BUBBLE_GROUP, LearnPurple, LearnPink, lt("6", "6", "6", "6", "6", "6"), lt("Șase", "Six", "Six", "Seis", "Sechs", "Sei"), countBadge = 6)
                    )
                ),
                StoryScene(
                    sceneId = "cl_3_2",
                    chapterTitle = lt("Bijuteria secretă", "The Secret Gem", "Le bijou secret", "La gema secreta", "Der geheime Edelstein", "La gemma segreta"),
                    narration = lt(
                        "Găsește ROMBUL cu patru laturi egale înclinate!",
                        "Find the DIAMOND shape for the mermaid crown!",
                        "Trouve le LOSANGE pour la couronne !",
                        "¡Encuentra el ROMBO para la corona!",
                        "Finde die RAUTE für die Krone!",
                        "Trova il ROMBO per la corona della sirena!"
                    ),
                    celebrationText = lt("Rombul luminează toată laguna!", "The diamond lights up the lagoon!", "Le losange illumine le lagon !", "¡El rombo ilumina la laguna!", "Die Raute leuchtet hell!", "Il rombo illumina la laguna!"),
                    props = listOf(
                        StoryProp("kd_sq", PropVisualKind.SHAPE_SQUARE, LearnBlue, LearnTeal, squareW, squareW),
                        StoryProp("kd_tr", PropVisualKind.SHAPE_TRIANGLE, LearnOrange, LearnYellow, triangleW, triangleW),
                        StoryProp("kd_di", PropVisualKind.SHAPE_DIAMOND, LearnTeal, LearnBlue, diamondW, diamondW, soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("kd_ci", PropVisualKind.SHAPE_CIRCLE, LearnPink, LearnRed, circleW, circleW)
                    )
                ),
                StoryScene(
                    sceneId = "cl_3_3",
                    chapterTitle = lt("Reciful cu 7 bule", "Seven Bubble Reef", "Sept bulles", "Siete burbujas", "Sieben Blasen", "Sette bolle"),
                    narration = lt(
                        "Care bule sunt exact 7? Numără cu atenție!",
                        "Which group has exactly 7 bubbles? Count carefully!",
                        "Quel groupe contient exactement 7 bulles ?",
                        "¿Qué grupo tiene exactamente 7 burbujas?",
                        "Welche Gruppe hat genau 7 Blasen?",
                        "Quale gruppo ha esattamente 7 bolle?"
                    ),
                    celebrationText = lt("7 bule magice! Ești gata de grădiniță!", "7 magic bubbles! Kindergarten ready!", "7 bulles magiques ! Bravo !", "¡7 burbujas mágicas!", "7 Zauberblasen! Großartig!", "7 bolle magiche! Bravissimo!"),
                    props = listOf(
                        StoryProp("k_5b", PropVisualKind.BUBBLE_GROUP, LearnOrange, LearnYellow, lt("5", "5", "5", "5", "5", "5"), lt("Cinci", "Five", "Cinq", "Cinco", "Fünf", "Cinque"), countBadge = 5),
                        StoryProp("k_7b", PropVisualKind.BUBBLE_GROUP, LearnPurple, LearnPink, lt("7", "7", "7", "7", "7", "7"), lt("Șapte! Bravo!", "Seven! Amazing!", "Sept ! Bravo !", "¡Siete! ¡Genial!", "Sieben! Super!", "Sette! Bravo!"), countBadge = 7, soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("k_6b", PropVisualKind.BUBBLE_GROUP, LearnGreen, LearnTeal, lt("6", "6", "6", "6", "6", "6"), lt("Șase", "Six", "Six", "Seis", "Sechs", "Sei"), countBadge = 6),
                        StoryProp("k_4b", PropVisualKind.BUBBLE_GROUP, LearnBlue, LearnTeal, lt("4", "4", "4", "4", "4", "4"), lt("Patru", "Four", "Quatre", "Cuatro", "Vier", "Quattro"), countBadge = 4)
                    )
                )
            )
        }
        val extraScenes = when (difficulty) {
            DifficultyLevel.DISCOVERY -> listOf(
                WorldSceneBuilders.buildTapRevealScene(
                    idPrefix = "cl_1_chest",
                    worldId = StoryWorldId.CORAL_LAGOON,
                    difficulty = difficulty,
                    rng = kotlin.random.Random(202)
                ),
                MiniGameBuildersPack3.buildShadowMatchScene(
                    idPrefix = "cl_1_shadow",
                    worldId = StoryWorldId.CORAL_LAGOON,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildSortBasketsScene(
                    idPrefix = "cl_1_sort",
                    worldId = StoryWorldId.CORAL_LAGOON,
                    difficulty = difficulty,
                    chapterNumber = 1
                )
            )
            DifficultyLevel.ADVENTURE -> listOf(
                AdvancedSceneBuilders.buildSpotAndPopScene(
                    idPrefix = "cl_1_spot_adv",
                    worldId = StoryWorldId.CORAL_LAGOON,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildHoldToGrowScene(
                    idPrefix = "cl_1_grow_adv",
                    worldId = StoryWorldId.CORAL_LAGOON,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildColorPaintFillScene(
                    idPrefix = "cl_1_paint_adv",
                    worldId = StoryWorldId.CORAL_LAGOON,
                    difficulty = difficulty,
                    chapterNumber = 1
                )
            )
            DifficultyLevel.KINDERGARTEN -> listOf(
                AdvancedSceneBuilders.buildStackBuildScene(
                    idPrefix = "cl_1_stack_k",
                    worldId = StoryWorldId.CORAL_LAGOON,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildShadowMatchScene(
                    idPrefix = "cl_1_shadow_k",
                    worldId = StoryWorldId.CORAL_LAGOON,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildSortBasketsScene(
                    idPrefix = "cl_1_sort_k",
                    worldId = StoryWorldId.CORAL_LAGOON,
                    difficulty = difficulty,
                    chapterNumber = 1
                )
            )
        }
        val allScenes = (scenes + extraScenes).mapIndexed { idx, s ->
            InfiniteStoryGenerator.enrichSceneDescription(s, StoryWorldId.CORAL_LAGOON, idx + 1)
        }
        return StoryBook(
            worldId = StoryWorldId.CORAL_LAGOON,
            chapterNumber = 1,
            difficulty = difficulty,
            title = title,
            subtitle = subtitle,
            storyIntro = InfiniteStoryGenerator.buildChapterIntro(StoryWorldId.CORAL_LAGOON, 1),
            scenes = allScenes
        )
    }

    private fun buildEnchantedForest(difficulty: DifficultyLevel): StoryBook {
        val title = lt("Prietenii din Pădure", "Forest Hide & Seek", "Amis de la Forêt", "Amigos del Bosque", "Waldfreunde", "Amici del Bosco")
        val subtitle = lt("Animale vesele și fructe delicioase!", "Playful animals & tasty fruits!", "Animaux joyeux et fruits !", "¡Animales y frutas ricas!", "Lustige Tiere & Früchte!", "Animali allegri e frutta!")

        val catW = lt("Pisica", "Cat", "Chat", "Gato", "Katze", "Gatto")
        val dogW = lt("Cățelul", "Dog", "Chien", "Perro", "Hund", "Cane")
        val frogW = lt("Broscuța", "Frog", "Grenouille", "Rana", "Frosch", "Rana")
        val duckW = lt("Rățușca", "Duck", "Canard", "Pato", "Ente", "Anatra")
        val owlW = lt("Bufnița", "Owl", "Hibou", "Búho", "Eule", "Gufo")
        val beeW = lt("Albina", "Bee", "Abeille", "Abeja", "Biene", "Ape")
        val bearW = lt("Ursul", "Bear", "Ours", "Oso", "Bär", "Orso")
        val acornW = lt("Ghindă", "Acorn", "Gland", "Bellota", "Eichel", "Ghianda")
        val mushroomW = lt("Ciupercuță", "Mushroom", "Champignon", "Seta", "Pilz", "Fungo")

        val scenes = when (difficulty) {
            DifficultyLevel.DISCOVERY -> listOf(
                WorldSceneBuilders.buildPeekABooScene(
                    idPrefix = "ef_1_peek",
                    worldId = StoryWorldId.ENCHANTED_FOREST,
                    difficulty = DifficultyLevel.DISCOVERY,
                    rng = kotlin.random.Random(301)
                ),
                WorldSceneBuilders.buildMusicalJamScene(
                    idPrefix = "ef_1_jam",
                    worldId = StoryWorldId.ENCHANTED_FOREST,
                    difficulty = DifficultyLevel.DISCOVERY,
                    rng = kotlin.random.Random(302)
                ),
                AdvancedSceneBuilders.buildStackBuildScene(
                    idPrefix = "ef_1_stack",
                    worldId = StoryWorldId.ENCHANTED_FOREST,
                    chapterNumber = 1
                )
            )
            DifficultyLevel.ADVENTURE -> listOf(
                StoryScene(
                    sceneId = "ef_2_1",
                    chapterTitle = lt("Oac-oac lângă pârâu", "Ribbit by the Brook", "Près du ruisseau", "Junto al arroyo", "Am kleinen Bach", "Al ruscello"),
                    narration = lt(
                        "Cine face OAC-OAC și sare pe frunze? Atinge-o!",
                        "Who says RIBBIT and hops on lily pads? Tap it!",
                        "Qui fait CROA et saute ? Touche-la !",
                        "¿Quién dice CROAC y salta? ¡Tócala!",
                        "Wer macht QUAK und hüpft? Tippe ihn an!",
                        "Chi fa CRA-CRA e salta sulle foglie?"
                    ),
                    celebrationText = lt("Oac-oac! Ai găsit broscuța!", "Ribbit! You found the frog!", "Croa ! C'est la grenouille !", "¡Croac! ¡Es la rana!", "Quak! Das ist der Frosch!", "Cra! Hai trovato la rana!"),
                    props = listOf(
                        StoryProp("an_d", PropVisualKind.ANIMAL_DUCK, LearnYellow, LearnOrange, duckW, duckW, soundCue = SoundCue.ANIMAL_DUCK),
                        StoryProp("an_f", PropVisualKind.ANIMAL_FROG, LearnGreen, LearnYellow, frogW, lt("Oac, oac! Broscuța!", "Ribbit! Frog!", "Croa ! Grenouille !", "¡Croac! ¡Rana!", "Quak! Frosch!", "Cra! Rana!"), soundCue = SoundCue.ANIMAL_FROG, isTarget = true),
                        StoryProp("an_b", PropVisualKind.ANIMAL_BEAR, LearnBrown, LearnOrange, bearW, bearW, soundCue = SoundCue.ANIMAL_BEAR)
                    )
                ),
                StoryScene(
                    sceneId = "ef_2_2",
                    chapterTitle = lt("Cine face miere?", "Who Makes Honey?", "Qui fait le miel ?", "¿Quién hace miel?", "Wer macht Honig?", "Chi fa il miele?"),
                    narration = lt(
                        "Bzzz! Găsește ALBINA harnică din pădure!",
                        "Bzzz! Find the busy little BEE in the forest!",
                        "Bzzz ! Trouve la petite ABEILLE !",
                        "¡Bzzz! ¡Encuentra a la pequeña ABEJA!",
                        "Bzzz! Finde die fleißige BIENE!",
                        "Bzzz! Trova la piccola APE laboriosa!"
                    ),
                    celebrationText = lt("Bzzz! Albina ne dă miere dulce!", "Bzzz! Sweet honey from the bee!", "Bzzz ! Du miel sucré !", "¡Bzzz! ¡Miel dulce!", "Bzzz! Süßer Honig!", "Bzzz! Dolce miele dall'ape!"),
                    props = listOf(
                        StoryProp("an_bee", PropVisualKind.ANIMAL_BEE, LearnYellow, LearnBrown, beeW, lt("Bzzz! Albina!", "Bzzz! Busy bee!", "Bzzz ! Abeille !", "¡Bzzz! ¡Abeja!", "Bzzz! Biene!", "Bzzz! Ape!"), soundCue = SoundCue.ANIMAL_BEE, isTarget = true),
                        StoryProp("an_owl", PropVisualKind.ANIMAL_OWL, LearnPurple, LearnYellow, owlW, owlW, soundCue = SoundCue.ANIMAL_OWL),
                        StoryProp("an_cat2", PropVisualKind.ANIMAL_CAT, LearnOrange, LearnYellow, catW, catW, soundCue = SoundCue.ANIMAL_CAT)
                    )
                )
            )
            DifficultyLevel.KINDERGARTEN -> listOf(
                StoryScene(
                    sceneId = "ef_3_1",
                    chapterTitle = lt("Pasărea de noapte", "Night Watch Friend", "Amie de la nuit", "Amiga nocturna", "Nachtfreund", "Amico della notte"),
                    narration = lt(
                        "Cine doarme ziua și cântă HU-HU noaptea din copac?",
                        "Who sleeps by day and hoots WHOO-WHOO at night?",
                        "Qui dort le jour et chante HOU-HOU la nuit ?",
                        "¿Quién duerme de día y canta UH-UH de noche?",
                        "Wer schläft am Tag und ruft HU-HU in der Nacht?",
                        "Chi dorme di giorno e fa UHU di notte?"
                    ),
                    celebrationText = lt("Înțeleapta BUFNIȚĂ! Bravo!", "The wise OWL! Well done!", "Le sage HIBOU ! Bravo !", "¡El sabio BÚHO!", "Die schlaue EULE!", "Il saggio GUFO! Bravo!"),
                    props = listOf(
                        StoryProp("k_duck", PropVisualKind.ANIMAL_DUCK, LearnYellow, LearnOrange, duckW, duckW, soundCue = SoundCue.ANIMAL_DUCK),
                        StoryProp("k_dog", PropVisualKind.ANIMAL_DOG, LearnBrown, LearnYellow, dogW, dogW, soundCue = SoundCue.ANIMAL_DOG),
                        StoryProp("k_owl", PropVisualKind.ANIMAL_OWL, LearnPurple, LearnYellow, owlW, lt("Hu-hu! Bufnița!", "Whoo! Wise owl!", "Hou-hou ! Hibou !", "¡Uh-uh! ¡Búho!", "Hu-hu! Eule!", "Uhu! Gufo!"), soundCue = SoundCue.ANIMAL_OWL, isTarget = true),
                        StoryProp("k_bee", PropVisualKind.ANIMAL_BEE, LearnYellow, LearnBrown, beeW, beeW, soundCue = SoundCue.ANIMAL_BEE)
                    )
                ),
                StoryScene(
                    sceneId = "ef_3_2",
                    chapterTitle = lt("Comoara Stejarului", "Oak Tree Treasure", "Trésor du Chêne", "Tesoro del Roble", "Eichen-Schatz", "Tesoro della Quercia"),
                    narration = lt(
                        "Ce cade din stejar și îi place ursulețului să ronțăie?",
                        "What falls from the oak tree and crunches for little bear?",
                        "Qu'est-ce qui tombe du chêne pour l'ourson ?",
                        "¿Qué cae del roble para el osito?",
                        "Was fällt von der Eiche für das Bärchen?",
                        "Cosa cade dalla quercia per l'orsetto?"
                    ),
                    celebrationText = lt("Ghinda crocantă! Ce bunătate!", "Crunchy acorn! So yummy!", "Gland croquant ! Délicieux !", "¡Bellota rica!", "Knackige Eichel! Lecker!", "Ghianda croccante! Che bontà!"),
                    props = listOf(
                        StoryProp("kf_mu", PropVisualKind.FOREST_MUSHROOM, LearnRed, androidx.compose.ui.graphics.Color.White, mushroomW, mushroomW, soundCue = SoundCue.POP),
                        StoryProp("kf_ac", PropVisualKind.FOREST_ACORN, LearnBrown, LearnOrange, acornW, lt("Ghindă! Excelent!", "Acorn! Excellent!", "Gland ! Super !", "¡Bellota! ¡Genial!", "Eichel! Super!", "Ghianda! Ottimo!"), soundCue = SoundCue.CRUNCH_BITE, isTarget = true),
                        StoryProp("kf_ow", PropVisualKind.ANIMAL_OWL, LearnPurple, LearnYellow, owlW, owlW, soundCue = SoundCue.ANIMAL_OWL),
                        StoryProp("kf_fr", PropVisualKind.ANIMAL_FROG, LearnGreen, LearnYellow, frogW, frogW, soundCue = SoundCue.ANIMAL_FROG)
                    )
                )
            )
        }
        val extraScenes = when (difficulty) {
            DifficultyLevel.DISCOVERY -> listOf(
                WorldSceneBuilders.buildFeedBuddyScene(
                    idPrefix = "ef_1_feed",
                    worldId = StoryWorldId.ENCHANTED_FOREST,
                    difficulty = difficulty,
                    rng = kotlin.random.Random(303)
                ),
                MiniGameBuildersPack3.buildHoldToGrowScene(
                    idPrefix = "ef_1_grow",
                    worldId = StoryWorldId.ENCHANTED_FOREST,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildShadowMatchScene(
                    idPrefix = "ef_1_shadow",
                    worldId = StoryWorldId.ENCHANTED_FOREST,
                    difficulty = difficulty,
                    chapterNumber = 1
                )
            )
            DifficultyLevel.ADVENTURE -> listOf(
                AdvancedSceneBuilders.buildMemoryMatchScene(
                    idPrefix = "ef_1_mem_adv",
                    worldId = StoryWorldId.ENCHANTED_FOREST,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildColorPaintFillScene(
                    idPrefix = "ef_1_paint_adv",
                    worldId = StoryWorldId.ENCHANTED_FOREST,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildSortBasketsScene(
                    idPrefix = "ef_1_sort_adv",
                    worldId = StoryWorldId.ENCHANTED_FOREST,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                AdvancedSceneBuilders.buildSpotAndPopScene(
                    idPrefix = "ef_1_spot_adv",
                    worldId = StoryWorldId.ENCHANTED_FOREST,
                    difficulty = difficulty,
                    chapterNumber = 1
                )
            )
            DifficultyLevel.KINDERGARTEN -> listOf(
                AdvancedSceneBuilders.buildBrushRevealScene(
                    idPrefix = "ef_1_brush_k",
                    worldId = StoryWorldId.ENCHANTED_FOREST,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                AdvancedSceneBuilders.buildTracePathScene(
                    idPrefix = "ef_1_trace_k",
                    worldId = StoryWorldId.ENCHANTED_FOREST,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildShadowMatchScene(
                    idPrefix = "ef_1_shadow_k",
                    worldId = StoryWorldId.ENCHANTED_FOREST,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildSortBasketsScene(
                    idPrefix = "ef_1_sort_k",
                    worldId = StoryWorldId.ENCHANTED_FOREST,
                    difficulty = difficulty,
                    chapterNumber = 1
                )
            )
        }
        val allScenes = (scenes + extraScenes).mapIndexed { idx, s ->
            InfiniteStoryGenerator.enrichSceneDescription(s, StoryWorldId.ENCHANTED_FOREST, idx + 1)
        }
        return StoryBook(
            worldId = StoryWorldId.ENCHANTED_FOREST,
            chapterNumber = 1,
            difficulty = difficulty,
            title = title,
            subtitle = subtitle,
            storyIntro = InfiniteStoryGenerator.buildChapterIntro(StoryWorldId.ENCHANTED_FOREST, 1),
            scenes = allScenes
        )
    }

    private fun buildCloudKingdom(difficulty: DifficultyLevel): StoryBook {
        val title = lt("Ziua din Regatul Norilor", "Cloud Castle Day", "Journée dans les Nuages", "Día en las Nubes", "Tag im Wolkenreich", "Giorno tra le Nuvole")
        val subtitle = lt("Mărimi, emoții și rutine de grădiniță!", "Sizes, feelings & daily routines!", "Tailles, émotions & routines !", "¡Tamaños, emociones y rutinas!", "Größen, Gefühle & Routinen!", "Dimensioni, emozioni e routine!")

        val bigCloudW = lt("Nor Mare", "Big Cloud", "Gros Nuage", "Nube Grande", "Große Wolke", "Nuvola Grande")
        val smallCloudW = lt("Nor Mic", "Small Cloud", "Petit Nuage", "Nube Pequeña", "Kleine Wolke", "Nuvola Piccola")
        val sunW = lt("Ziua", "Daytime", "Jour", "Día", "Tag", "Giorno")
        val moonW = lt("Noaptea", "Nighttime", "Nuit", "Noche", "Nacht", "Notte")
        val happyW = lt("Vesel", "Happy", "Joyeux", "Feliz", "Fröhlich", "Felice")
        val sleepyW = lt("Somnoros", "Sleepy", "Endormi", "Dormido", "Müde", "Assonnato")
        val brushW = lt("Spălăm dinții", "Brush Teeth", "Brosser les dents", "Cepillar dientes", "Zähne putzen", "Lavare i denti")
        val soapW = lt("Spălăm mâinile", "Wash Hands", "Laver les mains", "Lavar manos", "Hände waschen", "Lavare le mani")
        val bookW = lt("Citim o poveste", "Read a Story", "Lire un conte", "Leer cuento", "Geschichte lesen", "Leggere una storia")

        val scenes = when (difficulty) {
            DifficultyLevel.DISCOVERY -> listOf(
                WorldSceneBuilders.buildPeekABooScene(
                    idPrefix = "ck_1_peek",
                    worldId = StoryWorldId.CLOUD_KINGDOM,
                    difficulty = DifficultyLevel.DISCOVERY,
                    rng = kotlin.random.Random(401)
                ),
                AdvancedSceneBuilders.buildTracePathScene(
                    idPrefix = "ck_1_trace",
                    worldId = StoryWorldId.CLOUD_KINGDOM,
                    difficulty = DifficultyLevel.DISCOVERY,
                    chapterNumber = 1
                ),
                WorldSceneBuilders.buildTapRevealScene(
                    idPrefix = "ck_1_tap",
                    worldId = StoryWorldId.CLOUD_KINGDOM,
                    difficulty = DifficultyLevel.DISCOVERY,
                    rng = kotlin.random.Random(403)
                )
            )
            DifficultyLevel.ADVENTURE -> listOf(
                StoryScene(
                    sceneId = "ck_2_1",
                    chapterTitle = lt("Mare și Mic", "Big & Small", "Grand et Petit", "Grande y Pequeño", "Groß und Klein", "Grande e Piccolo"),
                    narration = lt(
                        "Atinge NORUL MARE pe care să stea castelul!",
                        "Tap the BIG CLOUD to hold the castle!",
                        "Touche le GROS NUAGE pour le château !",
                        "¡Toca la NUBE GRANDE para el castillo!",
                        "Tippe auf die GROSSE WOLKE!",
                        "Tocca la NUVOLA GRANDE per il castello!"
                    ),
                    celebrationText = lt("Norul MARE e pufos și puternic!", "The BIG cloud is fluffy and strong!", "Le GROS nuage est super !", "¡La nube GRANDE es fuerte!", "Die GROSSE Wolke ist flauschig!", "La NUVOLA GRANDE è soffice!"),
                    props = listOf(
                        StoryProp("cl_sm", PropVisualKind.CLOUD_SMALL, LearnBlue, LearnTeal, smallCloudW, smallCloudW, soundCue = SoundCue.POP),
                        StoryProp("cl_bg", PropVisualKind.CLOUD_BIG, LearnPurple, LearnBlue, bigCloudW, lt("Nor mare! Bravo!", "Big cloud! Yay!", "Gros nuage ! Bravo !", "¡Nube grande!", "Große Wolke!", "Nuvola grande! Bravo!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                ),
                StoryScene(
                    sceneId = "ck_2_2",
                    chapterTitle = lt("Cum ne simțim?", "How Do We Feel?", "Comment se sent-on ?", "¿Cómo nos sentimos?", "Wie fühlen wir uns?", "Come ci sentiamo?"),
                    narration = lt(
                        "Găsește steluța VESELĂ care zâmbește larg!",
                        "Find the HAPPY star with a big smile!",
                        "Trouve l'étoile JOYEUSE qui sourit !",
                        "¡Encuentra la estrella FELIZ!",
                        "Finde den FRÖHLICHEN Stern!",
                        "Trova la stellina FELICE che sorride!"
                    ),
                    celebrationText = lt("Ce zâmbet minunat! Vesel!", "What a wonderful HAPPY smile!", "Quel beau sourire JOYEUX !", "¡Qué sonrisa tan FELIZ!", "Was für ein FRÖHLICHES Lächeln!", "Che bel sorriso FELICE!"),
                    props = listOf(
                        StoryProp("md_sl", PropVisualKind.MOOD_SLEEPY, LearnPurple, LearnBlue, sleepyW, sleepyW, soundCue = SoundCue.BOING),
                        StoryProp("md_ha", PropVisualKind.MOOD_HAPPY, LearnYellow, LearnOrange, happyW, lt("Vesel! Zâmbește!", "Happy! Big smile!", "Joyeux !", "¡Feliz!", "Fröhlich!", "Felice!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
            )
            DifficultyLevel.KINDERGARTEN -> listOf(
                StoryScene(
                    sceneId = "ck_3_1",
                    chapterTitle = lt("Înainte de masă", "Before Snack Time", "Avant le goûter", "Antes de comer", "Vor dem Essen", "Prima della merenda"),
                    narration = lt(
                        "Ne-am jucat în parc și acum mâncăm fructe. Ce facem mai întâi?",
                        "We played outside and now it's snack time. What do we do first?",
                        "Avant de manger des fruits, que fait-on d'abord ?",
                        "Antes de comer fruta, ¿qué hacemos primero?",
                        "Was machen wir zuerst vor dem Essen?",
                        "Prima di mangiare la frutta, cosa facciamo?"
                    ),
                    celebrationText = lt("Corect! Ne spălăm pe mâini cu săpun!", "Right! Wash our hands with soap!", "Oui ! On se lave les mains !", "¡Sí! ¡Nos lavamos las manos!", "Richtig! Hände waschen!", "Giusto! Ci laviamo le mani con il sapone!"),
                    props = listOf(
                        StoryProp("kr_bk", PropVisualKind.ROUTINE_BOOK, LearnOrange, LearnYellow, bookW, bookW),
                        StoryProp("kr_so", PropVisualKind.ROUTINE_SOAP, LearnTeal, LearnBlue, soapW, lt("Spălăm mâinile! Bravo!", "Wash hands! Smart!", "Laver les mains ! Bravo !", "¡Lavar manos! ¡Bien!", "Hände waschen! Klasse!", "Laviamo le mani! Bravo!"), soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("kr_mn", PropVisualKind.MOON_NIGHT, LearnPurple, LearnYellow, moonW, moonW)
                    )
                ),
                StoryScene(
                    sceneId = "ck_3_2",
                    chapterTitle = lt("Opusul zilei", "Opposite of Day", "Le contraire du jour", "Lo opuesto al día", "Gegenteil von Tag", "L'opposto del giorno"),
                    narration = lt(
                        "Când apune soarele și apar stelele, ce moment al zilei este?",
                        "When the sun sets and stars appear, what time is it?",
                        "Quand les étoiles brillent, quel moment est-ce ?",
                        "Cuando salen las estrellas, ¿qué momento es?",
                        "Wenn die Sterne leuchten — was ist dann?",
                        "Quando tramonta il sole e appaiono le stelle, che momento è?"
                    ),
                    celebrationText = lt("Este NOAPTE! Somn ușor, steluțe!", "It's NIGHTTIME! Sweet dreams!", "C'est la NUIT ! Doux rêves !", "¡Es de NOCHE!", "Es ist NACHT!", "È NOTTE! Sogni d'oro!"),
                    props = listOf(
                        StoryProp("ko_sun", PropVisualKind.SUN_DAY, LearnYellow, LearnOrange, sunW, sunW),
                        StoryProp("ko_hap", PropVisualKind.MOOD_HAPPY, LearnGreen, LearnYellow, happyW, happyW),
                        StoryProp("ko_mon", PropVisualKind.MOON_NIGHT, LearnPurple, LearnBlue, moonW, lt("Noaptea! Perfect!", "Nighttime! Perfect!", "La nuit ! Parfait !", "¡Noche! ¡Perfecto!", "Nacht! Perfekt!", "Notte! Perfetto!"), soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("ko_br", PropVisualKind.ROUTINE_TOOTHBRUSH, LearnTeal, LearnBlue, brushW, brushW)
                    )
                )
            )
        }
        val extraScenes = when (difficulty) {
            DifficultyLevel.DISCOVERY -> listOf(
                WorldSceneBuilders.buildSequenceOrderScene(
                    idPrefix = "ck_1_seq",
                    worldId = StoryWorldId.CLOUD_KINGDOM,
                    rng = kotlin.random.Random(404)
                ),
                MiniGameBuildersPack3.buildColorPaintFillScene(
                    idPrefix = "ck_1_paint",
                    worldId = StoryWorldId.CLOUD_KINGDOM,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildHoldToGrowScene(
                    idPrefix = "ck_1_grow",
                    worldId = StoryWorldId.CLOUD_KINGDOM,
                    difficulty = difficulty,
                    chapterNumber = 1
                )
            )
            DifficultyLevel.ADVENTURE -> listOf(
                AdvancedSceneBuilders.buildBrushRevealScene(
                    idPrefix = "ck_1_brush_adv",
                    worldId = StoryWorldId.CLOUD_KINGDOM,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildShadowMatchScene(
                    idPrefix = "ck_1_shadow_adv",
                    worldId = StoryWorldId.CLOUD_KINGDOM,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildSortBasketsScene(
                    idPrefix = "ck_1_sort_adv",
                    worldId = StoryWorldId.CLOUD_KINGDOM,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                AdvancedSceneBuilders.buildStackBuildScene(
                    idPrefix = "ck_1_stack_adv",
                    worldId = StoryWorldId.CLOUD_KINGDOM,
                    chapterNumber = 1
                )
            )
            DifficultyLevel.KINDERGARTEN -> listOf(
                AdvancedSceneBuilders.buildSpotAndPopScene(
                    idPrefix = "ck_1_spot_k",
                    worldId = StoryWorldId.CLOUD_KINGDOM,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                AdvancedSceneBuilders.buildMemoryMatchScene(
                    idPrefix = "ck_1_mem_k",
                    worldId = StoryWorldId.CLOUD_KINGDOM,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildHoldToGrowScene(
                    idPrefix = "ck_1_grow_k",
                    worldId = StoryWorldId.CLOUD_KINGDOM,
                    difficulty = difficulty,
                    chapterNumber = 1
                ),
                MiniGameBuildersPack3.buildColorPaintFillScene(
                    idPrefix = "ck_1_paint_k",
                    worldId = StoryWorldId.CLOUD_KINGDOM,
                    difficulty = difficulty,
                    chapterNumber = 1
                )
            )
        }
        val allScenes = (scenes + extraScenes).mapIndexed { idx, s ->
            InfiniteStoryGenerator.enrichSceneDescription(s, StoryWorldId.CLOUD_KINGDOM, idx + 1)
        }
        return StoryBook(
            worldId = StoryWorldId.CLOUD_KINGDOM,
            chapterNumber = 1,
            difficulty = difficulty,
            title = title,
            subtitle = subtitle,
            storyIntro = InfiniteStoryGenerator.buildChapterIntro(StoryWorldId.CLOUD_KINGDOM, 1),
            scenes = allScenes
        )
    }

    private fun buildSunnyFarm(difficulty: DifficultyLevel): StoryBook {
        val title = lt("Dimineața la Fermă", "Sunny Farm Morning", "Matin à la Ferme", "Mañana en la Granja", "Morgen am Bauernhof", "Mattina in Fattoria")
        val subtitle = lt("Unim perechi, cântărim recolta și hrănim animăluțele!", "Pair friends, weigh crops & feed farm pals!", "Associe, pèse et nourris les amis !", "¡Une, pesa y alimenta!", "Verbinden, wiegen & füttern!", "Unisci, pesa e nutri gli amici!")

        val scenes = listOf(
            MiniGameBuildersPack4.buildPairConnectScene(
                idPrefix = "sf_1_pair",
                worldId = StoryWorldId.SUNNY_FARM,
                difficulty = difficulty,
                chapterNumber = 1
            ),
            WorldSceneBuilders.buildFeedBuddyScene(
                idPrefix = "sf_1_feed",
                worldId = StoryWorldId.SUNNY_FARM,
                difficulty = difficulty,
                rng = kotlin.random.Random(901),
                chapterNumber = 1
            ),
            MiniGameBuildersPack4.buildBalanceScaleScene(
                idPrefix = "sf_1_balance",
                worldId = StoryWorldId.SUNNY_FARM,
                difficulty = difficulty,
                chapterNumber = 1
            ),
            MiniGameBuildersPack4.buildPatternCompleteScene(
                idPrefix = "sf_1_pattern",
                worldId = StoryWorldId.SUNNY_FARM,
                difficulty = difficulty,
                chapterNumber = 1
            ),
            MiniGameBuildersPack3.buildSortBasketsScene(
                idPrefix = "sf_1_sort",
                worldId = StoryWorldId.SUNNY_FARM,
                difficulty = difficulty,
                chapterNumber = 1
            ),
            MiniGameBuildersPack4.buildMazeStepScene(
                idPrefix = "sf_1_maze",
                worldId = StoryWorldId.SUNNY_FARM,
                difficulty = difficulty,
                chapterNumber = 1
            )
        ).mapIndexed { idx, s ->
            InfiniteStoryGenerator.enrichSceneDescription(s, StoryWorldId.SUNNY_FARM, idx + 1)
        }

        return StoryBook(
            worldId = StoryWorldId.SUNNY_FARM,
            chapterNumber = 1,
            difficulty = difficulty,
            title = title,
            subtitle = subtitle,
            storyIntro = InfiniteStoryGenerator.buildChapterIntro(StoryWorldId.SUNNY_FARM, 1),
            scenes = scenes
        )
    }

    private fun buildArcticIce(difficulty: DifficultyLevel): StoryBook {
        val title = lt("Expediția Polară", "Arctic Aurora Quest", "Expédition Polaire", "Aventura Polar", "Polarexpedition", "Spedizione Polare")
        val subtitle = lt("Drumuri pe gheață, șiruri logice și prieteni de zăpadă!", "Icy mazes, patterns & snowy pals!", "Labyrinthes et suites polaires !", "¡Laberintos y patrones polares!", "Eislabyrinth & Wintermuster!", "Labirinti di ghiaccio e amici polari!")

        val scenes = listOf(
            MiniGameBuildersPack4.buildMazeStepScene(
                idPrefix = "ai_1_maze",
                worldId = StoryWorldId.ARCTIC_ICE,
                difficulty = difficulty,
                chapterNumber = 1
            ),
            MiniGameBuildersPack4.buildPatternCompleteScene(
                idPrefix = "ai_1_pattern",
                worldId = StoryWorldId.ARCTIC_ICE,
                difficulty = difficulty,
                chapterNumber = 1
            ),
            MiniGameBuildersPack4.buildPairConnectScene(
                idPrefix = "ai_1_pair",
                worldId = StoryWorldId.ARCTIC_ICE,
                difficulty = difficulty,
                chapterNumber = 1
            ),
            MiniGameBuildersPack4.buildBalanceScaleScene(
                idPrefix = "ai_1_balance",
                worldId = StoryWorldId.ARCTIC_ICE,
                difficulty = difficulty,
                chapterNumber = 1
            ),
            WorldSceneBuilders.buildFloatingCatchScene(
                idPrefix = "ai_1_catch",
                worldId = StoryWorldId.ARCTIC_ICE,
                difficulty = difficulty,
                rng = kotlin.random.Random(1002),
                chapterNumber = 1
            ),
            MiniGameBuildersPack3.buildShadowMatchScene(
                idPrefix = "ai_1_shadow",
                worldId = StoryWorldId.ARCTIC_ICE,
                difficulty = difficulty,
                chapterNumber = 1
            )
        ).mapIndexed { idx, s ->
            InfiniteStoryGenerator.enrichSceneDescription(s, StoryWorldId.ARCTIC_ICE, idx + 1)
        }

        return StoryBook(
            worldId = StoryWorldId.ARCTIC_ICE,
            chapterNumber = 1,
            difficulty = difficulty,
            title = title,
            subtitle = subtitle,
            storyIntro = InfiniteStoryGenerator.buildChapterIntro(StoryWorldId.ARCTIC_ICE, 1),
            scenes = scenes
        )
    }
}
