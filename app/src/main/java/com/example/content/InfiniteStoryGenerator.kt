package com.example.content

import com.example.model.DifficultyLevel
import com.example.model.LocalizedText
import com.example.model.PropVisualKind
import com.example.model.SoundCue
import com.example.model.StoryBook
import com.example.model.StoryProp
import com.example.model.StoryScene
import com.example.model.StoryWorldId
import com.example.model.VisualClue
import com.example.model.WorldResidents
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnTeal
import com.example.ui.theme.LearnYellow
import kotlin.random.Random

object InfiniteStoryGenerator {

    fun generateChapter(
        worldId: StoryWorldId,
        chapterNumber: Int,
        difficulty: DifficultyLevel
    ): StoryBook {
        val safeChapter = chapterNumber.coerceAtLeast(1)
        val seed = (worldId.ordinal + 1) * 10007 + safeChapter * 7919 + difficulty.levelNumber * 131
        val rng = Random(seed)

        val sceneCount = 6
        val resident = WorldResidents.forWorld(worldId)
        val chapterName = buildChapterTitle(worldId, safeChapter)
        val chapterSub = buildChapterSubtitle(safeChapter, resident.name)
        val storyIntro = buildChapterIntro(worldId, safeChapter)

        val slots = pickDiverseSlots(worldId, safeChapter, difficulty, sceneCount)

        val scenes = slots.mapIndexed { idx, slot ->
            val built = buildSceneForSlot(
                slot = slot,
                idPrefix = "${worldId.id}_c${safeChapter}_s${idx + 1}",
                worldId = worldId,
                chapterNumber = safeChapter,
                sceneIndex = idx + 1,
                difficulty = difficulty,
                rng = rng
            )
            enrichSceneDescription(built, worldId, idx + 1)
        }

        return StoryBook(
            worldId = worldId,
            chapterNumber = safeChapter,
            difficulty = difficulty,
            title = chapterName,
            subtitle = chapterSub,
            storyIntro = storyIntro,
            scenes = scenes
        )
    }

    private enum class SceneSlot {
        PEEK_A_BOO,
        MUSICAL_JAM,
        TAP_REVEAL,
        FEED_BUDDY,
        FLOATING_CATCH,
        MELODY_ECHO,
        SEQUENCE_ORDER,
        MEMORY_MATCH,
        STACK_BUILD,
        TRACE_PATH,
        SPOT_AND_POP,
        BRUSH_REVEAL,
        SHADOW_MATCH,
        COLOR_PAINT_FILL,
        SORT_BASKETS,
        HOLD_TO_GROW,
        COLOR_MIX,
        SOUND_MYSTERY,
        VISUAL_MATH,
        WORLD_QUEST,
        ODD_ONE_OUT,
        SHAPE_OPPOSITE,
        PATTERN_COMPLETE,
        PAIR_CONNECT,
        BALANCE_SCALE,
        MAZE_STEP
    }

    private fun pickDiverseSlots(
        worldId: StoryWorldId,
        chapterNumber: Int,
        difficulty: DifficultyLevel,
        sceneCount: Int
    ): List<SceneSlot> {
        if (difficulty == DifficultyLevel.DISCOVERY) {
            val discoverySignature = when (worldId) {
                StoryWorldId.RAINBOW_MEADOW -> listOf(
                    SceneSlot.COLOR_PAINT_FILL, SceneSlot.SHADOW_MATCH, SceneSlot.PAIR_CONNECT, SceneSlot.SPOT_AND_POP,
                    SceneSlot.HOLD_TO_GROW, SceneSlot.SORT_BASKETS, SceneSlot.STACK_BUILD, SceneSlot.TRACE_PATH,
                    SceneSlot.MEMORY_MATCH, SceneSlot.FLOATING_CATCH, SceneSlot.TAP_REVEAL, SceneSlot.MUSICAL_JAM
                )
                StoryWorldId.CORAL_LAGOON -> listOf(
                    SceneSlot.SHADOW_MATCH, SceneSlot.SORT_BASKETS, SceneSlot.PATTERN_COMPLETE, SceneSlot.COLOR_PAINT_FILL,
                    SceneSlot.MEMORY_MATCH, SceneSlot.SPOT_AND_POP, SceneSlot.TRACE_PATH, SceneSlot.STACK_BUILD,
                    SceneSlot.BRUSH_REVEAL, SceneSlot.PEEK_A_BOO, SceneSlot.FEED_BUDDY, SceneSlot.FLOATING_CATCH
                )
                StoryWorldId.ENCHANTED_FOREST -> listOf(
                    SceneSlot.HOLD_TO_GROW, SceneSlot.SHADOW_MATCH, SceneSlot.MAZE_STEP, SceneSlot.BRUSH_REVEAL,
                    SceneSlot.TRACE_PATH, SceneSlot.MEMORY_MATCH, SceneSlot.SPOT_AND_POP, SceneSlot.COLOR_PAINT_FILL,
                    SceneSlot.PEEK_A_BOO, SceneSlot.FEED_BUDDY, SceneSlot.TAP_REVEAL, SceneSlot.SEQUENCE_ORDER
                )
                StoryWorldId.CLOUD_KINGDOM -> listOf(
                    SceneSlot.SORT_BASKETS, SceneSlot.COLOR_PAINT_FILL, SceneSlot.PAIR_CONNECT, SceneSlot.HOLD_TO_GROW,
                    SceneSlot.STACK_BUILD, SceneSlot.BRUSH_REVEAL, SceneSlot.MEMORY_MATCH, SceneSlot.SPOT_AND_POP,
                    SceneSlot.FLOATING_CATCH, SceneSlot.SEQUENCE_ORDER, SceneSlot.TAP_REVEAL, SceneSlot.PEEK_A_BOO
                )
                StoryWorldId.STAR_GALAXY -> listOf(
                    SceneSlot.HOLD_TO_GROW, SceneSlot.TRACE_PATH, SceneSlot.MAZE_STEP, SceneSlot.SORT_BASKETS,
                    SceneSlot.COLOR_PAINT_FILL, SceneSlot.TAP_REVEAL, SceneSlot.MEMORY_MATCH, SceneSlot.SPOT_AND_POP,
                    SceneSlot.BRUSH_REVEAL, SceneSlot.STACK_BUILD, SceneSlot.FLOATING_CATCH, SceneSlot.FEED_BUDDY
                )
                StoryWorldId.DINO_VALLEY -> listOf(
                    SceneSlot.SHADOW_MATCH, SceneSlot.HOLD_TO_GROW, SceneSlot.BALANCE_SCALE, SceneSlot.SORT_BASKETS,
                    SceneSlot.BRUSH_REVEAL, SceneSlot.STACK_BUILD, SceneSlot.SPOT_AND_POP, SceneSlot.PEEK_A_BOO,
                    SceneSlot.TRACE_PATH, SceneSlot.MEMORY_MATCH, SceneSlot.FEED_BUDDY, SceneSlot.TAP_REVEAL
                )
                StoryWorldId.MUSIC_TOWN -> listOf(
                    SceneSlot.MUSICAL_JAM, SceneSlot.HOLD_TO_GROW, SceneSlot.PATTERN_COMPLETE, SceneSlot.SHADOW_MATCH,
                    SceneSlot.MELODY_ECHO, SceneSlot.TRACE_PATH, SceneSlot.SPOT_AND_POP, SceneSlot.COLOR_PAINT_FILL,
                    SceneSlot.STACK_BUILD, SceneSlot.MEMORY_MATCH, SceneSlot.BRUSH_REVEAL, SceneSlot.FLOATING_CATCH
                )
                StoryWorldId.SWEET_BAKERY -> listOf(
                    SceneSlot.COLOR_PAINT_FILL, SceneSlot.SORT_BASKETS, SceneSlot.BALANCE_SCALE, SceneSlot.HOLD_TO_GROW,
                    SceneSlot.STACK_BUILD, SceneSlot.BRUSH_REVEAL, SceneSlot.FEED_BUDDY, SceneSlot.MEMORY_MATCH,
                    SceneSlot.SPOT_AND_POP, SceneSlot.TRACE_PATH, SceneSlot.SEQUENCE_ORDER, SceneSlot.TAP_REVEAL
                )
                StoryWorldId.SUNNY_FARM -> listOf(
                    SceneSlot.PEEK_A_BOO, SceneSlot.PAIR_CONNECT, SceneSlot.FEED_BUDDY, SceneSlot.HOLD_TO_GROW,
                    SceneSlot.PATTERN_COMPLETE, SceneSlot.SORT_BASKETS, SceneSlot.TAP_REVEAL, SceneSlot.SHADOW_MATCH,
                    SceneSlot.MAZE_STEP, SceneSlot.FLOATING_CATCH, SceneSlot.BRUSH_REVEAL, SceneSlot.COLOR_PAINT_FILL
                )
                StoryWorldId.ARCTIC_ICE -> listOf(
                    SceneSlot.TRACE_PATH, SceneSlot.PATTERN_COMPLETE, SceneSlot.MAZE_STEP, SceneSlot.SPOT_AND_POP,
                    SceneSlot.PEEK_A_BOO, SceneSlot.BALANCE_SCALE, SceneSlot.SHADOW_MATCH, SceneSlot.HOLD_TO_GROW,
                    SceneSlot.PAIR_CONNECT, SceneSlot.FLOATING_CATCH, SceneSlot.STACK_BUILD, SceneSlot.MEMORY_MATCH
                )
            }
            val shift = ((chapterNumber - 1) * 5) % discoverySignature.size
            return (0 until sceneCount).map { idx ->
                discoverySignature[(shift + idx) % discoverySignature.size]
            }
        }

        // Adventure (2-3) & Kindergarten (4-5): 12-slot per-world signature keeping >= 5 distinct
        // SceneMechanic classes per 6-scene window and shifting cleanly every chapter.
        val worldSignature = when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> listOf(
                SceneSlot.COLOR_PAINT_FILL, SceneSlot.COLOR_MIX, SceneSlot.PAIR_CONNECT, SceneSlot.SORT_BASKETS,
                SceneSlot.MEMORY_MATCH, SceneSlot.HOLD_TO_GROW, SceneSlot.PATTERN_COMPLETE, SceneSlot.BRUSH_REVEAL,
                SceneSlot.SPOT_AND_POP, SceneSlot.ODD_ONE_OUT, SceneSlot.STACK_BUILD, SceneSlot.FLOATING_CATCH
            )
            StoryWorldId.CORAL_LAGOON -> listOf(
                SceneSlot.SHADOW_MATCH, SceneSlot.VISUAL_MATH, SceneSlot.MAZE_STEP, SceneSlot.COLOR_PAINT_FILL,
                SceneSlot.STACK_BUILD, SceneSlot.HOLD_TO_GROW, SceneSlot.BRUSH_REVEAL, SceneSlot.SPOT_AND_POP,
                SceneSlot.PATTERN_COMPLETE, SceneSlot.SHAPE_OPPOSITE, SceneSlot.MEMORY_MATCH, SceneSlot.SEQUENCE_ORDER
            )
            StoryWorldId.ENCHANTED_FOREST -> listOf(
                SceneSlot.HOLD_TO_GROW, SceneSlot.SOUND_MYSTERY, SceneSlot.MAZE_STEP, SceneSlot.SHADOW_MATCH,
                SceneSlot.BRUSH_REVEAL, SceneSlot.COLOR_PAINT_FILL, SceneSlot.PAIR_CONNECT, SceneSlot.SPOT_AND_POP,
                SceneSlot.MEMORY_MATCH, SceneSlot.ODD_ONE_OUT, SceneSlot.TRACE_PATH, SceneSlot.FEED_BUDDY
            )
            StoryWorldId.CLOUD_KINGDOM -> listOf(
                SceneSlot.SORT_BASKETS, SceneSlot.SHAPE_OPPOSITE, SceneSlot.PAIR_CONNECT, SceneSlot.SHADOW_MATCH,
                SceneSlot.TRACE_PATH, SceneSlot.COLOR_PAINT_FILL, SceneSlot.BALANCE_SCALE, SceneSlot.BRUSH_REVEAL,
                SceneSlot.MEMORY_MATCH, SceneSlot.WORLD_QUEST, SceneSlot.SPOT_AND_POP, SceneSlot.SEQUENCE_ORDER
            )
            StoryWorldId.STAR_GALAXY -> listOf(
                SceneSlot.HOLD_TO_GROW, SceneSlot.VISUAL_MATH, SceneSlot.MAZE_STEP, SceneSlot.COLOR_PAINT_FILL,
                SceneSlot.STACK_BUILD, SceneSlot.SORT_BASKETS, SceneSlot.PATTERN_COMPLETE, SceneSlot.SPOT_AND_POP,
                SceneSlot.BRUSH_REVEAL, SceneSlot.SOUND_MYSTERY, SceneSlot.MEMORY_MATCH, SceneSlot.FLOATING_CATCH
            )
            StoryWorldId.DINO_VALLEY -> listOf(
                SceneSlot.SHADOW_MATCH, SceneSlot.ODD_ONE_OUT, SceneSlot.BALANCE_SCALE, SceneSlot.SORT_BASKETS,
                SceneSlot.BRUSH_REVEAL, SceneSlot.COLOR_PAINT_FILL, SceneSlot.MAZE_STEP, SceneSlot.TRACE_PATH,
                SceneSlot.SPOT_AND_POP, SceneSlot.SOUND_MYSTERY, SceneSlot.MEMORY_MATCH, SceneSlot.FEED_BUDDY
            )
            StoryWorldId.MUSIC_TOWN -> listOf(
                SceneSlot.MUSICAL_JAM, SceneSlot.SOUND_MYSTERY, SceneSlot.PATTERN_COMPLETE, SceneSlot.HOLD_TO_GROW,
                SceneSlot.TRACE_PATH, SceneSlot.SORT_BASKETS, SceneSlot.PAIR_CONNECT, SceneSlot.SHADOW_MATCH,
                SceneSlot.SPOT_AND_POP, SceneSlot.ODD_ONE_OUT, SceneSlot.STACK_BUILD, SceneSlot.MELODY_ECHO
            )
            StoryWorldId.SWEET_BAKERY -> listOf(
                SceneSlot.SORT_BASKETS, SceneSlot.ODD_ONE_OUT, SceneSlot.BALANCE_SCALE, SceneSlot.HOLD_TO_GROW,
                SceneSlot.STACK_BUILD, SceneSlot.SHADOW_MATCH, SceneSlot.PATTERN_COMPLETE, SceneSlot.BRUSH_REVEAL,
                SceneSlot.TRACE_PATH, SceneSlot.VISUAL_MATH, SceneSlot.SPOT_AND_POP, SceneSlot.FEED_BUDDY
            )
            StoryWorldId.SUNNY_FARM -> listOf(
                SceneSlot.PAIR_CONNECT, SceneSlot.BALANCE_SCALE, SceneSlot.FEED_BUDDY, SceneSlot.SOUND_MYSTERY,
                SceneSlot.SORT_BASKETS, SceneSlot.PATTERN_COMPLETE, SceneSlot.MAZE_STEP, SceneSlot.VISUAL_MATH,
                SceneSlot.SHADOW_MATCH, SceneSlot.HOLD_TO_GROW, SceneSlot.ODD_ONE_OUT, SceneSlot.STACK_BUILD
            )
            StoryWorldId.ARCTIC_ICE -> listOf(
                SceneSlot.MAZE_STEP, SceneSlot.PATTERN_COMPLETE, SceneSlot.PAIR_CONNECT, SceneSlot.BALANCE_SCALE,
                SceneSlot.TRACE_PATH, SceneSlot.SOUND_MYSTERY, SceneSlot.VISUAL_MATH, SceneSlot.SPOT_AND_POP,
                SceneSlot.SHADOW_MATCH, SceneSlot.MEMORY_MATCH, SceneSlot.FLOATING_CATCH, SceneSlot.ODD_ONE_OUT
            )
        }

        val shift = ((chapterNumber - 1) * 5) % worldSignature.size
        return (0 until sceneCount).map { idx ->
            worldSignature[(shift + idx) % worldSignature.size]
        }
    }

    private fun buildSceneForSlot(
        slot: SceneSlot,
        idPrefix: String,
        worldId: StoryWorldId,
        chapterNumber: Int,
        sceneIndex: Int,
        difficulty: DifficultyLevel,
        rng: Random
    ): StoryScene = when (slot) {
        SceneSlot.PEEK_A_BOO -> WorldSceneBuilders.buildPeekABooScene(idPrefix, worldId, difficulty, rng, chapterNumber)
        SceneSlot.MUSICAL_JAM -> WorldSceneBuilders.buildMusicalJamScene(idPrefix, worldId, difficulty, rng, chapterNumber)
        SceneSlot.TAP_REVEAL -> WorldSceneBuilders.buildTapRevealScene(idPrefix, worldId, difficulty, rng, chapterNumber)
        SceneSlot.FEED_BUDDY -> WorldSceneBuilders.buildFeedBuddyScene(idPrefix, worldId, difficulty, rng, chapterNumber)
        SceneSlot.FLOATING_CATCH -> WorldSceneBuilders.buildFloatingCatchScene(idPrefix, worldId, difficulty, rng, chapterNumber)
        SceneSlot.MELODY_ECHO -> WorldSceneBuilders.buildMelodyEchoScene(idPrefix, worldId, difficulty, rng, chapterNumber)
        SceneSlot.SEQUENCE_ORDER -> WorldSceneBuilders.buildSequenceOrderScene(idPrefix, worldId, rng, chapterNumber)
        SceneSlot.MEMORY_MATCH -> AdvancedSceneBuilders.buildMemoryMatchScene(idPrefix, worldId, difficulty, chapterNumber)
        SceneSlot.STACK_BUILD -> AdvancedSceneBuilders.buildStackBuildScene(idPrefix, worldId, chapterNumber)
        SceneSlot.TRACE_PATH -> AdvancedSceneBuilders.buildTracePathScene(idPrefix, worldId, difficulty, chapterNumber)
        SceneSlot.SPOT_AND_POP -> AdvancedSceneBuilders.buildSpotAndPopScene(idPrefix, worldId, difficulty, chapterNumber)
        SceneSlot.BRUSH_REVEAL -> AdvancedSceneBuilders.buildBrushRevealScene(idPrefix, worldId, difficulty, chapterNumber)
        SceneSlot.SHADOW_MATCH -> MiniGameBuildersPack3.buildShadowMatchScene(idPrefix, worldId, difficulty, chapterNumber)
        SceneSlot.COLOR_PAINT_FILL -> MiniGameBuildersPack3.buildColorPaintFillScene(idPrefix, worldId, difficulty, chapterNumber)
        SceneSlot.SORT_BASKETS -> MiniGameBuildersPack3.buildSortBasketsScene(idPrefix, worldId, difficulty, chapterNumber)
        SceneSlot.HOLD_TO_GROW -> MiniGameBuildersPack3.buildHoldToGrowScene(idPrefix, worldId, difficulty, chapterNumber)
        SceneSlot.COLOR_MIX -> buildColorOrMixingScene(idPrefix, worldId, chapterNumber, difficulty, rng)
        SceneSlot.SOUND_MYSTERY -> buildSoundMysteryScene(idPrefix, worldId, chapterNumber, difficulty, rng)
        SceneSlot.VISUAL_MATH -> buildCountingOrVisualMathScene(idPrefix, worldId, chapterNumber, sceneIndex, difficulty, rng)
        SceneSlot.WORLD_QUEST -> buildWorldQuestScene(idPrefix, worldId, chapterNumber, difficulty, rng)
        SceneSlot.ODD_ONE_OUT -> buildOddOneOutLogicScene(idPrefix, worldId, chapterNumber, difficulty, rng)
        SceneSlot.SHAPE_OPPOSITE -> buildShapeOrOppositeScene(idPrefix, worldId, chapterNumber, difficulty, rng)
        SceneSlot.PATTERN_COMPLETE -> MiniGameBuildersPack4.buildPatternCompleteScene(idPrefix, worldId, difficulty, chapterNumber)
        SceneSlot.PAIR_CONNECT -> MiniGameBuildersPack4.buildPairConnectScene(idPrefix, worldId, difficulty, chapterNumber)
        SceneSlot.BALANCE_SCALE -> MiniGameBuildersPack4.buildBalanceScaleScene(idPrefix, worldId, difficulty, chapterNumber)
        SceneSlot.MAZE_STEP -> MiniGameBuildersPack4.buildMazeStepScene(idPrefix, worldId, difficulty, chapterNumber)
    }

    private fun buildChapterTitle(worldId: StoryWorldId, chapter: Int): LocalizedText {
        val worldThemes = when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> listOf(
                lt("Cascada Curcubeului", "Rainbow Waterfall", "Cascade Arc-en-Ciel", "Cascada Arcoíris", "Regenbogenfall", "Cascata Arcobaleno"),
                lt("Grădina Fluturilor", "Butterfly Meadow", "Jardin des Papillons", "Jardín de Mariposas", "Falterwiese", "Prato delle Farfalle"),
                lt("Atelierul de Pictură", "Color Paint Studio", "Atelier Couleurs", "Taller de Pintura", "Malstudio", "Studio dei Colori"),
                lt("Festivalul Florilor", "Flower Bloom Fest", "Fête des Fleurs", "Festival Floral", "Blumenfest", "Festa dei Fiori"),
                lt("Baloane spre Cer", "Rainbow Balloon Day", "Ballons Magiques", "Globos Mágicos", "Bunte Ballons", "Palloncini Magici"),
                lt("Pensele Fermecate", "Magic Crayon Quest", "Crayons Enchantés", "Lápices Mágicos", "Zauberstifte", "Pastelli Magici")
            )
            StoryWorldId.CORAL_LAGOON -> listOf(
                lt("Comoara din Lagună", "Lagoon Treasure", "Trésor du Lagon", "Tesoro Marino", "Schatz der Lagune", "Tesoro della Laguna"),
                lt("Castelul de Scoici", "Coral Shell Castle", "Château de Corail", "Castillo de Coral", "Korallenschloss", "Castello di Corallo"),
                lt("Bule și Forme", "Bubble Shape Reef", "Récif des Formes", "Arrecife de Formas", "Formenriff", "Barriera delle Forme"),
                lt("Călătoria cu Bărcuța", "Sailboat Voyage", "Voyage en Bateau", "Viaje en Barco", "Segeltour", "Viaggio in Barca"),
                lt("Dansul Balenei", "Happy Whale Splash", "Danse de la Baleine", "Baile de Ballena", "Waltanz", "Danza della Balena"),
                lt("Coroana Caracatiței", "Octopus Gem Crown", "Couronne de Pieuvre", "Corona del Pulpo", "Kraken-Krone", "Corona del Polpo")
            )
            StoryWorldId.ENCHANTED_FOREST -> listOf(
                lt("Prietenii din Pădure", "Forest Friends", "Amis de la Forêt", "Amigos del Bosque", "Waldfreunde", "Amici del Bosco"),
                lt("Ciupercuța Fermecată", "Mushroom Hollow", "Bois Champignon", "Claro de Setas", "Pilzlichtung", "Radura dei Funghi"),
                lt("Zborul Albinuței", "Honeybee Trail", "Sentier du Miel", "Ruta de la Miel", "Bienenpfad", "Sentiero del Miele"),
                lt("Noaptea Bufniței", "Wise Owl Hollow", "Chêne du Hibou", "Roble del Búho", "Eulenbaum", "Quercia del Gufo"),
                lt("Picnic cu Ghinde", "Acorn Bear Picnic", "Pique-Nique Ours", "Picnic del Oso", "Bärenpicknick", "Picnic dell'Orso"),
                lt("Concert lângă Pârâu", "Brookside Choir", "Chœur du Ruisseau", "Coro del Arroyo", "Bachkonzert", "Coro del Ruscello")
            )
            StoryWorldId.CLOUD_KINGDOM -> listOf(
                lt("Ziua din Regat", "Cloud Castle Day", "Journée des Nuages", "Día en Nubes", "Tag im Wolkenreich", "Giorno tra le Nuvole"),
                lt("Fulgi și Umbrele", "Umbrellas & Snowflakes", "Pluie et Flocons", "Paraguas y Copos", "Schirme & Flocken", "Ombrelli e Fiocchi"),
                lt("Dimineața Veselă", "Sunny Routine Time", "Matin Joyeux", "Mañana Alegre", "Froher Morgen", "Mattina Allegra"),
                lt("Noaptea Poveștilor", "Storybook Bedtime", "Nuit des Contes", "Noche de Cuentos", "Geschichten-Nacht", "Notte di Fiabe"),
                lt("Castelul din Zăpadă", "Fluffy Cloud Peaks", "Sommets Coton", "Cumbres de Nube", "Wolkenburgen", "Cime di Nuvole"),
                lt("Emoții Senine", "Bright Sky Feelings", "Émotions du Ciel", "Emociones Claras", "Himmelsgefühle", "Emozioni del Cielo")
            )
            StoryWorldId.STAR_GALAXY -> listOf(
                lt("Aventura Rachetei", "Rocket Liftoff!", "Décollage Spatial", "Despegue Espacial", "Raketenabflug", "Decollo Spaziale"),
                lt("Inelele lui Saturn", "Saturn Ring Tour", "Anneaux de Saturne", "Anillos de Saturno", "Saturns Ringe", "Anelli di Saturno"),
                lt("Planeta Extraterestră", "Alien Buddy Planet", "Planète des Aliens", "Planeta Alien", "Alien-Planet", "Pianeta degli Alieni"),
                lt("Ploaia de Comete", "Comet Shower Ride", "Pluie de Comètes", "Lluvia de Cometas", "Kometenregen", "Pioggia di Comete"),
                lt("Stația OZN Magică", "UFO Sky Station", "Station OVNI", "Estación OVNI", "Ufo-Station", "Stazione UFO"),
                lt("Casca de Explorator", "Astronaut Star Quest", "Quête d'Astronaute", "Misión Astronauta", "Astronauten-Tour", "Missione Astronauta")
            )
            StoryWorldId.DINO_VALLEY -> listOf(
                lt("Valea Ouălor Dino", "Dino Egg Hatchery", "Vallée des Œufs", "Valle de Huevos", "Dino-Eier-Tal", "Valle delle Uova"),
                lt("Urmele din Junglă", "Giant Footprint Trail", "Pistes Géantes", "Huellas Gigantes", "Riesenspuren", "Orme Giganti"),
                lt("Vulcanul Prietenos", "Happy Volcano Park", "Volcan Joyeux", "Volcán Alegre", "Freundlicher Vulkan", "Vulcano Allegro"),
                lt("Oaza Palmierilor", "Longneck Palm Feast", "Oasis des Palmiers", "Oasis Palmeras", "Palmenoase", "Oasi delle Palme"),
                lt("Comoara Chihlimbar", "Golden Amber Cave", "Grotte d'Ambre", "Cueva de Ámbar", "Bernsteinhöhle", "Grotta d'Ambra"),
                lt("Ziua Puiului T-Rex", "T-Rex Playground", "Jeux du T-Rex", "Parque T-Rex", "T-Rex-Spielplatz", "Parco di T-Rex")
            )
            StoryWorldId.MUSIC_TOWN -> listOf(
                lt("Marea Orchestră", "Grand Town Band", "Grand Orchestre", "Gran Banda", "Stadtorchester", "Grande Orchestra"),
                lt("Trenul Melodiilor", "Choo-Choo Song Line", "Train des Notes", "Tren Musical", "Melodiezug", "Treno delle Note"),
                lt("Concertul de Chitară", "Sunny Guitar Plaza", "Place de la Guitare", "Plaza Guitarra", "Gitarrenplatz", "Piazza Chitarra"),
                lt("Fanfara de Aur", "Golden Brass Parade", "Fanfare Dorée", "Desfile Dorado", "Goldene Parade", "Fanfara d'Oro"),
                lt("Xilofonul Curcubeu", "Rainbow Bells Hall", "Salle Xylophone", "Sala Xilófono", "Xylophon-Saal", "Sala Xilofono"),
                lt("Cursa Mașinuțelor", "Beep-Beep Rhythm", "Course en Rythme", "Carrera Sonora", "Rhythmus-Fahrt", "Corsa Sonora")
            )
            StoryWorldId.SWEET_BAKERY -> listOf(
                lt("Brioșele Magice", "Cupcake Wonderland", "Pays des Cupcakes", "Reino Cupcake", "Cupcake-Wunderland", "Regno dei Cupcake"),
                lt("Livada cu Fructe", "Sweet Fruit Tart", "Tarte aux Fruits", "Tarta Frutal", "Obsttorten-Tag", "Torta alla Frutta"),
                lt("Parada Gogoșilor", "Sprinkle Donut Fest", "Fête des Beignets", "Fiesta Rosquillas", "Donut-Fest", "Festa delle Ciambelle"),
                lt("Fabrica de Înghețată", "Ice Cream Parlor", "Palais de Glace", "Heladería Mágica", "Eisdiele", "Gelateria Magica"),
                lt("Tortul Surpriză", "Party Cake Bakery", "Boulangerie Fête", "Pastel de Fiesta", "Festbäckerei", "Torta a Sorpresa"),
                lt("Acadele în Spirală", "Candy Swirl Corner", "Coin des Sucettes", "Rincón Dulce", "Lutscher-Ecke", "Angolo Lecca-Lecca")
            )
            StoryWorldId.SUNNY_FARM -> listOf(
                lt("Dimineața la Hambar", "Sunny Barn Morning", "Matin à la Ferme", "Mañana en Granja", "Sonnige Scheune", "Mattina in Fattoria"),
                lt("Tractorul Harnic", "Red Tractor Harvest", "Récolte Tracteur", "Cosecha Tractor", "Traktor-Ernte", "Raccolto Trattore"),
                lt("Grădina cu Morcovi", "Carrot Patch Trail", "Jardin Carottes", "Huerto Zanahorias", "Möhrenbeet", "Orto di Carote"),
                lt("Livezi cu Mere", "Orchard Apple Day", "Verger de Pommes", "Manzanal Alegre", "Apfelgarten", "Meleto Allegro"),
                lt("Văcuța și Oița", "Meadow Grazing Pal", "Pré des Moutons", "Prado de Granja", "Bauernwiese", "Prato della Mucca"),
                lt("Puișorii Veseli", "Barnyard Peep Fest", "Fête des Poussins", "Fiesta Pollitos", "Kükenfest", "Festa dei Pulcini")
            )
            StoryWorldId.ARCTIC_ICE -> listOf(
                lt("Satul de Igluuri", "Sparkling Igloo Bay", "Baie des Iglous", "Bahía de Iglús", "Iglu-Bucht", "Baia degli Igloo"),
                lt("Derdeluș cu Sania", "Snowy Sled Race", "Course en Luge", "Carrera Trineo", "Schlittenrennen", "Corsa in Slitta"),
                lt("Ursul Polar și Foca", "Iceberg Buddies", "Amis des Glaces", "Amigos Polares", "Eis-Freunde", "Amici del Ghiaccio"),
                lt("Dansul Pinguinilor", "Penguin Parade", "Défilé Pingouins", "Desfile Pingüinos", "Pinguin-Parade", "Parata Pinguini"),
                lt("Mănuși Călduroase", "Cozy Mitten Camp", "Camp des Moufles", "Campamento Polar", "Kuschel-Lager", "Campo Caldo"),
                lt("Aurora de Cristale", "Aurora Crystal Trail", "Aurore Boréale", "Aurora Cristal", "Polarlicht-Pfad", "Aurora Cristallina")
            )
        }
        val picked = worldThemes[(chapter - 1) % worldThemes.size]
        val cycleSuffix = if (chapter > worldThemes.size) " (${(chapter - 1) / worldThemes.size + 1})" else ""
        return lt(
            "Cap. $chapter: ${picked.ro}$cycleSuffix",
            "Ch. $chapter: ${picked.en}$cycleSuffix",
            "Ch. $chapter : ${picked.fr}$cycleSuffix",
            "Cap. $chapter: ${picked.es}$cycleSuffix",
            "Kap. $chapter: ${picked.de}$cycleSuffix",
            "Cap. $chapter: ${picked.it}$cycleSuffix"
        )
    }

    private fun buildChapterSubtitle(chapter: Int, residentName: LocalizedText): LocalizedText {
        return lt(
            "Capitolul $chapter • Cu ${residentName.ro}",
            "Chapter $chapter • With ${residentName.en}",
            "Chapitre $chapter • Avec ${residentName.fr}",
            "Capítulo $chapter • Con ${residentName.es}",
            "Kapitel $chapter • Mit ${residentName.de}",
            "Capitolo $chapter • Con ${residentName.it}"
        )
    }

    private fun buildColorOrMixingScene(
        idPrefix: String,
        worldId: StoryWorldId,
        chapterNumber: Int,
        difficulty: DifficultyLevel,
        rng: Random
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val worldItems = StoryVocabulary.itemsForWorld(worldId)
        val worldKind = worldItems[(chapterNumber - 1) % worldItems.size].kind

        if (difficulty == DifficultyLevel.KINDERGARTEN) {
            data class MixRecipe(val c1: ColorEntry, val c2: ColorEntry, val result: ColorEntry)
            val red = StoryVocabulary.colors[0]
            val blue = StoryVocabulary.colors[1]
            val yellow = StoryVocabulary.colors[2]
            val green = StoryVocabulary.colors[3]
            val orange = StoryVocabulary.colors[4]
            val purple = StoryVocabulary.colors[5]
            val teal = StoryVocabulary.colors[7]

            val recipes = listOf(
                MixRecipe(red, yellow, orange),
                MixRecipe(blue, yellow, green),
                MixRecipe(red, blue, purple),
                MixRecipe(blue, green, teal)
            )
            val recipe = recipes[(chapterNumber - 1) % recipes.size]
            val distractors = StoryVocabulary.colors.filter { it.id != recipe.result.id }.shuffled(rng).take(3)
            val options = (listOf(recipe.result) + distractors).shuffled(rng)

            return StoryScene(
                sceneId = idPrefix,
                chapterTitle = when ((chapterNumber - 1) % 3) {
                    0 -> lt("Alchimia Culorilor", "Color Magic Lab", "Magie des Couleurs", "Magia de Colores", "Farbenzauber", "Magia dei Colori")
                    1 -> lt("Culori Noi!", "New Shades Quest", "Nouvelles Couleurs", "Nuevos Colores", "Neue Farben", "Nuovi Colori")
                    else -> lt("Curcubeul Secret", "Color Blend Challenge", "Mélange Magique", "Mezcla Mágica", "Farbmischung", "Mix dei Colori")
                },
                narration = lt(
                    "Amestecăm ${recipe.c1.name.ro.uppercase()} + ${recipe.c2.name.ro.uppercase()}! Ce culoare obținem?",
                    "Mix ${recipe.c1.name.en.uppercase()} + ${recipe.c2.name.en.uppercase()}! What color do we get?",
                    "Mélange ${recipe.c1.name.fr.uppercase()} + ${recipe.c2.name.fr.uppercase()} !",
                    "Mezcla ${recipe.c1.name.es.uppercase()} + ${recipe.c2.name.es.uppercase()}!",
                    "Mische ${recipe.c1.name.de.uppercase()} + ${recipe.c2.name.de.uppercase()}!",
                    "Mescola ${recipe.c1.name.it.uppercase()} + ${recipe.c2.name.it.uppercase()}! Che colore esce?"
                ),
                celebrationText = lt(
                    "Bravo! Face ${recipe.result.name.ro.uppercase()}!",
                    "Yes! It makes ${recipe.result.name.en.uppercase()}!",
                    "Oui ! C'est ${recipe.result.name.fr.uppercase()} !",
                    "¡Sí! ¡Es ${recipe.result.name.es.uppercase()}!",
                    "Ja! Das gibt ${recipe.result.name.de.uppercase()}!",
                    "Bravo! Fa ${recipe.result.name.it.uppercase()}!"
                ),
                visualClue = VisualClue.ColorMix(recipe.c1.color, recipe.c2.color),
                props = options.mapIndexed { idx, col ->
                    StoryProp(
                        id = "${idPrefix}_$idx",
                        visualKind = worldKind,
                        tintColor = col.color,
                        secondaryColor = col.secondary,
                        label = col.name,
                        spokenPhrase = col.name,
                        soundCue = if (col.id == recipe.result.id) SoundCue.CHIME else SoundCue.BOING,
                        isTarget = col.id == recipe.result.id
                    )
                }
            )
        } else {
            val rotatedColors = StoryVocabulary.colors.drop((chapterNumber - 1) % StoryVocabulary.colors.size) +
                StoryVocabulary.colors.take((chapterNumber - 1) % StoryVocabulary.colors.size)
            val chosenColors = listOf(rotatedColors.first()) + rotatedColors.drop(1).shuffled(rng).take(2)
            val target = chosenColors.first()
            val options = chosenColors.shuffled(rng)
            return StoryScene(
                sceneId = idPrefix,
                chapterTitle = when ((chapterNumber - 1) % 3) {
                    0 -> lt("Vânătoarea de Culori", "Color Quest", "Quête Couleur", "Busca el Color", "Farbensuche", "Caccia ai Colori")
                    1 -> lt("Alege Culoarea!", "Color Spotter", "Trouve la Couleur", "Elige el Color", "Farbenfinder", "Scegli il Colore")
                    else -> lt("Nuanța lui ${resident.name.ro}", "${resident.name.en}'s Hue", "Couleur de ${resident.name.fr}", "Color de ${resident.name.es}", "${resident.name.de}s Farbe", "Colore di ${resident.name.it}")
                },
                narration = lt(
                    "${resident.name.ro} are nevoie de culoarea ${target.name.ro.uppercase()}! O găsești?",
                    "${resident.name.en} needs ${target.name.en.uppercase()}! Can you tap it?",
                    "${resident.name.fr} cherche la couleur ${target.name.fr.uppercase()} !",
                    "¡${resident.name.es} busca el color ${target.name.es.uppercase()}!",
                    "${resident.name.de} sucht ${target.name.de.uppercase()}!",
                    "${resident.name.it} cerca il colore ${target.name.it.uppercase()}! Lo trovi?"
                ),
                celebrationText = lt(
                    "Super! Ai ales ${target.name.ro}!",
                    "Awesome! You picked ${target.name.en}!",
                    "Bravo ! ${target.name.fr} !",
                    "¡Genial! ¡${target.name.es}!",
                    "Klasse! ${target.name.de}!",
                    "Super! Hai scelto ${target.name.it}!"
                ),
                visualClue = VisualClue.TargetSwatch(target.color),
                props = options.mapIndexed { idx, col ->
                    StoryProp(
                        id = "${idPrefix}_$idx",
                        visualKind = worldKind,
                        tintColor = col.color,
                        secondaryColor = col.secondary,
                        label = col.name,
                        spokenPhrase = col.name,
                        soundCue = if (col.id == target.id) SoundCue.CHIME else SoundCue.POP,
                        isTarget = col.id == target.id
                    )
                }
            )
        }
    }

    private fun buildSoundMysteryScene(
        idPrefix: String,
        worldId: StoryWorldId,
        chapterNumber: Int,
        difficulty: DifficultyLevel,
        rng: Random
    ): StoryScene {
        val worldItems = StoryVocabulary.itemsForWorld(worldId)
        val rawDistinct = worldItems.distinctBy { it.cue }
        val nonGeneric = rawDistinct.filter { it.cue !in setOf(SoundCue.POP, SoundCue.BOING, SoundCue.CHIME) }
        val distinctCuePool = if (nonGeneric.size >= 3) nonGeneric else rawDistinct
        val shift = ((chapterNumber - 1) * 2).mod(distinctCuePool.size)
        val rotated = distinctCuePool.drop(shift) + distinctCuePool.take(shift)
        val requested = if (difficulty == DifficultyLevel.KINDERGARTEN) 4 else 3
        val picks = rotated.take(minOf(requested, rotated.size))
        val target = picks.first()
        val options = picks.shuffled(rng)

        val title = when ((chapterNumber - 1) % 3) {
            0 -> lt("Sunetul Secret", "Mystery Sound", "Son Mystère", "Sonido Secreto", "Geheimer Ton", "Suono Segreto")
            1 -> lt("Cine Cântă Așa?", "Who Makes This Sound?", "Qui Fait Ce Bruit ?", "¿Quién Suena Así?", "Wer Klingt So?", "Chi Fa Questo Suono?")
            else -> lt("Detectivul de Sunete", "Sound Detective", "Détective Sonore", "Detective Sonoro", "Klang-Detektiv", "Detective dei Suoni")
        }

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = title,
            narration = lt(
                "Apasă pe difuzor și ghicește cine face acest sunet amuzant!",
                "Tap the speaker button and guess who makes this funny sound!",
                "Écoute le son secret et trouve qui le fait !",
                "¡Escucha el sonido secreto y adivina quién es!",
                "Hör genau hin und finde heraus, wer so klingt!",
                "Tocca l'altoparlante e indovina chi fa questo suono buffo!"
            ),
            celebrationText = lt(
                "Exact! Era ${target.label.ro}!",
                "Spot on! It was ${target.label.en}!",
                "Bravo ! C'était ${target.label.fr} !",
                "¡Exacto! ¡Era ${target.label.es}!",
                "Genau! Das war ${target.label.de}!",
                "Esatto! Era ${target.label.it}!"
            ),
            visualClue = VisualClue.SoundMystery(target.cue),
            props = options.mapIndexed { idx, item ->
                StoryProp(
                    id = "${idPrefix}_$idx",
                    visualKind = item.kind,
                    tintColor = item.primary,
                    secondaryColor = item.secondary,
                    label = item.label,
                    spokenPhrase = item.phrase,
                    soundCue = item.cue,
                    isTarget = item.id == target.id
                )
            }
        )
    }

    private fun buildCountingOrVisualMathScene(
        idPrefix: String,
        worldId: StoryWorldId,
        chapterNumber: Int,
        sceneIndex: Int,
        difficulty: DifficultyLevel,
        rng: Random
    ): StoryScene {
        val worldItems = StoryVocabulary.itemsForWorld(worldId)
        val propVisualKind = if (worldId == StoryWorldId.CORAL_LAGOON) {
            PropVisualKind.BUBBLE_GROUP
        } else {
            worldItems[(chapterNumber - 1) % worldItems.size].kind
        }
        val emoji = StoryVocabulary.worldEmoji(worldId, chapterNumber + sceneIndex)

        if (difficulty == DifficultyLevel.KINDERGARTEN) {
            val isAdd = (chapterNumber + rng.nextInt(2)) % 2 == 0
            val a = ((chapterNumber + rng.nextInt(4)) % 5) + 1
            val b = if (isAdd) rng.nextInt(1, 5) else rng.nextInt(1, a + 1).coerceAtLeast(1)
            val answer = if (isAdd) (a + b) else (a - b).coerceAtLeast(1)
            val wrongSet = (1..10).filter { it != answer }.shuffled(rng).take(3)
            val numbers = (listOf(answer) + wrongSet).shuffled(rng)
            val opSymbol = if (isAdd) "+" else "-"
            val ansPair = StoryVocabulary.numbers.first { it.first == answer }

            val title = when ((chapterNumber - 1) % 3) {
                0 -> lt("Socoteală cu Povești", "Story Math Magic", "Maths Magiques", "Matemáticas Mágicas", "Rechenzauber", "Matematica Magica")
                1 -> lt("Puzzle cu Numere", "Number Riddle", "Énigme des Chiffres", "Acertijo Numérico", "Zahlenrätsel", "Indovinello Numeri")
                else -> lt("Calcul Rapid", "Quick Count Quest", "Calcul Rapide", "Cuenta Rápida", "Schnellrechnen", "Calcolo Veloce")
            }

            return StoryScene(
                sceneId = idPrefix,
                chapterTitle = title,
                narration = lt(
                    "Privește imaginile! Cât fac $a $opSymbol $b?",
                    "Look at the pictures! What is $a $opSymbol $b?",
                    "Regarde les images ! Combien font $a $opSymbol $b ?",
                    "¡Mira los dibujos! ¿Cuánto es $a $opSymbol $b?",
                    "Schau hin! Was ist $a $opSymbol $b?",
                    "Guarda le immagini! Quanto fa $a $opSymbol $b?"
                ),
                celebrationText = lt(
                    "Genial! $a $opSymbol $b = ${ansPair.first} (${ansPair.second.ro})!",
                    "Brilliant! $a $opSymbol $b = ${ansPair.first} (${ansPair.second.en})!",
                    "Bravo ! $a $opSymbol $b = ${ansPair.first} !",
                    "¡Genial! ¡$a $opSymbol $b = ${ansPair.first}!",
                    "Super! $a $opSymbol $b = ${ansPair.first}!",
                    "Geniale! $a $opSymbol $b = ${ansPair.first} (${ansPair.second.it})!"
                ),
                visualClue = VisualClue.VisualMath(a, b, isAdd, emoji),
                props = numbers.mapIndexed { idx, n ->
                    val pair = StoryVocabulary.numbers.first { it.first == n }
                    val col = StoryVocabulary.colors[n % StoryVocabulary.colors.size]
                    StoryProp(
                        id = "${idPrefix}_$idx",
                        visualKind = propVisualKind,
                        tintColor = col.color,
                        secondaryColor = col.secondary,
                        label = lt("$n", "$n", "$n", "$n", "$n", "$n"),
                        spokenPhrase = pair.second,
                        countBadge = n,
                        soundCue = if (n == answer) SoundCue.CHIME else SoundCue.POP,
                        isTarget = n == answer
                    )
                }
            )
        } else {
            val targetNum = ((chapterNumber - 1) % 5) + 1
            val wrongs = (1..5).filter { it != targetNum }.shuffled(rng).take(2)
            val choices = (listOf(targetNum) + wrongs).shuffled(rng)
            val ansPair = StoryVocabulary.numbers.first { it.first == targetNum }

            val title = when ((chapterNumber - 1) % 3) {
                0 -> lt("Numărăm Împreună", "Count Together", "Comptons Ensemble", "Contemos Juntos", "Zusammen Zählen", "Contiamo Insieme")
                1 -> lt("Vânătoarea de Cifre", "Number Finder", "Chasse aux Chiffres", "Busca el Número", "Zahlensuche", "Caccia ai Numeri")
                else -> lt("Câți Prieteni Sunt?", "How Many?", "Combien y en a-t-il ?", "¿Cuántos Hay?", "Wie Viele?", "Quanti Sono?")
            }

            return StoryScene(
                sceneId = idPrefix,
                chapterTitle = title,
                narration = lt(
                    "Numără $emoji și atinge numărul $targetNum (${ansPair.second.ro})!",
                    "Count the $emoji and tap number $targetNum (${ansPair.second.en})!",
                    "Compte les $emoji et touche $targetNum !",
                    "¡Cuenta $emoji y toca el número $targetNum!",
                    "Zähle die $emoji und tippe $targetNum!",
                    "Conta i $emoji e tocca il numero $targetNum (${ansPair.second.it})!"
                ),
                celebrationText = lt(
                    "Bravo! Sunt $targetNum!",
                    "Yay! That's $targetNum!",
                    "Super ! C'est $targetNum !",
                    "¡Bravo! ¡Son $targetNum!",
                    "Toll! Das sind $targetNum!",
                    "Bravo! Sono $targetNum!"
                ),
                visualClue = VisualClue.VisualMath(targetNum, 0, true, emoji),
                props = choices.mapIndexed { idx, n ->
                    val pair = StoryVocabulary.numbers.first { it.first == n }
                    val col = StoryVocabulary.colors[n % StoryVocabulary.colors.size]
                    StoryProp(
                        id = "${idPrefix}_$idx",
                        visualKind = propVisualKind,
                        tintColor = col.color,
                        secondaryColor = col.secondary,
                        label = lt("$n", "$n", "$n", "$n", "$n", "$n"),
                        spokenPhrase = pair.second,
                        countBadge = n,
                        soundCue = if (n == targetNum) SoundCue.CHIME else SoundCue.POP,
                        isTarget = n == targetNum
                    )
                }
            )
        }
    }

    private fun buildWorldQuestScene(
        idPrefix: String,
        worldId: StoryWorldId,
        chapterNumber: Int,
        difficulty: DifficultyLevel,
        rng: Random
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val worldItems = StoryVocabulary.itemsForWorld(worldId)
        val shift = ((chapterNumber - 1) * 2).mod(worldItems.size)
        val rotated = worldItems.drop(shift) + worldItems.take(shift)
        val count = if (difficulty == DifficultyLevel.KINDERGARTEN) 4 else 3
        val picks = rotated.distinctBy { it.kind }.take(minOf(count, rotated.size))
        val target = picks.first()
        val options = picks.shuffled(rng)

        val title = when ((chapterNumber - 1) % 3) {
            0 -> lt("Misiunea lui ${resident.name.ro}", "${resident.name.en}'s Mission", "Mission de ${resident.name.fr}", "Misión de ${resident.name.es}", "${resident.name.de}s Mission", "Missione di ${resident.name.it}")
            1 -> lt("Căutare în Lume", "World Treasure Hunt", "Chasse au Trésor", "Búsqueda Mágica", "Schatzsuche", "Caccia al Tesoro")
            else -> lt("Surpriza Aventurii", "Adventure Pick", "Choix d'Aventure", "Reto Mágico", "Abenteuer-Wahl", "Sfida Magica")
        }

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = title,
            narration = lt(
                "Ajută-l pe ${resident.name.ro}! Atinge ${target.label.ro.uppercase()}!",
                "Help ${resident.name.en}! Tap ${target.label.en.uppercase()}!",
                "Aide ${resident.name.fr} ! Touche ${target.label.fr.uppercase()} !",
                "¡Ayuda a ${resident.name.es}! ¡Toca ${target.label.es.uppercase()}!",
                "Hilf ${resident.name.de}! Tippe auf ${target.label.de.uppercase()}!",
                "Aiuta ${resident.name.it}! Tocca ${target.label.it.uppercase()}!"
            ),
            celebrationText = target.phrase,
            props = options.mapIndexed { idx, item ->
                StoryProp(
                    id = "${idPrefix}_$idx",
                    visualKind = item.kind,
                    tintColor = item.primary,
                    secondaryColor = item.secondary,
                    label = item.label,
                    spokenPhrase = item.phrase,
                    soundCue = item.cue,
                    isTarget = item.id == target.id
                )
            }
        )
    }

    private fun buildOddOneOutLogicScene(
        idPrefix: String,
        worldId: StoryWorldId,
        chapterNumber: Int,
        difficulty: DifficultyLevel,
        rng: Random
    ): StoryScene {
        val pair = StoryVocabulary.worldOddOneOutPair(worldId, chapterNumber - 1)
        val normalCount = minOf(if (difficulty == DifficultyLevel.KINDERGARTEN) 3 else 2, pair.first.size)
        val normals = pair.first.shuffled(rng).take(normalCount)
        val intruder = pair.second.shuffled(rng).first()
        val options = (normals + intruder).shuffled(rng)

        val title = when ((chapterNumber - 1) % 3) {
            0 -> lt("Cine s-a rătăcit?", "Find the Intruder!", "Qui est différent ?", "¿Quién no encaja?", "Wer passt nicht?", "Chi è diverso?")
            1 -> lt("Jocul de Logică", "Spot the Odd One", "Trouve l'Intrus", "Encuentra el Intruso", "Logik-Rätsel", "Trova l'Intruso")
            else -> lt("Găsește Perechea Străină", "Which Is Different?", "Lequel est Unique ?", "¿Cuál es Diferente?", "Was ist Anders?", "Qual è Diverso?")
        }

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = title,
            narration = lt(
                "Un element nu face parte din grup! Îl găsești?",
                "One doesn't belong in this group! Can you spot it?",
                "Un objet est différent des autres ! Lequel ?",
                "¡Uno no pertenece a este grupo! ¿Cuál es?",
                "Eins passt nicht in diese Gruppe! Welches?",
                "Uno non appartiene a questo gruppo! Qual è?"
            ),
            celebrationText = lt(
                "Istețule! ${intruder.label.ro} era diferit!",
                "Smart! ${intruder.label.en} was the odd one out!",
                "Bien vu ! C'était ${intruder.label.fr} !",
                "¡Listo! ¡Era ${intruder.label.es}!",
                "Schlau! Das war ${intruder.label.de}!",
                "Bravo! Era ${intruder.label.it}!"
            ),
            props = options.mapIndexed { idx, item ->
                StoryProp(
                    id = "${idPrefix}_$idx",
                    visualKind = item.kind,
                    tintColor = item.primary,
                    secondaryColor = item.secondary,
                    label = item.label,
                    spokenPhrase = item.phrase,
                    soundCue = item.cue,
                    isTarget = item.id == intruder.id
                )
            }
        )
    }

    private fun buildShapeOrOppositeScene(
        idPrefix: String,
        worldId: StoryWorldId,
        chapterNumber: Int,
        difficulty: DifficultyLevel,
        rng: Random
    ): StoryScene {
        val variant = (chapterNumber - 1) % 3
        return when (worldId) {
            StoryWorldId.CORAL_LAGOON -> {
                val count = if (difficulty == DifficultyLevel.KINDERGARTEN) 4 else 3
                val shift = ((chapterNumber - 1) * 2).mod(StoryVocabulary.shapes.size)
                val rotated = StoryVocabulary.shapes.drop(shift) + StoryVocabulary.shapes.take(shift)
                val picks = rotated.take(count)
                val target = picks.first()
                StoryScene(
                    sceneId = idPrefix,
                    chapterTitle = when (variant) {
                        0 -> lt("Detectivul de Forme", "Shape Detective", "Détective des Formes", "Detective de Formas", "Formen-Detektiv", "Detective delle Forme")
                        1 -> lt("Formele din Lagună", "Coral Shapes Match", "Formes du Lagon", "Formas Marinas", "Meeresformen", "Forme della Laguna")
                        else -> lt("Cheia Geometrică", "Geometry Reef Key", "Clé Géométrique", "Llave Geométrica", "Geometrie-Schlüssel", "Chiave Geometrica")
                    },
                    narration = lt(
                        "Cheia magică are formă de ${target.label.ro.uppercase()}! O găsești?",
                        "The magic key is a ${target.label.en.uppercase()}! Can you find it?",
                        "La clé magique est un ${target.label.fr.uppercase()} !",
                        "¡La llave mágica es un ${target.label.es.uppercase()}!",
                        "Der Zauberschlüssel ist ein ${target.label.de.uppercase()}!",
                        "La chiave magica è a forma di ${target.label.it.uppercase()}!"
                    ),
                    celebrationText = target.phrase,
                    visualClue = VisualClue.TargetSwatch(target.primary, target.kind),
                    props = picks.shuffled(rng).mapIndexed { idx, shape ->
                        StoryProp(
                            id = "${idPrefix}_$idx",
                            visualKind = shape.kind,
                            tintColor = shape.primary,
                            secondaryColor = shape.secondary,
                            label = shape.label,
                            spokenPhrase = shape.phrase,
                            soundCue = shape.cue,
                            isTarget = shape.id == target.id
                        )
                    }
                )
            }
            StoryWorldId.CLOUD_KINGDOM -> when (variant) {
                0 -> {
                    val pickBig = rng.nextBoolean()
                    val bigProp = StoryProp(
                        "${idPrefix}_big", PropVisualKind.CLOUD_BIG, LearnPurple, LearnBlue,
                        lt("Nor Mare", "Big Cloud", "Gros Nuage", "Nube Grande", "Große Wolke", "Nuvola Grande"),
                        lt("Nor Mare!", "Big Cloud!", "Gros Nuage !", "¡Nube Grande!", "Große Wolke!", "Nuvola Grande!"),
                        soundCue = SoundCue.CHIME, isTarget = pickBig
                    )
                    val smallProp = StoryProp(
                        "${idPrefix}_small", PropVisualKind.CLOUD_SMALL, LearnBlue, LearnTeal,
                        lt("Nor Mic", "Small Cloud", "Petit Nuage", "Nube Pequeña", "Kleine Wolke", "Nuvola Piccola"),
                        lt("Nor Mic!", "Small Cloud!", "Petit Nuage !", "¡Nube Pequeña!", "Kleine Wolke!", "Nuvola Piccola!"),
                        soundCue = SoundCue.POP, isTarget = !pickBig
                    )
                    StoryScene(
                        sceneId = idPrefix,
                        chapterTitle = lt("Mare și Mic", "Big & Small", "Grand et Petit", "Grande y Pequeño", "Groß und Klein", "Grande e Piccolo"),
                        narration = if (pickBig) {
                            lt("Găsește NORUL MARE și pufos!", "Find the BIG fluffy cloud!", "Trouve le GROS nuage !", "¡Encuentra la NUBE GRANDE!", "Finde die GROSSE Wolke!", "Trova la NUVOLA GRANDE!")
                        } else {
                            lt("Găsește NORUL MIC și drăgălaș!", "Find the SMALL cute cloud!", "Trouve le PETIT nuage !", "¡Encuentra la NUBE PEQUEÑA!", "Finde die KLEINE Wolke!", "Trova la NUVOLA PICCOLA!")
                        },
                        celebrationText = lt("Ai ochi ageri!", "Great eyes!", "Bien joué !", "¡Qué buena vista!", "Gut gesehen!", "Ottima vista!"),
                        props = listOf(bigProp, smallProp).shuffled(rng)
                    )
                }
                1 -> {
                    val pickDay = rng.nextBoolean()
                    val sunProp = StoryProp(
                        "${idPrefix}_sun", PropVisualKind.SUN_DAY, LearnYellow, LearnOrange,
                        lt("Ziua", "Daytime", "Jour", "Día", "Tag", "Giorno"),
                        lt("Este zi! Soarele!", "Daytime! Sun!", "Jour ! Soleil !", "¡Día! ¡Sol!", "Tag! Sonne!", "È giorno! Il sole!"),
                        soundCue = SoundCue.CHIME, isTarget = pickDay
                    )
                    val moonProp = StoryProp(
                        "${idPrefix}_moon", PropVisualKind.MOON_NIGHT, LearnPurple, LearnYellow,
                        lt("Noaptea", "Nighttime", "Nuit", "Noche", "Nacht", "Notte"),
                        lt("Este noapte! Luna!", "Nighttime! Moon!", "Nuit ! Lune !", "¡Noche! ¡Luna!", "Nacht! Mond!", "È notte! La luna!"),
                        soundCue = SoundCue.BOING, isTarget = !pickDay
                    )
                    StoryScene(
                        sceneId = idPrefix,
                        chapterTitle = lt("Zi și Noapte", "Day & Night", "Jour et Nuit", "Día y Noche", "Tag und Nacht", "Giorno e Notte"),
                        narration = if (pickDay) {
                            lt("Când ne trezim și ne jucăm la soare, ce este?", "When we wake up and play in the sun, what is it?", "Quand le soleil brille ?", "¿Cuándo sale el sol?", "Wann scheint die Sonne?", "Quando splende il sole, che momento è?")
                        } else {
                            lt("Când dormim și apar stelele, ce este?", "When stars shine and we sleep, what time is it?", "Quand la lune brille ?", "¿Cuándo salen las estrellas?", "Wann leuchten die Sterne?", "Quando brillano le stelle, che momento è?")
                        },
                        celebrationText = lt("Bravo! Perfect!", "Yay! Perfect!", "Bravo ! Parfait !", "¡Bravo! ¡Perfecto!", "Super! Perfekt!", "Bravo! Perfetto!"),
                        props = listOf(sunProp, moonProp).shuffled(rng)
                    )
                }
                else -> {
                    val pickHappy = rng.nextBoolean()
                    val happyProp = StoryProp(
                        "${idPrefix}_hap", PropVisualKind.MOOD_HAPPY, LearnYellow, LearnOrange,
                        lt("Vesel", "Happy", "Joyeux", "Feliz", "Fröhlich", "Felice"),
                        lt("Zâmbet vesel!", "Happy smile!", "Joyeux !", "¡Feliz!", "Fröhlich!", "Felice!"),
                        soundCue = SoundCue.CHIME, isTarget = pickHappy
                    )
                    val sleepyProp = StoryProp(
                        "${idPrefix}_slp", PropVisualKind.MOOD_SLEEPY, LearnPurple, LearnBlue,
                        lt("Somnoros", "Sleepy", "Endormi", "Dormido", "Müde", "Assonnato"),
                        lt("Somnoros!", "Sleepyhead!", "Endormi !", "¡Dormido!", "Müde!", "Assonnato!"),
                        soundCue = SoundCue.BOING, isTarget = !pickHappy
                    )
                    StoryScene(
                        sceneId = idPrefix,
                        chapterTitle = lt("Emoții Oglindă", "Feelings Opposites", "Émotions Opposées", "Emociones Opuestas", "Gefühle-Gegensätze", "Emozioni Opposte"),
                        narration = if (pickHappy) {
                            lt("Cine zâmbește larg și e VESEL?", "Who has a big HAPPY smile?", "Qui est JOYEUX ?", "¿Quién está FELIZ?", "Wer ist FRÖHLICH?", "Chi è FELICE e sorride?")
                        } else {
                            lt("Cine cască încetișor și e SOMNOROS?", "Who has closed eyes and feels SLEEPY?", "Qui est ENDORMI ?", "¿Quién tiene SUEÑO?", "Wer ist MÜDE?", "Chi ha gli occhi chiusi ed è ASSONNATO?")
                        },
                        celebrationText = lt("Ai ghicit emoția!", "You spotted the feeling!", "Bravo !", "¡Acertaste!", "Super erkannt!", "Hai indovinato!"),
                        props = listOf(happyProp, sleepyProp).shuffled(rng)
                    )
                }
            }
            else -> buildWorldQuestScene(idPrefix, worldId, chapterNumber, difficulty, rng)
        }
    }

    fun buildChapterIntro(worldId: StoryWorldId, chapter: Int): LocalizedText {
        val resident = WorldResidents.forWorld(worldId)
        val wNameRo = Localization.worldName(worldId, com.example.model.AppLanguage.RO)
        val wNameEn = Localization.worldName(worldId, com.example.model.AppLanguage.EN)
        val wNameFr = Localization.worldName(worldId, com.example.model.AppLanguage.FR)
        val wNameEs = Localization.worldName(worldId, com.example.model.AppLanguage.ES)
        val wNameDe = Localization.worldName(worldId, com.example.model.AppLanguage.DE)
        val wNameIt = Localization.worldName(worldId, com.example.model.AppLanguage.IT)
        return lt(
            "În Capitolul $chapter din $wNameRo, ${resident.name.ro} pornește într-o poveste lungă cu 6 provocări magice și multe surprize!",
            "In Chapter $chapter of $wNameEn, ${resident.name.en} sets out on a playful 6-part story filled with magic & teamwork!",
            "Dans le Chapitre $chapter de $wNameFr, ${resident.name.fr} vit une belle histoire en 6 étapes magiques !",
            "En el Capítulo $chapter de $wNameEs, ${resident.name.es} vive un cuento alegre con 6 aventuras mágicas.",
            "In Kapitel $chapter von $wNameDe erlebt ${resident.name.de} ein buntes Märchen mit 6 zauberhaften Aufgaben!",
            "Nel Capitolo $chapter di $wNameIt, ${resident.name.it} parte per una storia in 6 magiche tappe!"
        )
    }

    fun enrichSceneDescription(scene: StoryScene, worldId: StoryWorldId, sceneOrder: Int): StoryScene {
        if (scene.storyDescription != null) return scene
        val resident = WorldResidents.forWorld(worldId)
        val desc = when ((sceneOrder - 1) % 3) {
            0 -> lt(
                "Pasul $sceneOrder: ${resident.name.ro} privește curios către «${scene.chapterTitle.ro}» și te invită să descoperiți împreună magia.",
                "Step $sceneOrder: ${resident.name.en} smiles curiously at “${scene.chapterTitle.en}” and invites you to explore together.",
                "Étape $sceneOrder : ${resident.name.fr} découvre « ${scene.chapterTitle.fr} » avec toi !",
                "Paso $sceneOrder: ${resident.name.es} explora contigo «${scene.chapterTitle.es}» lleno de alegría.",
                "Schritt $sceneOrder: ${resident.name.de} entdeckt mit dir „${scene.chapterTitle.de}“ voller Staunen!",
                "Tappa $sceneOrder: ${resident.name.it} scopre insieme a te «${scene.chapterTitle.it}» con gioia!"
            )
            1 -> lt(
                "Povestea continuă! Alături de ${resident.name.ro}, fiecare alegere blândă aduce mai multă lumină în lumea poveștilor.",
                "The tale continues! Beside ${resident.name.en}, every gentle tap adds a little more sparkle to this storybook page.",
                "L'histoire continue ! Avec ${resident.name.fr}, chaque touche illumine la page du conte.",
                "¡El cuento sigue! Junto a ${resident.name.es}, cada toque llena de luz esta página.",
                "Die Geschichte geht weiter! Mit ${resident.name.de} strahlt jede Buchseite noch heller.",
                "La fiaba continua! Insieme a ${resident.name.it}, ogni tocco illumina la storia."
            )
            else -> lt(
                "Ce aventură frumoasă! ${resident.name.ro} își notează în jurnalul fermecat reușita ta la «${scene.chapterTitle.ro}».",
                "What a joyful chapter! ${resident.name.en} writes down your clever adventure in “${scene.chapterTitle.en}”.",
                "Quelle belle aventure ! ${resident.name.fr} garde un joli souvenir de « ${scene.chapterTitle.fr} ».",
                "¡Qué bonita aventura! ${resident.name.es} guarda tu logro en «${scene.chapterTitle.es}».",
                "Was für ein Abenteuer! ${resident.name.de} freut sich über „${scene.chapterTitle.de}“!",
                "Che bella avventura! ${resident.name.it} annota il tuo successo in «${scene.chapterTitle.it}»."
            )
        }
        return scene.copy(storyDescription = desc)
    }
}
