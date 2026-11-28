package com.example.content

import androidx.compose.ui.graphics.Color
import com.example.model.DifficultyLevel
import com.example.model.LocalizedText
import com.example.model.PropVisualKind
import com.example.model.SceneMechanic
import com.example.model.SoundCue
import com.example.model.StoryProp
import com.example.model.StoryScene
import com.example.model.StoryWorldId
import com.example.model.WorldResidents
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnTeal

object MiniGameBuildersPack3 {

    private fun rotatedWorldPool(worldId: StoryWorldId, chapterNumber: Int, offset: Int): List<VocabItem> {
        val pool = StoryVocabulary.itemsForWorld(worldId).distinctBy { it.kind }
        val shift = ((chapterNumber - 1) * 3 + offset).mod(pool.size)
        return pool.drop(shift) + pool.take(shift)
    }

    fun buildShadowMatchScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val pool = rotatedWorldPool(worldId, chapterNumber, offset = 2)
        val count = if (difficulty == DifficultyLevel.KINDERGARTEN) 4 else 3
        val picks = pool.take(minOf(count, pool.size))
        val target = picks.first()
        val options = picks.shuffled(kotlin.random.Random(chapterNumber * 37 + worldId.ordinal))

        val targetProp = StoryProp(
            id = "${idPrefix}_target",
            visualKind = target.kind,
            tintColor = target.primary,
            secondaryColor = target.secondary,
            label = target.label,
            spokenPhrase = target.phrase,
            soundCue = target.cue,
            isTarget = true
        )

        val storyDesc = lt(
            "O umbră jucăușă s-a așternut peste ${Localization.worldName(worldId, com.example.model.AppLanguage.RO)}! ${resident.name.ro} te roagă să-i găsești perechea.",
            "A playful shadow appeared in ${Localization.worldName(worldId, com.example.model.AppLanguage.EN)}! ${resident.name.en} needs help matching its silhouette.",
            "Une ombre mystérieuse est apparue ! Aide ${resident.name.fr} à trouver son double.",
            "¡Apareció una sombra misteriosa! Ayuda a ${resident.name.es} a descubrir quién es.",
            "Ein geheimer Schatten ist aufgetaucht! Hilf ${resident.name.de}, ihn zu erkennen.",
            "Un'ombra misteriosa è apparsa! Aiuta ${resident.name.it} a scoprire chi si nasconde."
        )

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = lt("Umbra Misterioasă", "Shadow Match", "Ombre Mystère", "Sombra Misteriosa", "Schattenrätsel", "Ombra Misteriosa"),
            narration = lt(
                "Privește umbra! Cui îi aparține?",
                "Look closely at the shadow! Whose shape is it?",
                "Regarde l'ombre ! À qui appartient-elle ?",
                "¡Mira la sombra! ¿A quién pertenece?",
                "Schau genau hin! Wem gehört der Schatten?",
                "Guarda bene l'ombra! A chi appartiene?"
            ),
            celebrationText = target.phrase,
            storyDescription = storyDesc,
            props = options.mapIndexed { idx, item ->
                StoryProp(
                    id = "${idPrefix}_opt_$idx",
                    visualKind = item.kind,
                    tintColor = item.primary,
                    secondaryColor = item.secondary,
                    label = item.label,
                    spokenPhrase = item.phrase,
                    soundCue = item.cue,
                    isTarget = item.id == target.id
                )
            },
            mechanic = SceneMechanic.ShadowMatch(mysteryProp = targetProp)
        )
    }

    fun buildColorPaintFillScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val pool = rotatedWorldPool(worldId, chapterNumber, offset = 3)
        val target = pool.first()
        val strokeCount = if (difficulty == DifficultyLevel.DISCOVERY) 3 else 4
        val colorShift = (chapterNumber - 1).mod(StoryVocabulary.colors.size)
        val rotatedColors = StoryVocabulary.colors.drop(colorShift) + StoryVocabulary.colors.take(colorShift)
        val bucketEntries = rotatedColors.take(strokeCount)

        val colorSteps = bucketEntries.mapIndexed { idx, col ->
            StoryProp(
                id = "${idPrefix}_paint_$idx",
                visualKind = target.kind,
                tintColor = col.color,
                secondaryColor = col.secondary,
                label = col.name,
                spokenPhrase = col.name,
                soundCue = SoundCue.POP,
                isTarget = true
            )
        }

        val targetProp = StoryProp(
            id = "${idPrefix}_canvas",
            visualKind = target.kind,
            tintColor = target.primary,
            secondaryColor = target.secondary,
            label = target.label,
            spokenPhrase = target.phrase,
            soundCue = target.cue,
            isTarget = true
        )

        val storyDesc = lt(
            "Desenul lui ${resident.name.ro} și-a pierdut culorile! Folosește pensula magică ca să aduci ${target.label.ro.lowercase()} la viață.",
            "${resident.name.en}'s sketchbook page is blank! Use the magic brush to paint ${target.label.en.lowercase()} bright and joyful.",
            "Le dessin de ${resident.name.fr} attend ses couleurs ! Peins joyeusement.",
            "¡El dibujo de ${resident.name.es} perdió sus colores! Píntalo con alegría.",
            "Das Bild von ${resident.name.de} braucht bunte Farben! Male es fröhlich aus.",
            "Il disegno di ${resident.name.it} è in bianco e nero! Dipingilo con allegria."
        )

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = lt("Atelierul de Pictură", "Magic Paint Studio", "Atelier Peinture", "Taller de Pintura", "Malwerkstatt", "Studio di Pittura"),
            narration = lt(
                "Pictează ${target.label.ro.uppercase()} atingând toate cele $strokeCount culori!",
                "Paint ${target.label.en.uppercase()} by tapping all $strokeCount paint buckets!",
                "Colorie ${target.label.fr.uppercase()} avec les $strokeCount couleurs !",
                "¡Pinta ${target.label.es.uppercase()} tocando los $strokeCount colores!",
                "Male ${target.label.de.uppercase()} mit allen $strokeCount Farben bunt!",
                "Dipingi ${target.label.it.uppercase()} toccando tutti i $strokeCount colori!"
            ),
            celebrationText = lt(
                "Operă de artă! ${target.label.ro} strălucește!",
                "Masterpiece! ${target.label.en} looks vibrant!",
                "Chef-d'œuvre ! C'est magnifique !",
                "¡Obra de arte! ¡Qué colorido!",
                "Meisterwerk! Wunderschön bunt!",
                "Capolavoro! Che colori splendidi!"
            ),
            storyDescription = storyDesc,
            props = listOf(targetProp),
            mechanic = SceneMechanic.ColorPaintFill(
                requiredStrokes = strokeCount,
                colorSteps = colorSteps
            )
        )
    }

    fun buildSortBasketsScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val items = StoryVocabulary.itemsForWorld(worldId)

        val (leftItems, rightItems, leftLabel, rightLabel, leftColor, rightColor) = when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> SortGroups(
                items.filter { it.kind in setOf(PropVisualKind.FLOWER, PropVisualKind.BUTTERFLY, PropVisualKind.MEADOW_LADYBUG, PropVisualKind.MEADOW_SUNFLOWER) },
                items.filter { it.kind in setOf(PropVisualKind.CRAYON, PropVisualKind.PAINT_SPLASH, PropVisualKind.BALLOON, PropVisualKind.MEADOW_WINDMILL, PropVisualKind.RAINBOW_ARC) },
                lt("Flori & Vii", "Flowers & Bugs", "Fleurs & Nature", "Flores y Vida", "Blumen & Käfer", "Fiori e Natura"),
                lt("Culori & Jucării", "Art & Toys", "Couleurs & Jeux", "Arte y Globos", "Farben & Spiel", "Colori e Giochi"),
                LearnGreen,
                LearnPink
            )
            StoryWorldId.CORAL_LAGOON -> SortGroups(
                items.filter { it.kind in setOf(PropVisualKind.ANIMAL_OCTOPUS, PropVisualKind.ANIMAL_WHALE, PropVisualKind.SEA_FISH, PropVisualKind.SEA_SEAHORSE, PropVisualKind.SEA_STARFISH) },
                items.filter { it.kind.name.startsWith("SHAPE_") || it.kind == PropVisualKind.SEA_SHELL || it.kind == PropVisualKind.BUBBLE_GROUP },
                lt("Vietăți Marine", "Sea Animals", "Animaux Marins", "Animales Marinos", "Meerestiere", "Animali Marini"),
                lt("Forme & Scoici", "Shapes & Shells", "Formes & Coques", "Formas y Conchas", "Formen & Muscheln", "Forme e Conchiglie"),
                LearnBlue,
                LearnOrange
            )
            StoryWorldId.ENCHANTED_FOREST -> SortGroups(
                items.filter { it.kind in setOf(PropVisualKind.ANIMAL_OWL, PropVisualKind.ANIMAL_BEE, PropVisualKind.ANIMAL_BEAR, PropVisualKind.ANIMAL_FROG, PropVisualKind.FOREST_FOX, PropVisualKind.FOREST_SQUIRREL, PropVisualKind.FOREST_HEDGEHOG) },
                items.filter { it.kind in setOf(PropVisualKind.FOREST_MUSHROOM, PropVisualKind.FOREST_ACORN, PropVisualKind.FOREST_PINECONE) },
                lt("Prieteni Animale", "Forest Critters", "Animaux", "Animalitos", "Waldtiere", "Animaletti"),
                lt("Plante & Ghinde", "Forest Treasures", "Plantes", "Plantas y Setas", "Waldschätze", "Tesori del Bosco"),
                LearnOrange,
                LearnGreen
            )
            StoryWorldId.CLOUD_KINGDOM -> SortGroups(
                items.filter { it.kind in setOf(PropVisualKind.ROUTINE_TOOTHBRUSH, PropVisualKind.ROUTINE_SOAP, PropVisualKind.ROUTINE_BOOK, PropVisualKind.BACKPACK) },
                items.filter { it.kind in setOf(PropVisualKind.CLOUD_BIG, PropVisualKind.CLOUD_SMALL, PropVisualKind.SKY_HOT_AIR_BALLOON, PropVisualKind.SKY_KITE, PropVisualKind.SNOWFLAKE, PropVisualKind.RAINDROP) },
                lt("Rutine Zilnice", "Daily Routines", "Routines", "Rutinas", "Routinen", "Routine"),
                lt("Cer & Vreme", "Sky & Weather", "Ciel & Météo", "Cielo y Clima", "Himmel & Wetter", "Cielo e Meteo"),
                LearnPurple,
                LearnTeal
            )
            StoryWorldId.STAR_GALAXY -> SortGroups(
                items.filter { it.kind in setOf(PropVisualKind.ROCKET, PropVisualKind.UFO_SAUCER, PropVisualKind.SPACE_MOON_ROVER, PropVisualKind.SPACE_SATELLITE, PropVisualKind.SPACE_TELESCOPE) },
                items.filter { it.kind in setOf(PropVisualKind.PLANET_SATURN, PropVisualKind.COMET, PropVisualKind.SPACE_CONSTELLATION, PropVisualKind.ALIEN_FRIEND) },
                lt("Vehicule Spațiale", "Space Gear", "Vaisseaux", "Naves y Equipos", "Raumtechnik", "Veicoli Spaziali"),
                lt("Planete & Stele", "Stars & Friends", "Astres & Amis", "Astros y Amigos", "Sterne & Freunde", "Astri e Amici"),
                LearnBlue,
                LearnPurple
            )
            StoryWorldId.DINO_VALLEY -> SortGroups(
                items.filter { it.kind in setOf(PropVisualKind.DINO_TREX, PropVisualKind.DINO_LONGNECK, PropVisualKind.DINO_TRICERATOPS, PropVisualKind.DINO_PTERODACTYL) },
                items.filter { it.kind in setOf(PropVisualKind.DINO_EGG, PropVisualKind.PALM_TREE, PropVisualKind.DINO_FERN, PropVisualKind.DINO_AMBER, PropVisualKind.VOLCANO_HAPPY) },
                lt("Dinozauri", "Dinosaurs", "Dinosaures", "Dinosaurios", "Dinosaurier", "Dinosauri"),
                lt("Junglă & Ouă", "Jungle & Eggs", "Jungle & Œufs", "Selva y Huevos", "Dschungel & Eier", "Giungla e Uova"),
                LearnGreen,
                LearnOrange
            )
            StoryWorldId.MUSIC_TOWN -> SortGroups(
                items.filter { it.kind in setOf(PropVisualKind.DRUM, PropVisualKind.GUITAR, PropVisualKind.XYLOPHONE, PropVisualKind.TRUMPET, PropVisualKind.MUSIC_PIANO, PropVisualKind.MUSIC_MARACAS, PropVisualKind.MUSIC_BELL) },
                items.filter { it.kind in setOf(PropVisualKind.TRAIN_CHOO, PropVisualKind.CAR_BEEP) },
                lt("Instrumente", "Instruments", "Instruments", "Instrumentos", "Instrumente", "Strumenti"),
                lt("Vehicule", "Vehicles", "Véhicules", "Vehículos", "Fahrzeuge", "Veicoli"),
                LearnPurple,
                LearnBlue
            )
            StoryWorldId.SWEET_BAKERY -> SortGroups(
                items.filter { it.kind in setOf(PropVisualKind.CUPCAKE, PropVisualKind.DONUT, PropVisualKind.ICE_CREAM, PropVisualKind.COOKIE, PropVisualKind.BIRTHDAY_CAKE, PropVisualKind.LOLLIPOP) },
                items.filter { it.kind in setOf(PropVisualKind.FRUIT_APPLE, PropVisualKind.FRUIT_BANANA, PropVisualKind.FRUIT_BERRY, PropVisualKind.BAKERY_PRETZEL, PropVisualKind.BAKERY_CROISSANT, PropVisualKind.BAKERY_WAFFLE) },
                lt("Prăjituri Dulci", "Sweet Cakes", "Gâteaux Sucrés", "Pasteles Dulces", "Süße Kuchen", "Dolcetti"),
                lt("Fructe & Copturi", "Fruits & Baked", "Fruits & Pains", "Frutas y Panes", "Obst & Gebäck", "Frutta e Forno"),
                LearnPink,
                LearnOrange
            )
            StoryWorldId.SUNNY_FARM -> SortGroups(
                items.filter { it.kind in setOf(PropVisualKind.ANIMAL_COW, PropVisualKind.ANIMAL_SHEEP, PropVisualKind.FARM_ROOSTER, PropVisualKind.FARM_PIG, PropVisualKind.FARM_CHICK) },
                items.filter { it.kind in setOf(PropVisualKind.FARM_CARROT, PropVisualKind.FARM_CORN, PropVisualKind.FARM_MILK_JUG, PropVisualKind.FARM_HAY, PropVisualKind.FARM_TRACTOR) },
                lt("Animale la Fermă", "Farm Animals", "Animaux de Ferme", "Animales de Granja", "Hoftiere", "Animali della Fattoria"),
                lt("Recoltă & Tractor", "Harvest & Barn", "Récolte & Tracteur", "Cosecha y Tractor", "Ernte & Traktor", "Raccolto e Trattore"),
                LearnGreen,
                LearnOrange
            )
            StoryWorldId.ARCTIC_ICE -> SortGroups(
                items.filter { it.kind in setOf(PropVisualKind.ARCTIC_PENGUIN, PropVisualKind.ARCTIC_POLAR_BEAR, PropVisualKind.ARCTIC_NARWHAL, PropVisualKind.ARCTIC_SEAL) },
                items.filter { it.kind in setOf(PropVisualKind.ARCTIC_IGLOO, PropVisualKind.ARCTIC_SLED, PropVisualKind.ARCTIC_AURORA, PropVisualKind.ARCTIC_PINE_SNOWY, PropVisualKind.ARCTIC_ICICLE) },
                lt("Prieteni Polari", "Arctic Friends", "Amis Polaires", "Amigos Polares", "Polartiere", "Amici Artici"),
                lt("Gheață & Iarnă", "Ice & Snow Gear", "Glace & Neige", "Hielo y Nieve", "Eis & Schnee", "Ghiaccio e Neve"),
                LearnBlue,
                LearnTeal
            )
        }

        val rng = kotlin.random.Random(chapterNumber * 97 + worldId.ordinal * 13)
        val leftPicks = leftItems.shuffled(rng).take(2)
        val rightPicks = rightItems.shuffled(rng).take(if (difficulty == DifficultyLevel.DISCOVERY) 1 else 2)
        val queue = (leftPicks.map { it to true } + rightPicks.map { it to false }).shuffled(rng)

        val storyDesc = lt(
            "E timpul să facem ordine! ${resident.name.ro} te roagă să pui fiecare obiect în coșul potrivit.",
            "Cleanup time in ${Localization.worldName(worldId, com.example.model.AppLanguage.EN)}! Help ${resident.name.en} sort each item into the right basket.",
            "On range ensemble ! Aide ${resident.name.fr} à trier chaque objet.",
            "¡Hora de ordenar! Ayuda a ${resident.name.es} a poner cada cosa en su cesta.",
            "Aufräumzeit! Hilf ${resident.name.de}, alles in den richtigen Korb zu sortieren.",
            "È ora di mettere in ordine! Aiuta ${resident.name.it} a dividere gli oggetti nei cesti."
        )

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = lt("Coșulețele Magice", "Magic Basket Sort", "Paniers Magiques", "Cestas Mágicas", "Zauberkörbe", "Cesti Magici"),
            narration = lt(
                "În ce coș se potrivește obiectul din mijloc? Atinge coșul!",
                "Which basket does the middle item belong in? Tap a basket!",
                "Dans quel panier va cet objet ? Touche le bon panier !",
                "¿En qué cesta va este objeto? ¡Toca la cesta!",
                "In welchen Korb passt das Bild? Tippe den Korb an!",
                "In quale cesto va l'oggetto al centro? Tocca il cesto!"
            ),
            celebrationText = resident.cheering,
            storyDescription = storyDesc,
            props = queue.mapIndexed { idx, (item, isLeft) ->
                StoryProp(
                    id = "${idPrefix}_sort_$idx",
                    visualKind = item.kind,
                    tintColor = item.primary,
                    secondaryColor = item.secondary,
                    label = item.label,
                    spokenPhrase = item.phrase,
                    soundCue = item.cue,
                    isTarget = isLeft
                )
            },
            mechanic = SceneMechanic.SortBaskets(
                leftLabel = leftLabel,
                rightLabel = rightLabel,
                leftColor = leftColor,
                rightColor = rightColor
            )
        )
    }

    fun buildHoldToGrowScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val pool = rotatedWorldPool(worldId, chapterNumber, offset = 4)
        val hero = pool.first()
        val steps = if (difficulty == DifficultyLevel.DISCOVERY) 3 else 4

        val growthPrompt = when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> lt("Încarcă floarea!", "Bloom the flower!", "Fais fleurir !", "¡Hazla crecer!", "Lass es blühen!", "Fai sbocciare!")
            StoryWorldId.CORAL_LAGOON -> lt("Umflă bula magică!", "Grow sea magic!", "Gonfle la bulle !", "¡Crece magia!", "Lass es wachsen!", "Fai crescere!")
            StoryWorldId.ENCHANTED_FOREST -> lt("Trezește prietenul!", "Wake the buddy!", "Réveille l'ami !", "¡Despierta al amigo!", "Wecke den Freund!", "Sveglia l'amico!")
            StoryWorldId.CLOUD_KINGDOM -> lt("Înalță spre cer!", "Lift to the sky!", "Monte au ciel !", "¡Sube al cielo!", "Steig zum Himmel!", "Vola nel cielo!")
            StoryWorldId.STAR_GALAXY -> lt("Încarcă racheta!", "Power up rocket!", "Charge la fusée !", "¡Carga el cohete!", "Rakete laden!", "Carica l'energia!")
            StoryWorldId.DINO_VALLEY -> lt("Crește mare, Dino!", "Grow big, Dino!", "Grandis, Dino !", "¡Crece, Dino!", "Wachse groß, Dino!", "Cresci forte, Dino!")
            StoryWorldId.MUSIC_TOWN -> lt("Ridică volumul vesel!", "Boost the music!", "Monte le son !", "¡Sube la música!", "Musik aufladen!", "Alza la musica!")
            StoryWorldId.SWEET_BAKERY -> lt("Crește în cuptor!", "Bake & puff up!", "Fais gonfler !", "¡Hornea y crece!", "Lass es aufgehen!", "Fai lievitare!")
            StoryWorldId.SUNNY_FARM -> lt("Crește recolta!", "Grow the harvest!", "Fais pousser !", "¡Hazlo crecer!", "Lass es wachsen!", "Fai crescere!")
            StoryWorldId.ARCTIC_ICE -> lt("Aprinde aurora!", "Light the aurora!", "Allume l'aurore !", "¡Enciende la aurora!", "Polarlicht laden!", "Accendi l'aurora!")
        }

        val storyDesc = lt(
            "${resident.name.ro} pregătește o vrajă blândă! Trimite energie magică spre ${hero.label.ro.lowercase()} ca să crească mare.",
            "${resident.name.en} is casting a gentle spell! Send sparkle power to help ${hero.label.en.lowercase()} grow big and strong.",
            "${resident.name.fr} prépare un doux enchantement ! Envoie ton énergie magique.",
            "¡${resident.name.es} prepara un hechizo alegre! Envía energía mágica.",
            "${resident.name.de} wirkt einen Zauber! Schicke Funkenkraft zum Wachsen.",
            "${resident.name.it} prepara una dolce magia! Invia energia per far crescere."
        )

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = lt("Putere Magică", "Magic Power Boost", "Énergie Magique", "Poder Mágico", "Zauberkraft", "Energia Magica"),
            narration = lt(
                "Ține degetul apăsat sau atinge de $steps ori pentru a încărca ${hero.label.ro.uppercase()}!",
                "Hold or tap $steps times to power up ${hero.label.en.uppercase()}!",
                "Maintiens ou touche $steps fois pour charger ${hero.label.fr.uppercase()} !",
                "¡Mantén o toca $steps veces para cargar ${hero.label.es.uppercase()}!",
                "Halten oder $steps-mal tippen für ${hero.label.de.uppercase()}!",
                "Tieni premuto o tocca $steps volte per caricare ${hero.label.it.uppercase()}!"
            ),
            celebrationText = hero.phrase,
            storyDescription = storyDesc,
            props = listOf(
                StoryProp(
                    id = "${idPrefix}_grow",
                    visualKind = hero.kind,
                    tintColor = hero.primary,
                    secondaryColor = hero.secondary,
                    label = hero.label,
                    spokenPhrase = hero.phrase,
                    soundCue = hero.cue,
                    isTarget = true
                )
            ),
            mechanic = SceneMechanic.HoldToGrow(
                requiredChargeSteps = steps,
                growthPrompt = growthPrompt
            )
        )
    }

    private data class SortGroups(
        val left: List<VocabItem>,
        val right: List<VocabItem>,
        val leftLabel: LocalizedText,
        val rightLabel: LocalizedText,
        val leftColor: Color,
        val rightColor: Color
    )
}
