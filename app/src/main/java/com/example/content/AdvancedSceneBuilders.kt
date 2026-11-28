package com.example.content

import androidx.compose.ui.graphics.Color
import com.example.model.DifficultyLevel
import com.example.model.LocalizedText
import com.example.model.PropVisualKind
import com.example.model.SceneMechanic
import com.example.model.StoryProp
import com.example.model.StoryScene
import com.example.model.StoryWorldId
import com.example.model.WorldResidents
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnBrown
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnTeal
import com.example.ui.theme.LearnYellow
import kotlin.random.Random

object AdvancedSceneBuilders {

    private fun rotatedWorldPool(worldId: StoryWorldId, chapterNumber: Int, offset: Int): List<VocabItem> {
        val pool = StoryVocabulary.itemsForWorld(worldId).distinctBy { it.kind }
        val shift = ((chapterNumber - 1) * 3 + offset).mod(pool.size)
        return pool.drop(shift) + pool.take(shift)
    }

    fun buildMemoryMatchScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val pairsCount = if (difficulty == DifficultyLevel.DISCOVERY) 2 else 3
        val pool = rotatedWorldPool(worldId, chapterNumber, offset = 1)
        val picked = pool.take(pairsCount)
        val variant = (chapterNumber - 1).mod(3)

        val title = when (variant) {
            0 -> lt("Perechi Magice", "Magic Memory Pairs", "Paires Magiques", "Parejas Mágicas", "Zauber-Memory", "Coppie Magiche")
            1 -> lt("Găsește Dublura!", "Twin Match Quest", "Trouve les Doubles !", "¡Encuentra el Par!", "Finde das Paar!", "Trova il Doppio!")
            else -> lt("Cărțile lui ${resident.name.ro}", "${resident.name.en}'s Card Match", "Cartes de ${resident.name.fr}", "Cartas de ${resident.name.es}", "${resident.name.de}s Karten", "Carte di ${resident.name.it}")
        }

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = title,
            narration = lt(
                "Întoarce cărțile și găsește cele $pairsCount perechi ascunse cu ${resident.name.ro}!",
                "Flip the cards and match all $pairsCount hidden pairs with ${resident.name.en}!",
                "Retourne les cartes et trouve les $pairsCount paires avec ${resident.name.fr} !",
                "¡Voltea las cartas y encuentra las $pairsCount parejas con ${resident.name.es}!",
                "Decke die Karten auf und finde alle $pairsCount Paare!",
                "Gira le carte e trova tutte le $pairsCount coppie con ${resident.name.it}!"
            ),
            celebrationText = lt(
                "Memorie de campioni! Toate perechile sunt unite!",
                "Super memory! Every pair is matched!",
                "Bravo ! Toutes les paires sont trouvées !",
                "¡Genial! ¡Encontraste todas las parejas!",
                "Spitze! Alle Paare gefunden!",
                "Memoria fantastica! Tutte le coppie trovate!"
            ),
            props = picked.mapIndexed { idx, item ->
                StoryProp(
                    id = "${idPrefix}_pair_$idx",
                    visualKind = item.kind,
                    tintColor = item.primary,
                    secondaryColor = item.secondary,
                    label = item.label,
                    spokenPhrase = item.phrase,
                    soundCue = item.cue,
                    isTarget = true
                )
            },
            mechanic = SceneMechanic.MemoryMatch(pairsCount = pairsCount)
        )
    }

    fun buildStackBuildScene(
        idPrefix: String,
        worldId: StoryWorldId,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val worldItems = StoryVocabulary.itemsForWorld(worldId)
        val kindTriad = when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> listOf(PropVisualKind.FLOWER, PropVisualKind.MEADOW_WINDMILL, PropVisualKind.BUTTERFLY)
            StoryWorldId.CORAL_LAGOON -> listOf(PropVisualKind.CORAL_BRANCH, PropVisualKind.SEA_SHELL, PropVisualKind.SEA_STARFISH)
            StoryWorldId.ENCHANTED_FOREST -> listOf(PropVisualKind.FOREST_ACORN, PropVisualKind.FOREST_MUSHROOM, PropVisualKind.ANIMAL_OWL)
            StoryWorldId.CLOUD_KINGDOM -> listOf(PropVisualKind.CLOUD_BIG, PropVisualKind.UMBRELLA, PropVisualKind.SKY_HOT_AIR_BALLOON)
            StoryWorldId.STAR_GALAXY -> listOf(PropVisualKind.SPACE_MOON_ROVER, PropVisualKind.ROCKET, PropVisualKind.PLANET_SATURN)
            StoryWorldId.DINO_VALLEY -> listOf(PropVisualKind.VOLCANO_HAPPY, PropVisualKind.PALM_TREE, PropVisualKind.DINO_PTERODACTYL)
            StoryWorldId.MUSIC_TOWN -> listOf(PropVisualKind.DRUM, PropVisualKind.MUSIC_PIANO, PropVisualKind.MUSIC_BELL)
            StoryWorldId.SWEET_BAKERY -> listOf(PropVisualKind.BAKERY_WAFFLE, PropVisualKind.CUPCAKE, PropVisualKind.BIRTHDAY_CAKE)
            StoryWorldId.SUNNY_FARM -> listOf(PropVisualKind.FARM_HAY, PropVisualKind.FARM_BARN, PropVisualKind.FARM_ROOSTER)
            StoryWorldId.ARCTIC_ICE -> listOf(PropVisualKind.ARCTIC_PINE_SNOWY, PropVisualKind.ARCTIC_IGLOO, PropVisualKind.ARCTIC_AURORA)
        }
        val pieces = kindTriad.map { targetKind ->
            worldItems.first { it.kind == targetKind }
        }
        val variant = (chapterNumber - 1).mod(3)

        val themeLabel = when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> lt("Turnul Poienii", "Meadow Blossom Tower", "Tour du Pré", "Torre Floral", "Blumenturm", "Torre del Prato")
            StoryWorldId.CORAL_LAGOON -> lt("Castelul de Corali", "Coral Reef Tower", "Château Corail", "Castillo Coral", "Korallenburg", "Castello Corallino")
            StoryWorldId.ENCHANTED_FOREST -> lt("Căsuța din Pădure", "Forest Totem Stack", "Cabane des Bois", "Casita del Bosque", "Waldhütte", "Casetta del Bosco")
            StoryWorldId.CLOUD_KINGDOM -> lt("Turnul din Nori", "Cloud Castle Stack", "Tour des Nuages", "Torre de Nubes", "Wolkenturm", "Torre di Nuvole")
            StoryWorldId.STAR_GALAXY -> lt("Racheta Modulară", "Rocket Stack Lab", "Fusée en Pièces", "Cohete Modular", "Raketenbau", "Razzo Modulare")
            StoryWorldId.DINO_VALLEY -> lt("Totemul Dinozaur", "Dino Valley Stack", "Totem Dino", "Tótem Dino", "Dino-Turm", "Totem Dino")
            StoryWorldId.MUSIC_TOWN -> lt("Turnul Orchestrei", "Sound Stage Stack", "Scène Musicale", "Torre Musical", "Musik-Turm", "Torre Musicale")
            StoryWorldId.SWEET_BAKERY -> lt("Tortul cu 3 Etaje", "3-Tier Bakery Cake", "Gâteau à Étages", "Tarta de 3 Pisos", "Dreistock-Torte", "Torta a 3 Piani")
            StoryWorldId.SUNNY_FARM -> lt("Hambarul cu 3 Etaje", "3-Story Barn Stack", "Tour de la Ferme", "Torre del Granero", "Scheunen-Turm", "Torre della Fattoria")
            StoryWorldId.ARCTIC_ICE -> lt("Turnul de Gheață", "Arctic Ice Tower", "Tour de Glace", "Torre de Hielo", "Eis-Turm", "Torre di Ghiaccio")
        }

        val chapterTitle = when (variant) {
            0 -> themeLabel
            1 -> lt("Construim Împreună", "Build Step by Step", "Construis Étape par Étape", "Construye Paso a Paso", "Schritt für Schritt", "Costruisci Passo Passo")
            else -> lt("Atelierul lui ${resident.name.ro}", "${resident.name.en}'s Workshop", "Atelier de ${resident.name.fr}", "Taller de ${resident.name.es}", "${resident.name.de}s Werkstatt", "Bottega di ${resident.name.it}")
        }

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = chapterTitle,
            narration = lt(
                "Construiește de jos în sus: pune baza (${pieces[0].label.ro}), apoi mijlocul (${pieces[1].label.ro}) și vârful (${pieces[2].label.ro})!",
                "Build from bottom to top: place ${pieces[0].label.en} at base, ${pieces[1].label.en} in the middle, then ${pieces[2].label.en} on top!",
                "Construis de bas en haut : ${pieces[0].label.fr}, puis ${pieces[1].label.fr}, puis ${pieces[2].label.fr} !",
                "Construye de abajo arriba: ${pieces[0].label.es}, luego ${pieces[1].label.es}, y ${pieces[2].label.es} arriba!",
                "Baue von unten nach oben: zuerst ${pieces[0].label.de}, dann ${pieces[1].label.de}, dann ${pieces[2].label.de}!",
                "Costruisci dal basso in alto: ${pieces[0].label.it}, poi ${pieces[1].label.it}, infine ${pieces[2].label.it}!"
            ),
            celebrationText = lt(
                "Turnul fermecat este gata! Bravo, constructorule!",
                "Your magical creation is complete! Awesome!",
                "Quelle belle construction ! Bravo !",
                "¡Tu construcción mágica está lista!",
                "Dein Zauberbau ist fertig! Spitze!",
                "La tua creazione magica è pronta! Bravo!"
            ),
            props = pieces.mapIndexed { idx, item ->
                StoryProp(
                    id = "${idPrefix}_stack_$idx",
                    visualKind = item.kind,
                    tintColor = item.primary,
                    secondaryColor = item.secondary,
                    label = item.label,
                    spokenPhrase = item.phrase,
                    soundCue = item.cue,
                    isTarget = true
                )
            },
            mechanic = SceneMechanic.StackBuild(themeLabel = themeLabel)
        )
    }

    fun buildTracePathScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val count = if (difficulty == DifficultyLevel.KINDERGARTEN) 4 else 3
        val pool = rotatedWorldPool(worldId, chapterNumber, offset = 4)
        val picked = pool.take(count)

        val lineColor = when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> LearnPink
            StoryWorldId.CORAL_LAGOON -> LearnTeal
            StoryWorldId.ENCHANTED_FOREST -> LearnGreen
            StoryWorldId.CLOUD_KINGDOM -> LearnPurple
            StoryWorldId.STAR_GALAXY -> LearnYellow
            StoryWorldId.DINO_VALLEY -> LearnOrange
            StoryWorldId.MUSIC_TOWN -> LearnBlue
            StoryWorldId.SWEET_BAKERY -> LearnBrown
            StoryWorldId.SUNNY_FARM -> LearnOrange
            StoryWorldId.ARCTIC_ICE -> LearnTeal
        }

        val variant = (chapterNumber - 1).mod(3)
        val title = when (variant) {
            0 -> lt("Unește Punctele 1 → $count", "Connect Path 1 → $count", "Relie les Points 1 → $count", "Une el Camino 1 → $count", "Verbinde 1 → $count", "Unisci il Sentiero 1 → $count")
            1 -> lt("Drumul Fermecat", "Magic Light Trail", "Chemin Lumineux", "Sendero Mágico", "Leuchtender Pfad", "Sentiero Luminoso")
            else -> lt("Cărarea lui ${resident.name.ro}", "${resident.name.en}'s Trail", "Route de ${resident.name.fr}", "Ruta de ${resident.name.es}", "${resident.name.de}s Pfad", "Via di ${resident.name.it}")
        }

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = title,
            narration = lt(
                "Unește cercurile în ordine 1 → 2 → 3${if (count == 4) " → 4" else ""} să trasezi drumul!",
                "Tap nodes in order 1 → 2 → 3${if (count == 4) " → 4" else ""} to light up the trail!",
                "Relie dans l'ordre 1 → 2 → 3${if (count == 4) " → 4" else ""} pour allumer la route !",
                "¡Conecta en orden 1 → 2 → 3${if (count == 4) " → 4" else ""}!",
                "Tippe der Reihe nach 1 → 2 → 3${if (count == 4) " → 4" else ""}!",
                "Tocca in ordine 1 → 2 → 3${if (count == 4) " → 4" else ""} per illuminare la via!"
            ),
            celebrationText = lt(
                "Ai luminat tot drumul magic!",
                "You connected the whole shining trail!",
                "Tu as illuminé tout le chemin !",
                "¡Iluminaste todo el camino mágico!",
                "Du hast den ganzen Zauberpfad erleuchtet!",
                "Hai illuminato tutto il sentiero magico!"
            ),
            props = picked.mapIndexed { idx, item ->
                StoryProp(
                    id = "${idPrefix}_node_$idx",
                    visualKind = item.kind,
                    tintColor = item.primary,
                    secondaryColor = item.secondary,
                    label = item.label,
                    spokenPhrase = item.phrase,
                    soundCue = item.cue,
                    isTarget = true
                )
            },
            mechanic = SceneMechanic.TracePath(
                lineColor = lineColor,
                stepLabels = picked.map { it.label }
            )
        )
    }

    fun buildSpotAndPopScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        chapterNumber: Int = 1
    ): StoryScene {
        val pool = rotatedWorldPool(worldId, chapterNumber, offset = 5)
        val targetItem = pool[0]
        val decoyItem = pool[1 % pool.size]
        val targetCount = if (difficulty == DifficultyLevel.DISCOVERY) 3 else 4
        val variant = (chapterNumber - 1).mod(3)

        val title = when (variant) {
            0 -> lt("Vânătoarea Iute!", "Quick Spot & Pop!", "Attrape le Bon !", "¡Busca y Toca!", "Schnell gefunden!", "Trova e Tocca!")
            1 -> lt("Doar pe ${targetItem.label.ro}!", "Only ${targetItem.label.en}!", "Que ${targetItem.label.fr} !", "¡Solo ${targetItem.label.es}!", "Nur ${targetItem.label.de}!", "Solo ${targetItem.label.it}!")
            else -> lt("Ochi Ageri în Mișcare", "Moving Target Dash", "Cible en Mouvement", "Aventura Rápida", "Bewegliche Ziele", "Sfida in Movimento")
        }

        val targetProp = StoryProp(
            id = "${idPrefix}_target",
            visualKind = targetItem.kind,
            tintColor = targetItem.primary,
            secondaryColor = targetItem.secondary,
            label = targetItem.label,
            spokenPhrase = targetItem.phrase,
            soundCue = targetItem.cue,
            isTarget = true
        )
        val decoyProp = StoryProp(
            id = "${idPrefix}_decoy",
            visualKind = decoyItem.kind,
            tintColor = decoyItem.primary,
            secondaryColor = decoyItem.secondary,
            label = decoyItem.label,
            spokenPhrase = decoyItem.phrase,
            soundCue = decoyItem.cue,
            isTarget = false
        )

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = title,
            narration = lt(
                "Atinge doar ${targetItem.label.ro.uppercase()} ($targetCount ori), fără ${decoyItem.label.ro}!",
                "Pop only ${targetItem.label.en.uppercase()} ($targetCount times), avoid ${decoyItem.label.en}!",
                "Touche seulement ${targetItem.label.fr.uppercase()} ($targetCount fois) !",
                "¡Toca solo ${targetItem.label.es.uppercase()} ($targetCount veces)!",
                "Tippe nur ${targetItem.label.de.uppercase()} ($targetCount-mal)!",
                "Tocca solo ${targetItem.label.it.uppercase()} ($targetCount volte)!"
            ),
            celebrationText = targetItem.phrase,
            props = listOf(targetProp),
            mechanic = SceneMechanic.SpotAndPop(
                targetCount = targetCount,
                decoyProp = decoyProp
            )
        )
    }

    fun buildBrushRevealScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        chapterNumber: Int = 1
    ): StoryScene {
        val pool = rotatedWorldPool(worldId, chapterNumber, offset = 6)
        val hiddenItem = pool.first()
        val patches = if (difficulty == DifficultyLevel.KINDERGARTEN) 6 else 4
        val variant = (chapterNumber - 1).mod(3)

        val (coverColor, coverLabel) = when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> LearnPurple to lt("Spumă Curcubeu", "Color Foam", "Mousse", "Espuma", "Farbschaum", "Schiuma")
            StoryWorldId.CORAL_LAGOON -> LearnTeal to lt("Spumă de Mare", "Sea Foam", "Écume", "Espuma", "Gischt", "Schiuma Marina")
            StoryWorldId.ENCHANTED_FOREST -> LearnOrange to lt("Frunze Pădure", "Leaf Pile", "Feuilles", "Hojas", "Laub", "Foglie")
            StoryWorldId.CLOUD_KINGDOM -> Color(0xFF7B9DFF) to lt("Ceață Pufoasă", "Cloud Mist", "Brume", "Niebla", "Wolkennebel", "Nebbia")
            StoryWorldId.STAR_GALAXY -> Color(0xFF563B9E) to lt("Praf de Stele", "Stardust", "Poussière", "Polvo Estelar", "Sternenstaub", "Polvere di Stelle")
            StoryWorldId.DINO_VALLEY -> Color(0xFFD68D47) to lt("Nisip Preistoric", "Dino Sand", "Sable", "Arena", "Sand", "Sabbia")
            StoryWorldId.MUSIC_TOWN -> LearnPink to lt("Cortină Muzicală", "Stage Curtain", "Rideau", "Telón", "Vorhang", "Sipario")
            StoryWorldId.SWEET_BAKERY -> Color(0xFFF080A8) to lt("Zahăr Pudră", "Sweet Sugar", "Sucre Glace", "Azúcar", "Zuckerguss", "Zucchero")
            StoryWorldId.SUNNY_FARM -> LearnYellow to lt("Paie Aurii", "Golden Straw", "Paille Dorée", "Paja Dorada", "Goldenes Stroh", "Paglia Dorata")
            StoryWorldId.ARCTIC_ICE -> Color(0xFFB3E5FC) to lt("Zăpadă Pufoasă", "Snow Drift", "Neige Douce", "Nieve Suave", "Schneedecke", "Neve Soffice")
        }

        val title = when (variant) {
            0 -> lt("Descoperă Surpriza!", "Wipe & Reveal!", "Efface et Découvre !", "¡Limpia y Descubre!", "Freiwischen!", "Pulisci e Scopri!")
            1 -> lt("Ce Stă Ascuns Sub ${coverLabel.ro}?", "Hidden Under ${coverLabel.en}!", "Caché Sous ${coverLabel.fr} !", "¡Bajo ${coverLabel.es}!", "Unter ${coverLabel.de}!", "Sotto ${coverLabel.it}!")
            else -> lt("Comoara Ștearsă de Praf", "Dust Off the Mystery", "Trésor Caché", "Tesoro Oculto", "Versteckter Schatz", "Tesoro Nascosto")
        }

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = title,
            narration = lt(
                "Șterge toate bucățile de ${coverLabel.ro.lowercase()} ca să vezi cine se ascunde!",
                "Tap all $patches patches of ${coverLabel.en.lowercase()} to uncover the surprise!",
                "Touche les $patches zones pour découvrir la surprise !",
                "¡Limpia las $patches zonas para descubrir la sorpresa!",
                "Wische alle $patches Felder frei!",
                "Pulisci tutte le $patches tessere per scoprire la sorpresa!"
            ),
            celebrationText = hiddenItem.phrase,
            props = listOf(
                StoryProp(
                    id = "${idPrefix}_hidden",
                    visualKind = hiddenItem.kind,
                    tintColor = hiddenItem.primary,
                    secondaryColor = hiddenItem.secondary,
                    label = hiddenItem.label,
                    spokenPhrase = hiddenItem.phrase,
                    soundCue = hiddenItem.cue,
                    isTarget = true
                )
            ),
            mechanic = SceneMechanic.BrushReveal(
                coverColor = coverColor,
                coverLabel = coverLabel,
                patchCount = patches
            )
        )
    }
}
