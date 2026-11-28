package com.example.content

import com.example.model.DifficultyLevel
import com.example.model.PropVisualKind
import com.example.model.SceneMechanic
import com.example.model.SoundCue
import com.example.model.StoryProp
import com.example.model.StoryScene
import com.example.model.StoryWorldId
import com.example.model.WorldResidents
import kotlin.random.Random

object MiniGameBuildersPack4 {

    private fun rotatedWorldPool(worldId: StoryWorldId, chapterNumber: Int, offset: Int): List<VocabItem> {
        val pool = StoryVocabulary.itemsForWorld(worldId).distinctBy { it.kind }
        val shift = ((chapterNumber - 1) * 3 + offset).mod(pool.size)
        return pool.drop(shift) + pool.take(shift)
    }

    fun buildPatternCompleteScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val pool = rotatedWorldPool(worldId, chapterNumber, offset = 2)
        val itemA = pool[0]
        val itemB = pool[1 % pool.size]
        val itemC = pool[2 % pool.size]
        val useTriplePattern = difficulty == DifficultyLevel.KINDERGARTEN && (chapterNumber % 2 == 0)

        val sequenceItems: List<VocabItem>
        val answerItem: VocabItem
        if (useTriplePattern) {
            // A - B - C - A - B - ? -> C
            sequenceItems = listOf(itemA, itemB, itemC, itemA, itemB)
            answerItem = itemC
        } else {
            // A - B - A - B - A - ? -> B (or A - A - B - A - A - ? -> B)
            if (difficulty == DifficultyLevel.KINDERGARTEN) {
                sequenceItems = listOf(itemA, itemA, itemB, itemA, itemA)
                answerItem = itemB
            } else {
                sequenceItems = listOf(itemA, itemB, itemA, itemB, itemA)
                answerItem = itemB
            }
        }

        val sequenceProps = sequenceItems.mapIndexed { idx, item ->
            StoryProp(
                id = "${idPrefix}_seq_$idx",
                visualKind = item.kind,
                tintColor = item.primary,
                secondaryColor = item.secondary,
                label = item.label,
                spokenPhrase = item.phrase,
                soundCue = item.cue,
                isTarget = true
            )
        }

        val rng = Random(chapterNumber * 53 + worldId.ordinal * 19)
        val choices = listOf(itemA, itemB, itemC).distinctBy { it.kind }.shuffled(rng)

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = lt("Completează Șirul!", "Complete the Pattern!", "Complète la Suite !", "¡Completa la Serie!", "Setze die Reihe fort!", "Completa la Sequenza!"),
            narration = lt(
                "Privește ritmul desenelor! Ce urmează la semnul întrebării?",
                "Look at the rhythm of pictures! Which one comes next?",
                "Regarde bien la suite ! Qu'est-ce qui vient ensuite ?",
                "¡Mira el orden de los dibujos! ¿Cuál sigue después?",
                "Schau dir das Muster an! Was kommt als Nächstes?",
                "Guarda il ritmo dei disegni! Quale viene dopo?"
            ),
            celebrationText = lt(
                "Bravo! ${answerItem.label.ro} completează perfect șirul!",
                "Brilliant! ${answerItem.label.en} completes the pattern!",
                "Bravo ! ${answerItem.label.fr} complète la suite !",
                "¡Genial! ¡${answerItem.label.es} completa la serie!",
                "Super! ${answerItem.label.de} passt genau ins Muster!",
                "Bravissimo! ${answerItem.label.it} completa la sequenza!"
            ),
            storyDescription = lt(
                "${resident.name.ro} așază o ghirlandă fermecată după un model secret. Găsește piesa lipsă!",
                "${resident.name.en} is arranging a secret pattern garland. Help pick the missing piece!",
                "${resident.name.fr} prépare une guirlande secrète. Trouve la pièce manquante !",
                "¡${resident.name.es} arma una guirnalda secreta! Encuentra la pieza que falta.",
                "${resident.name.de} legt ein geheimes Muster. Welches Teil fehlt noch?",
                "${resident.name.it} prepara una ghirlanda magica. Trova il tassello giusto!"
            ),
            props = choices.mapIndexed { idx, item ->
                StoryProp(
                    id = "${idPrefix}_opt_$idx",
                    visualKind = item.kind,
                    tintColor = item.primary,
                    secondaryColor = item.secondary,
                    label = item.label,
                    spokenPhrase = item.phrase,
                    soundCue = item.cue,
                    isTarget = item.kind == answerItem.kind
                )
            },
            mechanic = SceneMechanic.PatternComplete(sequenceProps = sequenceProps)
        )
    }

    fun buildPairConnectScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val items = StoryVocabulary.itemsForWorld(worldId)
        val kindPairs: List<Pair<PropVisualKind, PropVisualKind>> = when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> listOf(
                PropVisualKind.FLOWER to PropVisualKind.BUTTERFLY,
                PropVisualKind.MEADOW_SUNFLOWER to PropVisualKind.MEADOW_LADYBUG,
                PropVisualKind.CRAYON to PropVisualKind.RAINBOW_ARC
            )
            StoryWorldId.CORAL_LAGOON -> listOf(
                PropVisualKind.SEA_FISH to PropVisualKind.BUBBLE_GROUP,
                PropVisualKind.SEA_SHELL to PropVisualKind.CORAL_BRANCH,
                PropVisualKind.ANIMAL_WHALE to PropVisualKind.SEA_STARFISH
            )
            StoryWorldId.ENCHANTED_FOREST -> listOf(
                PropVisualKind.FOREST_ACORN to PropVisualKind.FOREST_SQUIRREL,
                PropVisualKind.FOREST_MUSHROOM to PropVisualKind.FOREST_HEDGEHOG,
                PropVisualKind.ANIMAL_OWL to PropVisualKind.FOREST_PINECONE
            )
            StoryWorldId.CLOUD_KINGDOM -> listOf(
                PropVisualKind.RAINDROP to PropVisualKind.UMBRELLA,
                PropVisualKind.SUN_DAY to PropVisualKind.MOOD_HAPPY,
                PropVisualKind.MOON_NIGHT to PropVisualKind.MOOD_SLEEPY
            )
            StoryWorldId.STAR_GALAXY -> listOf(
                PropVisualKind.ASTRONAUT_HELMET to PropVisualKind.ROCKET,
                PropVisualKind.SPACE_TELESCOPE to PropVisualKind.SPACE_CONSTELLATION,
                PropVisualKind.UFO_SAUCER to PropVisualKind.ALIEN_FRIEND
            )
            StoryWorldId.DINO_VALLEY -> listOf(
                PropVisualKind.DINO_EGG to PropVisualKind.DINO_TREX,
                PropVisualKind.PALM_TREE to PropVisualKind.DINO_LONGNECK,
                PropVisualKind.VOLCANO_HAPPY to PropVisualKind.DINO_AMBER
            )
            StoryWorldId.MUSIC_TOWN -> listOf(
                PropVisualKind.MUSIC_NOTE to PropVisualKind.MUSIC_PIANO,
                PropVisualKind.DRUM to PropVisualKind.MUSIC_MARACAS,
                PropVisualKind.GUITAR to PropVisualKind.XYLOPHONE
            )
            StoryWorldId.SWEET_BAKERY -> listOf(
                PropVisualKind.FRUIT_APPLE to PropVisualKind.CUPCAKE,
                PropVisualKind.FRUIT_BERRY to PropVisualKind.ICE_CREAM,
                PropVisualKind.BAKERY_CROISSANT to PropVisualKind.DONUT
            )
            StoryWorldId.SUNNY_FARM -> listOf(
                PropVisualKind.ANIMAL_COW to PropVisualKind.FARM_MILK_JUG,
                PropVisualKind.FARM_PIG to PropVisualKind.FARM_CARROT,
                PropVisualKind.FARM_CHICK to PropVisualKind.FARM_CORN
            )
            StoryWorldId.ARCTIC_ICE -> listOf(
                PropVisualKind.ARCTIC_PENGUIN to PropVisualKind.ARCTIC_IGLOO,
                PropVisualKind.ARCTIC_POLAR_BEAR to PropVisualKind.ARCTIC_SEAL,
                PropVisualKind.ARCTIC_SLED to PropVisualKind.ARCTIC_PINE_SNOWY
            )
        }

        val pairCount = if (difficulty == DifficultyLevel.DISCOVERY) 2 else 3
        val shift = (chapterNumber - 1).mod(kindPairs.size)
        val rotatedPairs = kindPairs.drop(shift) + kindPairs.take(shift)
        val selectedPairs = rotatedPairs.take(pairCount)

        val rng = Random(chapterNumber * 71 + worldId.ordinal * 29)
        val leftProps = selectedPairs.mapIndexed { idx, (leftKind, _) ->
            val item = items.first { it.kind == leftKind }
            StoryProp(
                id = "${idPrefix}_L$idx",
                visualKind = item.kind,
                tintColor = item.primary,
                secondaryColor = item.secondary,
                label = item.label,
                spokenPhrase = item.phrase,
                soundCue = item.cue,
                isTarget = true
            )
        }
        val rightByLeft = selectedPairs.mapIndexed { idx, (_, rightKind) ->
            val item = items.first { it.kind == rightKind }
            val rightProp = StoryProp(
                id = "${idPrefix}_R$idx",
                visualKind = item.kind,
                tintColor = item.primary,
                secondaryColor = item.secondary,
                label = item.label,
                spokenPhrase = item.phrase,
                soundCue = item.cue,
                isTarget = true
            )
            leftProps[idx].id to rightProp
        }
        val expectedMap = rightByLeft.associate { (leftId, rightProp) -> leftId to rightProp.id }
        val rightShuffled = rightByLeft.map { it.second }.shuffled(rng).let { list ->
            // Ensure it isn't always identical visual order when possible
            if (list.size > 1 && list.mapIndexed { i, p -> p.id == "${idPrefix}_R$i" }.all { it }) {
                list.drop(1) + list.take(1)
            } else {
                list
            }
        }

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = lt("Unește Perechile!", "Connect the Pairs!", "Relie les Paires !", "¡Une las Parejas!", "Verbinde die Paare!", "Unisci le Coppie!"),
            narration = lt(
                "Unește fiecare desen din stânga cu prietenul său potrivit din dreapta!",
                "Match each picture on the left with the buddy that belongs with it on the right!",
                "Relie chaque image de gauche avec son ami de droite !",
                "¡Conecta cada dibujo de la izquierda con su pareja de la derecha!",
                "Verbinde jedes Bild links mit dem passenden Freund rechts!",
                "Collega ogni disegno a sinistra con il suo amico a destra!"
            ),
            celebrationText = lt(
                "Excelent! Toate perechile s-au regăsit!",
                "Wonderful! Every pair is happily connected!",
                "Parfait ! Toutes les paires sont réunies !",
                "¡Genial! ¡Todas las parejas están unidas!",
                "Klasse! Alle Paare gehören zusammen!",
                "Fantastico! Tutte le coppie sono unite!"
            ),
            storyDescription = lt(
                "${resident.name.ro} face echipă cu prietenii săi! Găsește ce lucruri se potrivesc împreună.",
                "${resident.name.en} loves teamwork! Connect each item with what naturally goes with it.",
                "${resident.name.fr} aime les duos ! Trouve quels objets vont ensemble.",
                "¡A ${resident.name.es} le encanta hacer equipo! Une cada par lógico.",
                "${resident.name.de} liebt Teamarbeit! Finde heraus, was zusammengehört.",
                "${resident.name.it} adora i giochi di squadra! Abbina gli elementi giusti."
            ),
            props = leftProps + rightShuffled,
            mechanic = SceneMechanic.PairConnect(
                leftProps = leftProps,
                rightProps = rightShuffled,
                expectedRightIdByLeftId = expectedMap
            )
        )
    }

    fun buildBalanceScaleScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val pool = rotatedWorldPool(worldId, chapterNumber, offset = 3)
        val targetWeight = when (difficulty) {
            DifficultyLevel.DISCOVERY -> 3
            DifficultyLevel.ADVENTURE -> if (chapterNumber % 2 == 0) 4 else 3
            DifficultyLevel.KINDERGARTEN -> if (chapterNumber % 2 == 0) 5 else 4
        }
        val weights = when (targetWeight) {
            3 -> listOf(1, 2, 3)
            4 -> listOf(1, 2, 2, 3)
            else -> listOf(1, 2, 3, 2)
        }
        val options = pool.take(weights.size)
        val optionProps = options.mapIndexed { idx, item ->
            val w = weights[idx]
            StoryProp(
                id = "${idPrefix}_bal_$idx",
                visualKind = item.kind,
                tintColor = item.primary,
                secondaryColor = item.secondary,
                label = lt("${item.label.ro} (+$w)", "${item.label.en} (+$w)", "${item.label.fr} (+$w)", "${item.label.es} (+$w)", "${item.label.de} (+$w)", "${item.label.it} (+$w)"),
                spokenPhrase = item.phrase,
                countBadge = w,
                soundCue = item.cue,
                isTarget = true
            )
        }
        val weightMap = optionProps.mapIndexed { idx, prop -> prop.id to weights[idx] }.toMap()

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = lt("Echilibrează Balanța!", "Balance the Scale!", "Équilibre la Balance !", "¡Equilibra la Balanza!", "Waage im Gleichgewicht!", "Equilibra la Bilancia!"),
            narration = lt(
                "Pune piese pe taler până când greutatea ajunge exact la $targetWeight!",
                "Add items to the tray until the total weight reaches $targetWeight!",
                "Ajoute des objets jusqu'à atteindre exactement $targetWeight !",
                "¡Pon objetos en la balanza hasta sumar exactamente $targetWeight!",
                "Lege Teile auf die Waage, bis genau $targetWeight erreicht ist!",
                "Metti gli oggetti sul piatto fino a raggiungere esattamente $targetWeight!"
            ),
            celebrationText = lt(
                "Echilibru perfect la $targetWeight! Bravo, micule matematician!",
                "Perfect balance at $targetWeight! Super math thinking!",
                "Équilibre parfait à $targetWeight ! Bravo !",
                "¡Equilibrio perfecto en $targetWeight!",
                "Perfektes Gleichgewicht bei $targetWeight!",
                "Equilibrio perfetto a $targetWeight! Bravo!"
            ),
            storyDescription = lt(
                "${resident.name.ro} cântărește comorile pe balanța fermecată. Adună exact $targetWeight puncte ca brațele să stea drept!",
                "${resident.name.en} is weighing treasures on the magic scale. Reach $targetWeight to make it level!",
                "${resident.name.fr} pèse ses trésors ! Atteins $targetWeight pour équilibrer.",
                "¡${resident.name.es} pesa tesoros en la balanza! Llega a $targetWeight para nivelarla.",
                "${resident.name.de} wiegt Schätze ab! Erreiche $targetWeight für die Waage.",
                "${resident.name.it} pesa i tesori sulla bilancia magica! Raggiungi $targetWeight."
            ),
            props = optionProps,
            mechanic = SceneMechanic.BalanceScale(
                targetWeight = targetWeight,
                itemWeights = weightMap
            )
        )
    }

    fun buildMazeStepScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val pool = rotatedWorldPool(worldId, chapterNumber, offset = 5)
        val goalItem = pool[0]
        val obstacleItem = pool[1 % pool.size]

        val gridCols = if (difficulty == DifficultyLevel.KINDERGARTEN) 4 else 3
        val gridRows = 3
        val startCell = 0
        val goalCell = gridCols * gridRows - 1

        val candidateObstacles: Set<Int> = if (gridCols == 3) {
            // Curated guaranteed-solvable 3x3 obstacle sets (start=0, goal=8):
            when ((chapterNumber - 1) % 3) {
                0 -> setOf(1, 6)       // 0 -> 3 -> 4 -> 5 -> 8
                1 -> setOf(3, 5)       // 0 -> 1 -> 4 -> 7 -> 8
                else -> setOf(4, 2)    // 0 -> 3 -> 6 -> 7 -> 8
            }
        } else {
            // Curated guaranteed-solvable 4x3 obstacle sets (start=0, goal=11):
            when ((chapterNumber - 1) % 3) {
                0 -> setOf(1, 6, 8)    // 0 -> 4 -> 5 -> 9 -> 10 -> 11
                1 -> setOf(4, 6, 10)   // 0 -> 1 -> 2 -> 3 -> 7 -> 11
                else -> setOf(2, 5, 7) // 0 -> 4 -> 8 -> 9 -> 10 -> 11
            }
        }
        // Always enforce solvability with BFS, falling back to guaranteed-open obstacles if needed!
        val obstacles = if (isMazeSolvable(gridCols, gridRows, startCell, goalCell, candidateObstacles)) {
            candidateObstacles
        } else {
            if (gridCols == 3) setOf(1, 6) else setOf(1, 6, 8)
        }

        val goalProp = StoryProp(
            id = "${idPrefix}_goal",
            visualKind = goalItem.kind,
            tintColor = goalItem.primary,
            secondaryColor = goalItem.secondary,
            label = goalItem.label,
            spokenPhrase = goalItem.phrase,
            soundCue = goalItem.cue,
            isTarget = true
        )
        val obstacleProp = StoryProp(
            id = "${idPrefix}_obs",
            visualKind = obstacleItem.kind,
            tintColor = obstacleItem.primary,
            secondaryColor = obstacleItem.secondary,
            label = obstacleItem.label,
            spokenPhrase = obstacleItem.phrase,
            soundCue = obstacleItem.cue,
            isTarget = false
        )

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = lt("Labirintul Aventurii", "Adventure Path Maze", "Labyrinthe Joyeux", "Laberinto Alegre", "Lustiges Labyrinth", "Labirinto Magico"),
            narration = lt(
                "Ghidează-l pe ${resident.name.ro} pas cu pas până la ${goalItem.label.ro.uppercase()}!",
                "Guide ${resident.name.en} step by step to reach ${goalItem.label.en.uppercase()}!",
                "Guide ${resident.name.fr} pas à pas jusqu'à ${goalItem.label.fr.uppercase()} !",
                "¡Guía a ${resident.name.es} paso a paso hasta ${goalItem.label.es.uppercase()}!",
                "Führe ${resident.name.de} Schritt für Schritt bis ${goalItem.label.de.uppercase()}!",
                "Guida ${resident.name.it} passo dopo passo fino a ${goalItem.label.it.uppercase()}!"
            ),
            celebrationText = lt(
                "Ai reușit! ${resident.name.ro} a ajuns la ${goalItem.label.ro}!",
                "Yay! ${resident.name.en} reached ${goalItem.label.en}!",
                "Bravo ! ${resident.name.fr} est arrivé !",
                "¡Genial! ¡${resident.name.es} llegó a la meta!",
                "Hurra! ${resident.name.de} hat das Ziel erreicht!",
                "Evviva! ${resident.name.it} è arrivato al traguardo!"
            ),
            storyDescription = lt(
                "Cărarea prin ${Localization.worldName(worldId, com.example.model.AppLanguage.RO)} are câteva obstacole. Alege drumul liber din căsuță în căsuță!",
                "There are playful obstacles along the path. Hop one open square at a time to reach the goal!",
                "Évite les obstacles et avance case par case jusqu'à l'arrivée !",
                "Evita los obstáculos y avanza casilla por casilla hasta la meta.",
                "Weiche den Hindernissen aus und hüpfe Feld für Feld ins Ziel!",
                "Evita gli ostacoli e avanza di casella in casella fino alla meta!"
            ),
            props = listOf(goalProp, obstacleProp),
            mechanic = SceneMechanic.MazeStep(
                gridCols = gridCols,
                gridRows = gridRows,
                startCell = startCell,
                goalCell = goalCell,
                obstacleCells = obstacles,
                goalProp = goalProp,
                obstacleProp = obstacleProp
            )
        )
    }

    fun isMazeSolvable(
        cols: Int,
        rows: Int,
        startCell: Int,
        goalCell: Int,
        obstacles: Set<Int>
    ): Boolean {
        if (startCell in obstacles || goalCell in obstacles) return false
        val visited = mutableSetOf(startCell)
        val queue = ArrayDeque<Int>()
        queue.add(startCell)
        while (queue.isNotEmpty()) {
            val cur = queue.removeFirst()
            if (cur == goalCell) return true
            val r = cur / cols
            val c = cur % cols
            val neighbors = listOfNotNull(
                if (r > 0) (r - 1) * cols + c else null,
                if (r + 1 < rows) (r + 1) * cols + c else null,
                if (c > 0) r * cols + (c - 1) else null,
                if (c + 1 < cols) r * cols + (c + 1) else null
            )
            for (n in neighbors) {
                if (n !in obstacles && visited.add(n)) {
                    queue.add(n)
                }
            }
        }
        return false
    }
}
