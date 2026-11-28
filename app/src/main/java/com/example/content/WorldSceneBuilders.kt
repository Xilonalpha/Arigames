package com.example.content

import androidx.compose.ui.graphics.Color
import com.example.model.CoverStyle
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
import com.example.ui.theme.LearnBrown
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnRed
import com.example.ui.theme.LearnTeal
import com.example.ui.theme.LearnYellow
import kotlin.random.Random

object WorldSceneBuilders {

    fun buildTapRevealScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        rng: Random,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val taps = if (difficulty == DifficultyLevel.KINDERGARTEN) 4 else 3
        val variant = (chapterNumber - 1).mod(3)

        val spec: Triple<LocalizedText, StoryProp, StoryProp> = when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> when (variant) {
                0 -> Triple(
                    lt("Floarea Fermecată", "Magic Flower Bloom", "Fleur Magique", "Flor Mágica", "Zauberblume", "Fiore Magico"),
                    StoryProp("${idPrefix}_a", PropVisualKind.PAINT_SPLASH, LearnRed, LearnYellow, lt("Strop", "Paint Drop", "Goutte", "Gota", "Tropfen", "Goccia"), lt("Picură!", "Tap!", "Touche !", "¡Toca!", "Tippe!", "Tocca!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.FLOWER, LearnPink, LearnYellow, lt("Floare Vie", "Vivid Flower", "Belle Fleur", "Linda Flor", "Bunte Blume", "Fiore Vivo"), lt("Înflorește colorat!", "Blooms brightly!", "Elle fleurit !", "¡Florece!", "Sie blüht!", "Sboccia!"), soundCue = SoundCue.CHIME, isTarget = true)
                )
                1 -> Triple(
                    lt("Coconul Fluturelui", "Butterfly Cocoon", "Cocon Papillon", "Capullo Mágico", "Schmetterling", "Bozzolo Magico"),
                    StoryProp("${idPrefix}_a", PropVisualKind.BALLOON, LearnPurple, LearnPink, lt("Balon", "Balloon", "Ballon", "Globo", "Ballon", "Palloncino"), lt("Atinge!", "Tap!", "Touche !", "¡Toca!", "Tippe!", "Tocca!"), soundCue = SoundCue.BOING, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.BUTTERFLY, LearnYellow, LearnOrange, lt("Fluture Auriu", "Gold Butterfly", "Papillon Or", "Mariposa", "Goldfalter", "Farfalla d'Oro"), lt("Zboară sus!", "Flutters free!", "Vole haut !", "¡Vuela libre!", "Fliegt hoch!", "Vola in alto!"), soundCue = SoundCue.CHIME, isTarget = true)
                )
                else -> Triple(
                    lt("Desenăm Curcubeul", "Draw the Rainbow", "Arc-en-Ciel", "Dibuja el Arcoíris", "Regenbogen malen", "Disegna l'Arcobaleno"),
                    StoryProp("${idPrefix}_a", PropVisualKind.CRAYON, LearnOrange, LearnYellow, lt("Creion", "Crayon", "Crayon", "Lápiz", "Stift", "Pastello"), lt("Desenăm!", "Draw!", "Dessine !", "¡Dibuja!", "Male!", "Disegna!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.RAINBOW_ARC, LearnRed, LearnPurple, lt("Curcubeu", "Rainbow", "Arc-en-ciel", "Arcoíris", "Regenbogen", "Arcobaleno"), lt("Curcubeu complet!", "Full rainbow!", "Bel arc-en-ciel !", "¡Arcoíris completo!", "Ganzer Regenbogen!", "Arcobaleno completo!"), soundCue = SoundCue.CHIME, isTarget = true)
                )
            }
            StoryWorldId.CORAL_LAGOON -> when (variant) {
                0 -> Triple(
                    lt("Scoica cu Comoară", "Treasure Shell", "Coquillage Trésor", "Concha Tesoro", "Schatzmuschel", "Conchiglia Tesoro"),
                    StoryProp("${idPrefix}_a", PropVisualKind.SEA_SHELL, LearnPink, LearnYellow, lt("Scoică", "Shell", "Coquillage", "Concha", "Muschel", "Conchiglia"), lt("Deschide!", "Open!", "Ouvre !", "¡Abre!", "Öffne!", "Apri!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.SHAPE_DIAMOND, LearnTeal, LearnYellow, lt("Diamant", "Sea Gem", "Diamant", "Gema", "Edelstein", "Gemma"), lt("Strălucește!", "Sparkles bright!", "Brille fort !", "¡Brilla!", "Funkelt hell!", "Brilla forte!"), soundCue = SoundCue.CHIME, isTarget = true)
                )
                1 -> Triple(
                    lt("Cântecul Balenei", "Whale Bubble Pop", "Chant de Baleine", "Canto de Ballena", "Wal-Blasen", "Canto della Balena"),
                    StoryProp("${idPrefix}_a", PropVisualKind.BUBBLE_GROUP, LearnBlue, LearnTeal, lt("Bule", "Bubbles", "Bulles", "Burbujas", "Blasen", "Bolle"), lt("Poc!", "Pop!", "Plop !", "¡Pop!", "Plopp!", "Pop!"), countBadge = taps, soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.ANIMAL_WHALE, LearnBlue, Color.White, lt("Balena Veselă", "Happy Whale", "Baleine Joyeuse", "Ballena Feliz", "Wal-Freund", "Balena Felice"), lt("Splash de apă!", "Big water splash!", "Grand plouf !", "¡Gran splash!", "Platsch!", "Grande splash!"), soundCue = SoundCue.BOING, isTarget = true)
                )
                else -> Triple(
                    lt("Prietenul din Corali", "Coral Reef Friend", "Ami du Corail", "Amigo del Coral", "Korallenfreund", "Amico del Corallo"),
                    StoryProp("${idPrefix}_a", PropVisualKind.BOAT_SAIL, LearnTeal, Color.White, lt("Bărcuța", "Sailboat", "Bateau", "Barco", "Segelboot", "Barchetta"), lt("Vâslim!", "Sail!", "Vogue !", "¡Navega!", "Segle!", "Naviga!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.ANIMAL_OCTOPUS, LearnPurple, LearnPink, lt("Caracatița", "Octopus", "Pieuvre", "Pulpo", "Krake", "Polpo"), lt("Salut cu 8 brațe!", "Eight-arm hello!", "Coucou à 8 bras !", "¡Hola con 8 brazos!", "Acht-Arm-Hallo!", "Ciao con 8 braccia!"), soundCue = SoundCue.CHIME, isTarget = true)
                )
            }
            StoryWorldId.ENCHANTED_FOREST -> when (variant) {
                0 -> Triple(
                    lt("Ghinda Ursulețului", "Bear's Magic Acorn", "Gland Magique", "Bellota Mágica", "Zaubereichel", "Ghianda Magica"),
                    StoryProp("${idPrefix}_a", PropVisualKind.FOREST_ACORN, LearnBrown, LearnOrange, lt("Ghindă", "Acorn", "Gland", "Bellota", "Eichel", "Ghianda"), lt("Bate ușor!", "Knock!", "Toc-toc !", "¡Toc-toc!", "Klopf!", "Toc-toc!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.ANIMAL_BEAR, LearnBrown, LearnOrange, lt("Ursul Vesel", "Happy Bear", "Ours Joyeux", "Oso Feliz", "Bär", "Orso Felice"), lt("Mor-mor vesel!", "Happy bear hug!", "Gros câlin !", "¡Abrazo de oso!", "Bärenumarmung!", "Abbraccio d'orso!"), soundCue = SoundCue.ANIMAL_BEAR, isTarget = true)
                )
                1 -> Triple(
                    lt("Căsuța Ciupercuței", "Mushroom House", "Maison Champignon", "Casita de Seta", "Pilzhaus", "Casetta Fungo"),
                    StoryProp("${idPrefix}_a", PropVisualKind.FOREST_MUSHROOM, LearnRed, Color.White, lt("Ciupercuță", "Mushroom", "Champignon", "Seta", "Pilz", "Fungo"), lt("Cine e?", "Who's in?", "Qui est là ?", "¿Quién vive?", "Wer da?", "Chi c'è?"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.ANIMAL_OWL, LearnPurple, LearnYellow, lt("Bufnița", "Wise Owl", "Hibou", "Búho", "Eule", "Gufo"), lt("Hu-hu! Bună!", "Whoo! Hello!", "Hou ! Coucou !", "¡Uh! ¡Hola!", "Hu-hu! Hallo!", "Uhu! Ciao!"), soundCue = SoundCue.ANIMAL_OWL, isTarget = true)
                )
                else -> Triple(
                    lt("Stupul cu Miere", "Honey Blossom Wake", "Réveil de la Ruche", "Despierta Abejita", "Bienenwecken", "Risveglio dell'Ape"),
                    StoryProp("${idPrefix}_a", PropVisualKind.ANIMAL_FROG, LearnGreen, LearnYellow, lt("Broscuța", "Frog", "Grenouille", "Rana", "Frosch", "Rana"), lt("Oac-oac!", "Ribbit!", "Croa !", "¡Croac!", "Quak!", "Cra-cra!"), soundCue = SoundCue.ANIMAL_FROG, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.ANIMAL_BEE, LearnYellow, LearnBrown, lt("Albina", "Busy Bee", "Abeille", "Abeja", "Biene", "Ape"), lt("Bzzz! Zumzet vesel!", "Bzzz! Happy buzz!", "Bzzz ! Joyeux !", "¡Bzzz! ¡Feliz!", "Bzzz! Summ!", "Bzzz! Evviva!"), soundCue = SoundCue.ANIMAL_BEE, isTarget = true)
                )
            }
            StoryWorldId.CLOUD_KINGDOM -> when (variant) {
                0 -> Triple(
                    lt("Soarele din Nori", "Sun Behind Clouds", "Soleil Caché", "Sol Escondido", "Sonne wecken", "Sole tra le Nuvole"),
                    StoryProp("${idPrefix}_a", PropVisualKind.CLOUD_SMALL, LearnBlue, Color.White, lt("Norișor", "Little Cloud", "Nuage", "Nube", "Wolke", "Nuvola"), lt("Suflă norul!", "Tap cloud!", "Touche !", "¡Toca!", "Tippe!", "Tocca!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.SUN_DAY, LearnYellow, LearnOrange, lt("Soarele", "Sunshine", "Soleil", "Sol", "Sonne", "Sole"), lt("Bună dimineața!", "Bright sunshine!", "Bonjour soleil !", "¡Sol brillante!", "Sonnenschein!", "Buongiorno sole!"), soundCue = SoundCue.CHIME, isTarget = true)
                )
                1 -> Triple(
                    lt("Cartea Veseliei", "Happy Storybook", "Livre Joyeux", "Libro Feliz", "Freudenbuch", "Libro Felice"),
                    StoryProp("${idPrefix}_a", PropVisualKind.ROUTINE_BOOK, LearnOrange, LearnYellow, lt("Carte", "Storybook", "Livre", "Libro", "Buch", "Libro"), lt("Deschide!", "Open!", "Ouvre !", "¡Abre!", "Öffne!", "Apri!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.MOOD_HAPPY, LearnYellow, LearnOrange, lt("Zâmbet", "Big Smile", "Sourire", "Sonrisa", "Lachen", "Sorriso"), lt("Ce veselie!", "So happy!", "Très joyeux !", "¡Qué feliz!", "So fröhlich!", "Che gioia!"), soundCue = SoundCue.CHIME, isTarget = true)
                )
                else -> Triple(
                    lt("Luna de Noapte Bună", "Goodnight Moon Reveal", "Lune Douce", "Luna Buenas Noches", "Gute-Nacht-Mond", "Luna Buonanotte"),
                    StoryProp("${idPrefix}_a", PropVisualKind.CLOUD_BIG, LearnPurple, Color.White, lt("Nor Pufos", "Fluffy Cloud", "Gros Nuage", "Nube Grande", "Große Wolke", "Nuvola Grande"), lt("Pufos!", "Fluffy!", "Doux !", "¡Suave!", "Flauschig!", "Soffice!"), soundCue = SoundCue.BOING, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.MOON_NIGHT, LearnPurple, LearnYellow, lt("Luna", "Moon", "Lune", "Luna", "Mond", "Luna"), lt("Noapte bună!", "Sweet dreams!", "Bonne nuit !", "¡Buenas noches!", "Gute Nacht!", "Sogni d'oro!"), soundCue = SoundCue.CHIME, isTarget = true)
                )
            }
            StoryWorldId.STAR_GALAXY -> when (variant) {
                0 -> Triple(
                    lt("Lansează Racheta!", "Rocket Blast Off!", "Décollage Fusée !", "¡Despega el Cohete!", "Raketenstart!", "Lancio del Razzo!"),
                    StoryProp("${idPrefix}_a", PropVisualKind.ASTRONAUT_HELMET, LearnBlue, Color.White, lt("Cască", "Helmet", "Casque", "Casco", "Helm", "Casco"), lt("3... 2... 1!", "3... 2... 1!", "3... 2... 1 !", "¡3... 2... 1!", "3... 2... 1!", "3... 2... 1!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.ROCKET, LearnRed, LearnYellow, lt("Racheta", "Rocket", "Fusée", "Cohete", "Rakete", "Razzo"), lt("Vuuuum spre stele!", "Whoosh to stars!", "Vroum !", "¡Fiuuu!", "Wusch!", "Vuuuum!"), soundCue = SoundCue.ROCKET_WHOOSH, isTarget = true)
                )
                1 -> Triple(
                    lt("Planeta cu Inele", "Ringed Planet Pop", "Planète Anneaux", "Planeta con Anillos", "Ringplanet", "Pianeta ad Anelli"),
                    StoryProp("${idPrefix}_a", PropVisualKind.COMET, LearnYellow, LearnOrange, lt("Cometă", "Comet", "Comète", "Cometa", "Komet", "Cometa"), lt("Zoom!", "Zoom!", "Vroum !", "¡Zum!", "Saus!", "Zoom!"), soundCue = SoundCue.CHIME, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.PLANET_SATURN, LearnOrange, LearnYellow, lt("Saturn", "Saturn", "Saturne", "Saturno", "Saturn", "Saturno"), lt("Inele strălucitoare!", "Glowing rings!", "Beaux anneaux !", "¡Anillos brillantes!", "Tolle Ringe!", "Anelli brillanti!"), soundCue = SoundCue.ROCKET_WHOOSH, isTarget = true)
                )
                else -> Triple(
                    lt("Salutul Extraterestrului", "Alien UFO Greeting", "Coucou Alien", "Hola Alienígena", "Alien-Gruß", "Saluto Alieno"),
                    StoryProp("${idPrefix}_a", PropVisualKind.UFO_SAUCER, LearnPurple, LearnTeal, lt("OZN", "UFO", "Soucoupe", "OVNI", "Ufo", "UFO"), lt("Bip-bop!", "Beep-bop!", "Bip-bop !", "¡Bip-bop!", "Piep!", "Bip-bop!"), soundCue = SoundCue.UFO_ZAP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.ALIEN_FRIEND, LearnGreen, LearnYellow, lt("Extraterestru", "Alien Buddy", "Petit Alien", "Alienígena", "Alien-Freund", "Alieno"), lt("Salut din cosmos!", "Cosmic hello!", "Salut cosmique !", "¡Hola espacial!", "Hallo aus dem All!", "Ciao spaziale!"), soundCue = SoundCue.UFO_ZAP, isTarget = true)
                )
            }
            StoryWorldId.DINO_VALLEY -> when (variant) {
                0 -> Triple(
                    lt("Eclozează Oul de Dino!", "Hatch the Dino Egg!", "Éclosion du Dino !", "¡Nace el Dino!", "Dino-Ei schlüpft!", "Schiudi l'Uovo Dino!"),
                    StoryProp("${idPrefix}_a", PropVisualKind.DINO_EGG, LearnYellow, LearnOrange, lt("Ou Magic", "Magic Egg", "Œuf Magique", "Huevo Mágico", "Zauber-Ei", "Uovo Magico"), lt("Atinge!", "Tap!", "Touche !", "¡Toca!", "Tippe!", "Tocca!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.DINO_TREX, LearnGreen, LearnYellow, lt("Pui Dino", "Baby T-Rex", "Bébé T-Rex", "Bebé T-Rex", "Baby T-Rex", "Cucciolo T-Rex"), lt("Raaawr!", "Raaawr!", "Graou !", "¡Raaawr!", "Raaawr!", "Raaawr!"), soundCue = SoundCue.DINO_ROAR, isTarget = true)
                )
                1 -> Triple(
                    lt("Urmele Misterioase", "Follow Dino Footprints", "Traces de Dino", "Huellas de Dino", "Dino-Spuren", "Orme di Dino"),
                    StoryProp("${idPrefix}_a", PropVisualKind.DINO_FOOTPRINT, LearnBrown, LearnOrange, lt("Urmă", "Footprint", "Empreinte", "Huella", "Spur", "Orma"), lt("Trop-trop!", "Stomp!", "Patatras !", "¡Pum!", "Stampf!", "Tonf!"), soundCue = SoundCue.DRUM_BOOM, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.DINO_LONGNECK, LearnTeal, LearnGreen, lt("Dino Gât-Lung", "Longneck Dino", "Diplodocus", "Cuello Largo", "Langhals", "Diplodoco"), lt("Munch! Bună!", "Hello dino!", "Coucou dino !", "¡Hola dino!", "Hallo Dino!", "Ciao dino!"), soundCue = SoundCue.DINO_ROAR, isTarget = true)
                )
                else -> Triple(
                    lt("Chihlimbarul Preistoric", "Amber Volcano Wake", "Ambre & Volcan", "Ámbar y Volcán", "Bernstein-Vulkan", "Ambra e Vulcano"),
                    StoryProp("${idPrefix}_a", PropVisualKind.DINO_AMBER, LearnOrange, LearnYellow, lt("Chihlimbar", "Amber", "Ambre", "Ámbar", "Bernstein", "Ambra"), lt("Strălucește!", "Glow!", "Brille !", "¡Brilla!", "Funkel!", "Brilla!"), soundCue = SoundCue.CHIME, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.VOLCANO_HAPPY, LearnBrown, LearnOrange, lt("Vulcan Vesel", "Happy Volcano", "Volcan Joyeux", "Volcán Feliz", "Vulkan", "Vulcano Allegro"), lt("Bum! Artificii!", "Boom! Happy sparks!", "Boum ! Étincelles !", "¡Bum! ¡Chispas!", "Bumm! Funken!", "Bum! Scintille!"), soundCue = SoundCue.DRUM_BOOM, isTarget = true)
                )
            }
            StoryWorldId.MUSIC_TOWN -> when (variant) {
                0 -> Triple(
                    lt("Nota Fermecată", "Magic Note Xylophone", "Note & Xylophone", "Nota y Xilófono", "Note & Xylophon", "Nota e Xilofono"),
                    StoryProp("${idPrefix}_a", PropVisualKind.MUSIC_NOTE, LearnPurple, LearnPink, lt("Notă", "Music Note", "Note", "Nota", "Note", "Nota"), lt("La-la!", "La-la!", "La-la !", "¡La-la!", "La-la!", "La-la!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.XYLOPHONE, LearnPurple, LearnYellow, lt("Xilofon", "Xylophone", "Xylophone", "Xilófono", "Xylophon", "Xilofono"), lt("Ding-dong-ding!", "Ding-dong-ding!", "Ding !", "¡Ding-dong!", "Klingeling!", "Din-don!"), soundCue = SoundCue.XYLOPHONE_SCALE, isTarget = true)
                )
                1 -> Triple(
                    lt("Fanfara Orașului", "Town Brass Fanfare", "Fanfare Joyeuse", "Fanfarria Alegre", "Stadtfanfare", "Fanfara Allegra"),
                    StoryProp("${idPrefix}_a", PropVisualKind.DRUM, LearnRed, LearnYellow, lt("Tobă", "Drum", "Tambour", "Tambor", "Trommel", "Tamburo"), lt("Bum-bum!", "Boom!", "Boum !", "¡Bum!", "Bumm!", "Bum!"), soundCue = SoundCue.DRUM_BOOM, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.TRUMPET, LearnYellow, LearnOrange, lt("Trompetă", "Trumpet", "Trompette", "Trompeta", "Trompete", "Tromba"), lt("Ta-daaa!", "Ta-daaa!", "Ta-da !", "¡Ta-da!", "Täterätä!", "Ta-daaa!"), soundCue = SoundCue.ANIMAL_ELEPHANT, isTarget = true)
                )
                else -> Triple(
                    lt("Trenul Muzical", "Musical Choo-Choo", "Train Musical", "Tren Musical", "Musikzug", "Trenino Musicale"),
                    StoryProp("${idPrefix}_a", PropVisualKind.TRAIN_CHOO, LearnBlue, LearnRed, lt("Trenuleț", "Train", "Train", "Tren", "Zug", "Trenino"), lt("Uuu-uuu!", "Choo-choo!", "Tchou !", "¡Chú-chú!", "Tschu!", "Ciuf-ciuf!"), soundCue = SoundCue.TRAIN_CHOO, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.GUITAR, LearnOrange, LearnBrown, lt("Chitară", "Guitar", "Guitare", "Guitarra", "Gitarre", "Chitarra"), lt("Tring-tring!", "Strum!", "Dring !", "¡Tring!", "Kling!", "Tring!"), soundCue = SoundCue.GUITAR_TWANG, isTarget = true)
                )
            }
            StoryWorldId.SWEET_BAKERY -> when (variant) {
                0 -> Triple(
                    lt("Coacem Brioșa!", "Bake the Cupcake!", "Cuire le Cupcake !", "¡Hornea el Cupcake!", "Cupcake backen!", "Prepara il Cupcake!"),
                    StoryProp("${idPrefix}_a", PropVisualKind.COOKIE, LearnBrown, LearnYellow, lt("Aluat", "Batter", "Pâte", "Masa", "Teig", "Impasto"), lt("Amestecăm!", "Mix!", "Mélange !", "¡Mezcla!", "Rühren!", "Mescola!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.CUPCAKE, LearnPink, LearnYellow, lt("Brioșă", "Cupcake", "Cupcake", "Magdalena", "Cupcake", "Cupcake"), lt("Miam! Gata!", "Yum! Ready!", "Miam ! Prêt !", "¡Ñam! ¡Listo!", "Lecker!", "Gnam! Pronto!"), soundCue = SoundCue.CHIME, isTarget = true)
                )
                1 -> Triple(
                    lt("Tortul de Sărbătoare", "Party Cake Surprise", "Gâteau de Fête", "Tarta de Fiesta", "Festtorte", "Torta di Festa"),
                    StoryProp("${idPrefix}_a", PropVisualKind.FRUIT_BERRY, LearnBlue, LearnPurple, lt("Afine", "Berries", "Myrtilles", "Arándanos", "Beeren", "Mirtilli"), lt("Decorăm!", "Decorate!", "Décore !", "¡Decora!", "Verzieren!", "Decora!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.BIRTHDAY_CAKE, LearnPink, LearnYellow, lt("Tort Festiv", "Party Cake", "Gâteau Fête", "Tarta", "Festtorte", "Torta"), lt("La mulți ani!", "Hooray! Cake!", "Hourra !", "¡Viva!", "Hurra!", "Evviva!"), soundCue = SoundCue.CHIME, isTarget = true)
                )
                else -> Triple(
                    lt("Desertul Înghețat", "Sundae Ice Cream", "Coupe Glacée", "Copa de Helado", "Eisbecher", "Coppa Gelato"),
                    StoryProp("${idPrefix}_a", PropVisualKind.DONUT, LearnPink, LearnYellow, lt("Gogoașă", "Donut", "Beignet", "Rosquilla", "Donut", "Ciambella"), lt("Încă un pic!", "Tap!", "Touche !", "¡Toca!", "Tippe!", "Tocca!"), soundCue = SoundCue.BOING, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.ICE_CREAM, LearnTeal, LearnPink, lt("Înghețată", "Ice Cream", "Glace", "Helado", "Eis", "Gelato"), lt("Răcoros și dulce!", "Sweet & cool!", "Glace fraîche !", "¡Rico helado!", "Kühles Eis!", "Dolce gelato!"), soundCue = SoundCue.CHIME, isTarget = true)
                )
            }
            StoryWorldId.SUNNY_FARM -> when (variant) {
                0 -> Triple(
                    lt("Coșul din Hambar", "Barn Hay Surprise", "Grange Surprise", "Sorpresa en el Granero", "Scheunen-Spaß", "Sorpresa nel Fienile"),
                    StoryProp("${idPrefix}_a", PropVisualKind.FARM_HAY, LearnYellow, LearnOrange, lt("Fân", "Hay Bale", "Foin", "Heno", "Heuballen", "Fieno"), lt("Ridică fânul!", "Tap hay!", "Touche !", "¡Toca!", "Tippe!", "Tocca!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.FARM_CHICK, LearnYellow, LearnOrange, lt("Puișor", "Little Chick", "Poussin", "Pollito", "Küken", "Pulcino"), lt("Piu-piu! Bună!", "Peep-peep! Hello!", "Piou-piou !", "¡Pío-pío!", "Piep-piep!", "Pio-pio! Ciao!"), soundCue = SoundCue.BIRD_CHIRP, isTarget = true)
                )
                1 -> Triple(
                    lt("Tractorul de Dimineață", "Start the Tractor", "Démarre le Tracteur", "Arranca el Tractor", "Traktor starten", "Avvia il Trattore"),
                    StoryProp("${idPrefix}_a", PropVisualKind.FARM_BARN, LearnRed, Color.White, lt("Hambar", "Red Barn", "Grange", "Granero", "Scheune", "Fienile"), lt("Deschide!", "Open!", "Ouvre !", "¡Abre!", "Öffne!", "Apri!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.FARM_TRACTOR, LearnGreen, LearnYellow, lt("Tractorul", "Tractor", "Tracteur", "Tractor", "Traktor", "Trattore"), lt("Brum-brum la muncă!", "Chug-chug! Off we go!", "Vroum !", "¡Brum-brum!", "Brumm!", "Brum-brum!"), soundCue = SoundCue.TRACTOR_CHUG, isTarget = true)
                )
                else -> Triple(
                    lt("Grădina cu Morcovi", "Garden Harvest Pop", "Récolte du Jardin", "Cosecha del Huerto", "Gartenernte", "Raccolto dell'Orto"),
                    StoryProp("${idPrefix}_a", PropVisualKind.FARM_CORN, LearnYellow, LearnGreen, lt("Porumb", "Corn", "Maïs", "Maíz", "Mais", "Mais"), lt("Curăță!", "Tap!", "Touche !", "¡Toca!", "Tippe!", "Tocca!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.ANIMAL_COW, Color.White, LearnBrown, lt("Văcuța", "Friendly Cow", "Vache", "Vaca", "Kuh", "Mucca"), lt("Muuu! Ce bunătate!", "Mooo! Tasty!", "Meuh !", "¡Muuu!", "Muh!", "Muuu! Che buono!"), soundCue = SoundCue.ANIMAL_COW, isTarget = true)
                )
            }
            StoryWorldId.ARCTIC_ICE -> when (variant) {
                0 -> Triple(
                    lt("Surpriza din Iglu", "Igloo Hatch Wake", "Surprise Igloo", "Sorpresa en el Iglú", "Iglu-Überraschung", "Sorpresa nell'Igloo"),
                    StoryProp("${idPrefix}_a", PropVisualKind.ARCTIC_IGLOO, LearnBlue, Color.White, lt("Iglu", "Snow Igloo", "Iglou", "Iglú", "Iglu", "Igloo"), lt("Bate ușor!", "Knock!", "Toc-toc !", "¡Toc!", "Klopf!", "Toc-toc!"), soundCue = SoundCue.ICE_TINKLE, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.ARCTIC_PENGUIN, LearnBlue, LearnOrange, lt("Pinguinul", "Baby Penguin", "Pingouin", "Pingüino", "Pinguin", "Pinguino"), lt("Plic-plic! Bună!", "Waddle-waddle! Hi!", "Coucou !", "¡Hola!", "Hallo!", "Ciao!"), soundCue = SoundCue.PENGUIN_CHIRP, isTarget = true)
                )
                1 -> Triple(
                    lt("Sania de Zăpadă", "Sled Adventure Launch", "Luge des Neiges", "Trineo Veloz", "Schlittenfahrt", "Slitta sulla Neve"),
                    StoryProp("${idPrefix}_a", PropVisualKind.ARCTIC_PINE_SNOWY, LearnGreen, Color.White, lt("Brad Înzăpezit", "Snowy Pine", "Sapin Blanc", "Pino Nevado", "Schneetanne", "Abete Innevato"), lt("Pornește!", "Ready!", "Prêt !", "¡Listo!", "Los!", "Pronti!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.ARCTIC_SLED, LearnBrown, LearnRed, lt("Săniuța", "Snow Sled", "Luge", "Trineo", "Schlitten", "Slitta"), lt("Vuuuum pe zăpadă!", "Whoosh down the hill!", "Glisse vite !", "¡Fiuuu!", "Saus!", "Vuuuum sulla neve!"), soundCue = SoundCue.WIND_WHOOSH, isTarget = true)
                )
                else -> Triple(
                    lt("Narvalul și Aurora", "Aurora Narwhal Magic", "Aurore Boréale", "Aurora y Narval", "Polarlicht-Zauber", "Aurora Magica"),
                    StoryProp("${idPrefix}_a", PropVisualKind.ARCTIC_ICICLE, LearnTeal, Color.White, lt("Cristal", "Ice Crystal", "Glaçon", "Hielo", "Eiskristall", "Ghiacciolo"), lt("Cling-cling!", "Sparkle!", "Brille !", "¡Brilla!", "Funkel!", "Brilla!"), soundCue = SoundCue.ICE_TINKLE, isTarget = true),
                    StoryProp("${idPrefix}_b", PropVisualKind.ARCTIC_AURORA, LearnGreen, LearnPurple, lt("Aurora Boreală", "Aurora Lights", "Aurore Boréale", "Aurora", "Polarlicht", "Aurora"), lt("Lumini magice pe cer!", "Dancing sky lights!", "Lumières du nord !", "¡Luces del norte!", "Polarlichter!", "Luci danzanti!"), soundCue = SoundCue.CHIME, isTarget = true)
                )
            }
        }

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = spec.first,
            narration = lt(
                "Ajută-l pe ${resident.name.ro}! Atinge de $taps ori pentru o surpriză!",
                "Help ${resident.name.en}! Tap $taps times to reveal the surprise!",
                "Aide ${resident.name.fr} ! Touche $taps fois pour la surprise !",
                "¡Ayuda a ${resident.name.es}! ¡Toca $taps veces!",
                "Hilf ${resident.name.de}! Tippe $taps-mal für eine Überraschung!",
                "Aiuta ${resident.name.it}! Tocca $taps volte per la sorpresa!"
            ),
            celebrationText = spec.third.spokenPhrase,
            props = listOf(spec.second, spec.third),
            mechanic = SceneMechanic.TapReveal(
                requiredTaps = taps,
                tapCue = spec.second.soundCue,
                revealCue = spec.third.soundCue,
                stagePrompts = listOf(
                    lt("Încă puțin... se trezește!", "Almost there... waking up!", "Presque... ça bouge !", "¡Casi... se mueve!", "Gleich... es wackelt!", "Quasi... si muove!"),
                    lt("Încă o atingere magică!", "One more magic tap!", "Encore une touche !", "¡Un toque más!", "Noch ein Tipp!", "Ancora un tocco!")
                )
            )
        )
    }

    fun buildFeedBuddyScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        rng: Random,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val variant = (chapterNumber - 1).mod(3)
        val needed = if (difficulty == DifficultyLevel.KINDERGARTEN) 3 else 2

        val allWorld = StoryVocabulary.itemsForWorld(worldId)
        val (goodCandidates, distractorCandidates, chapterTitle, customPrompt) = when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> QuadFeed(
                allWorld.filter { it.kind == PropVisualKind.FLOWER },
                allWorld.filter { it.kind in setOf(PropVisualKind.CRAYON, PropVisualKind.PAINT_SPLASH) },
                when (variant) {
                    0 -> lt("Nectar pentru Floricele", "Flower Nectar Snack", "Goûter de Fleurs", "Néctar de Flores", "Blüten-Nektar", "Nettare dei Fiori")
                    1 -> lt("Petale Parfumate", "Sweet Petal Picnic", "Pique-Nique Fleuri", "Pétalos Dulces", "Blüten-Picknick", "Picnic di Petali")
                    else -> lt("Flori de Curcubeu", "Rainbow Bloom Feast", "Fête des Fleurs", "Fiesta Floral", "Blumenfest", "Festa dei Fiori")
                },
                lt(
                    "Dă-i lui ${resident.name.ro} $needed flori parfumate (nu creioane)!",
                    "Give ${resident.name.en} $needed sweet flowers (not crayons)!",
                    "Donne $needed jolies fleurs à ${resident.name.fr} !",
                    "¡Dale $needed flores a ${resident.name.es}!",
                    "Gib ${resident.name.de} $needed bunte Blumen!",
                    "Dai a ${resident.name.it} $needed bei fiori!"
                )
            )
            StoryWorldId.CORAL_LAGOON -> QuadFeed(
                allWorld.filter { it.kind in setOf(PropVisualKind.SEA_FISH, PropVisualKind.SEA_SHELL, PropVisualKind.BUBBLE_GROUP) },
                allWorld.filter { it.kind in setOf(PropVisualKind.BOAT_SAIL, PropVisualKind.SHAPE_SQUARE, PropVisualKind.SHAPE_TRIANGLE) },
                when (variant) {
                    0 -> lt("Gustarea lui Otto", "Otto's Ocean Lunch", "Déjeuner d'Otto", "Almuerzo de Otto", "Ottos Seeschmaus", "Pranzo di Otto")
                    1 -> lt("Scoici și Peștișori", "Shells & Fish Feast", "Coquillages & Poissons", "Conchas y Peces", "Muscheln & Fische", "Conchiglie e Pesci")
                    else -> lt("Prânzul din Lagună", "Lagoon Snack Time", "Goûter du Lagon", "Merienda Marina", "Lagunen-Snack", "Merenda in Laguna")
                },
                lt(
                    "${resident.name.ro} vrea $needed gustări din mare!",
                    "${resident.name.en} wants $needed ocean treats!",
                    "${resident.name.fr} veut $needed délices marins !",
                    "¡${resident.name.es} quiere $needed premios del mar!",
                    "${resident.name.de} möchte $needed Meeressnacks!",
                    "${resident.name.it} vuole $needed spuntini del mare!"
                )
            )
            StoryWorldId.ENCHANTED_FOREST -> QuadFeed(
                allWorld.filter { it.kind in setOf(PropVisualKind.FOREST_ACORN, PropVisualKind.FOREST_MUSHROOM) } + listOf(
                    VocabItem("forest_acorn_gold", PropVisualKind.FOREST_ACORN, LearnYellow, LearnOrange, lt("Ghindă Aurie", "Golden Acorn", "Gland Doré", "Bellota Dorada", "Goldeichel", "Ghianda d'Oro"), lt("Ghindă dulce!", "Sweet acorn!", "Bon gland !", "¡Rica bellota!", "Süße Eichel!", "Dolce ghianda!"), SoundCue.CRUNCH_BITE)
                ),
                allWorld.filter { it.kind in setOf(PropVisualKind.ANIMAL_OWL, PropVisualKind.ANIMAL_BEE, PropVisualKind.ANIMAL_FROG) },
                when (variant) {
                    0 -> lt("Coșul cu Ghinde", "Acorn & Mushroom Basket", "Panier des Bois", "Cesta del Bosque", "Waldkorb", "Cesto del Bosco")
                    1 -> lt("Picnic sub Copaci", "Woodland Picnic", "Pique-Nique Forêt", "Picnic en el Bosque", "Waldpicknick", "Picnic nel Bosco")
                    else -> lt("Bunătăți de Pădure", "Forest Harvest", "Récolte Magique", "Cosecha del Bosque", "Waldernte", "Raccolto del Bosco")
                },
                lt(
                    "Hrănește prietenul din pădure cu $needed ciupercuțe și ghinde!",
                    "Feed your forest buddy $needed acorns & mushrooms!",
                    "Donne $needed glands et champignons à ${resident.name.fr} !",
                    "¡Alimenta a ${resident.name.es} con $needed bellotas y setas!",
                    "Füttere ${resident.name.de} mit $needed Eicheln & Pilzen!",
                    "Dai a ${resident.name.it} $needed ghiande e funghi!"
                )
            )
            StoryWorldId.CLOUD_KINGDOM -> QuadFeed(
                allWorld.filter { it.kind in setOf(PropVisualKind.ROUTINE_BOOK, PropVisualKind.ROUTINE_TOOTHBRUSH, PropVisualKind.ROUTINE_SOAP) },
                allWorld.filter { it.kind in setOf(PropVisualKind.RAINDROP, PropVisualKind.SNOWFLAKE, PropVisualKind.CLOUD_SMALL) },
                when (variant) {
                    0 -> lt("Pregătim Ghiozdanul", "Pack Kindergarten Bag", "Prépare le Cartable", "Prepara la Mochila", "Rucksack packen", "Prepara lo Zaino")
                    1 -> lt("Obiceiuri Sănătoase", "Healthy Habits Helper", "Bonnes Habitudes", "Buenos Hábitos", "Gute Gewohnheiten", "Buone Abitudini")
                    else -> lt("Trusa de Grădiniță", "Morning Helper Kit", "Kit du Matin", "Kit de Mañana", "Morgen-Set", "Kit del Mattino")
                },
                lt(
                    "Adună $needed obiecte de grădiniță pentru ${resident.name.ro}!",
                    "Give ${resident.name.en} $needed kindergarten routine helpers!",
                    "Donne $needed objets de routine à ${resident.name.fr} !",
                    "¡Dale a ${resident.name.es} $needed objetos de rutina!",
                    "Gib ${resident.name.de} $needed Kita-Helfer!",
                    "Dai a ${resident.name.it} $needed oggetti per l'asilo!"
                )
            )
            StoryWorldId.STAR_GALAXY -> QuadFeed(
                allWorld.filter { it.kind in setOf(PropVisualKind.COMET, PropVisualKind.PLANET_SATURN) } + listOf(
                    VocabItem("comet_pink", PropVisualKind.COMET, LearnPink, LearnYellow, lt("Cometă Roz", "Pink Comet", "Comète Rose", "Cometa Rosa", "Rosa Komet", "Cometa Rosa"), lt("Energie cosmică!", "Cosmic boost!", "Énergie !", "¡Energía!", "Energie!", "Energia!"), SoundCue.CHIME)
                ),
                allWorld.filter { it.kind in setOf(PropVisualKind.ASTRONAUT_HELMET, PropVisualKind.UFO_SAUCER) },
                when (variant) {
                    0 -> lt("Combustibil Galactic", "Nova's Cosmic Treats", "Goûter Cosmique", "Energía Espacial", "Sternen-Snacks", "Spuntini Cosmici")
                    1 -> lt("Prânzul de Comete", "Comet Energy Feast", "Festin de Comètes", "Fiesta Cometa", "Kometen-Fest", "Festa di Comete")
                    else -> lt("Gustare Interstelară", "Space Fuel Delivery", "Carburant Spatial", "Combustible Estelar", "Weltraum-Treibstoff", "Carburante Spaziale")
                },
                lt(
                    "${resident.name.ro} vrea $needed comete și planete magice!",
                    "${resident.name.en} wants $needed comets & planets!",
                    "${resident.name.fr} veut $needed comètes et planètes !",
                    "¡${resident.name.es} quiere $needed cometas y planetas!",
                    "${resident.name.de} möchte $needed Kometen & Planeten!",
                    "${resident.name.it} vuole $needed comete e pianeti!"
                )
            )
            StoryWorldId.DINO_VALLEY -> QuadFeed(
                listOf(
                    allWorld.first { it.kind == PropVisualKind.PALM_TREE },
                    VocabItem("palm_gold", PropVisualKind.PALM_TREE, LearnTeal, LearnGreen, lt("Frunze Fragede", "Fresh Leaves", "Jeunes Feuilles", "Hojas Tiernas", "Frische Blätter", "Foglie Fresche"), lt("Munch-munch!", "Crunchy!", "Miam !", "¡Ñam!", "Mampf!", "Gnam!"), SoundCue.CRUNCH_BITE),
                    VocabItem("palm_sun", PropVisualKind.PALM_TREE, LearnYellow, LearnBrown, lt("Frunze Aurii", "Sun Leaves", "Feuilles d'Or", "Hojas Doradas", "Goldblätter", "Foglie d'Oro"), lt("Delicios!", "Tasty leaves!", "Délicieux !", "¡Delicioso!", "Lecker!", "Delizioso!"), SoundCue.CRUNCH_BITE)
                ),
                allWorld.filter { it.kind in setOf(PropVisualKind.VOLCANO_HAPPY, PropVisualKind.DINO_FOOTPRINT, PropVisualKind.DINO_EGG) },
                when (variant) {
                    0 -> lt("Frunze pentru Dino", "Dino Leaf Lunch", "Feuilles pour Dino", "Hojas para Dino", "Dino-Blattmahlzeit", "Foglie per Dino")
                    1 -> lt("Ospățul Preistoric", "Jungle Palm Feast", "Festin de Palmes", "Fiesta de Palmeras", "Palmenfest", "Festa delle Palme")
                    else -> lt("Gustarea lui Rex", "Rex's Green Picnic", "Pique-Nique de Rex", "Picnic de Rex", "Rex' Picknick", "Picnic di Rex")
                },
                lt(
                    "${resident.name.ro} mănâncă $needed frunze de palmier (nu vulcani)!",
                    "Feed ${resident.name.en} $needed crunchy palm leaves (not volcanoes)!",
                    "Donne $needed feuilles de palmier à ${resident.name.fr} !",
                    "¡Alimenta a ${resident.name.es} con $needed hojas de palmera!",
                    "Gib ${resident.name.de} $needed leckere Palmblätter!",
                    "Dai a ${resident.name.it} $needed foglie di palma!"
                )
            )
            StoryWorldId.MUSIC_TOWN -> QuadFeed(
                allWorld.filter { it.kind in setOf(PropVisualKind.DRUM, PropVisualKind.GUITAR, PropVisualKind.XYLOPHONE, PropVisualKind.TRUMPET) },
                allWorld.filter { it.kind in setOf(PropVisualKind.TRAIN_CHOO, PropVisualKind.CAR_BEEP) },
                when (variant) {
                    0 -> lt("Instrumente pentru Trupa", "Maestro's Band Gear", "Instruments de Fête", "Instrumentos Alegres", "Musik-Orchester", "Strumenti della Band")
                    1 -> lt("Concert pe Scenă", "Stage Sound Setup", "Concert sur Scène", "Concierto en Vivo", "Bühnen-Konzert", "Concerto sul Palco")
                    else -> lt("Adunăm Orchestra", "Gather the Orchestra", "Réunis l'Orchestre", "Reúne la Banda", "Orchester sammeln", "Riunisci l'Orchestra")
                },
                lt(
                    "Dă-i lui ${resident.name.ro} $needed instrumente muzicale!",
                    "Give ${resident.name.en} $needed musical instruments!",
                    "Donne $needed instruments à ${resident.name.fr} !",
                    "¡Dale a ${resident.name.es} $needed instrumentos!",
                    "Gib ${resident.name.de} $needed Musikinstrumente!",
                    "Dai a ${resident.name.it} $needed strumenti musicali!"
                )
            )
            StoryWorldId.SWEET_BAKERY -> {
                val fruits = allWorld.filter { it.kind in setOf(PropVisualKind.FRUIT_APPLE, PropVisualKind.FRUIT_BANANA, PropVisualKind.FRUIT_BERRY) }
                val sweets = allWorld.filter { it.kind in setOf(PropVisualKind.CUPCAKE, PropVisualKind.DONUT, PropVisualKind.ICE_CREAM, PropVisualKind.BIRTHDAY_CAKE, PropVisualKind.LOLLIPOP) }
                if (variant % 2 == 0) {
                    QuadFeed(
                        sweets,
                        allWorld.filter { it.kind in setOf(PropVisualKind.PIZZA_SLICE, PropVisualKind.FRUIT_APPLE) },
                        lt("Prajituri pentru Pippin", "Pippin's Sweet Treats", "Gâteaux pour Pippin", "Dulces para Pippin", "Süße Leckereien", "Dolci per Pippin"),
                        lt(
                            "${resident.name.ro} vrea $needed prăjituri dulci!",
                            "${resident.name.en} craves $needed sweet bakery treats!",
                            "${resident.name.fr} veut $needed gâteaux sucrés !",
                            "¡${resident.name.es} quiere $needed dulces ricos!",
                            "${resident.name.de} möchte $needed süße Kuchen!",
                            "${resident.name.it} vuole $needed dolcetti!"
                        )
                    )
                } else {
                    QuadFeed(
                        fruits,
                        allWorld.filter { it.kind in setOf(PropVisualKind.PIZZA_SLICE, PropVisualKind.COOKIE) },
                        lt("Salată de Fructe", "Fresh Fruit Basket", "Salade de Fruits", "Cesta de Frutas", "Obstkorb", "Macedonia di Frutta"),
                        lt(
                            "${resident.name.ro} pregătește tarta! Dă-i $needed fructe proaspete!",
                            "${resident.name.en} needs $needed fresh fruits for the tart!",
                            "${resident.name.fr} veut $needed fruits frais !",
                            "¡${resident.name.es} necesita $needed frutas frescas!",
                            "${resident.name.de} braucht $needed frische Früchte!",
                            "${resident.name.it} vuole $needed frutti freschi!"
                        )
                    )
                }
            }
            StoryWorldId.SUNNY_FARM -> QuadFeed(
                allWorld.filter { it.kind in setOf(PropVisualKind.FARM_CARROT, PropVisualKind.FARM_CORN, PropVisualKind.FARM_HAY) },
                allWorld.filter { it.kind in setOf(PropVisualKind.FARM_TRACTOR, PropVisualKind.FARM_BARN, PropVisualKind.FARM_MILK_JUG) },
                when (variant) {
                    0 -> lt("Prânzul de la Fermă", "Bella's Farm Lunch", "Déjeuner à la Ferme", "Almuerzo de Granja", "Bauernhof-Mahlzeit", "Pranzo in Fattoria")
                    1 -> lt("Recolta Zilei", "Crunchy Harvest Basket", "Panier de Récolte", "Cesta de Cosecha", "Erntekorb", "Cesto del Raccolto")
                    else -> lt("Gustare cu Porumb", "Sweet Corn & Carrots", "Maïs & Carottes", "Maíz y Zanahorias", "Mais & Möhren", "Mais e Carote")
                },
                lt(
                    "Hrănește-o pe ${resident.name.ro} cu $needed bunătăți din grădină!",
                    "Feed ${resident.name.en} $needed fresh farm crops!",
                    "Donne $needed légumes à ${resident.name.fr} !",
                    "¡Dale $needed cosechas a ${resident.name.es}!",
                    "Gib ${resident.name.de} $needed leckere Ernte-Sachen!",
                    "Dai a ${resident.name.it} $needed bontà dell'orto!"
                )
            )
            StoryWorldId.ARCTIC_ICE -> QuadFeed(
                listOf(
                    VocabItem("arctic_ice_pop", PropVisualKind.ARCTIC_ICICLE, LearnTeal, Color.White, lt("Cristal de Gheață", "Ice Treat", "Glaçon", "Hielo Rico", "Eiskristall", "Ghiacciolo"), lt("Răcoros!", "Cool treat!", "Frais !", "¡Fresco!", "Schön kühl!", "Fresco!"), SoundCue.ICE_TINKLE),
                    VocabItem("arctic_pine_tea", PropVisualKind.ARCTIC_PINE_SNOWY, LearnGreen, Color.White, lt("Con de Brad", "Pine Cone", "Pomme de Pin", "Piña", "Tannenzapfen", "Pigna"), lt("Crocant!", "Crunchy!", "Croquant !", "¡Crujiente!", "Knackig!", "Croccante!"), SoundCue.CRUNCH_BITE),
                    VocabItem("arctic_aurora_spark", PropVisualKind.ARCTIC_AURORA, LearnGreen, LearnPurple, lt("Lumină Polară", "Aurora Treat", "Aurore", "Aurora", "Polarlicht", "Aurora"), lt("Strălucitor!", "Sparkly!", "Brillant !", "¡Brillante!", "Leuchtend!", "Brillante!"), SoundCue.CHIME)
                ),
                allWorld.filter { it.kind in setOf(PropVisualKind.ARCTIC_SLED, PropVisualKind.ARCTIC_IGLOO, PropVisualKind.ARCTIC_SEAL) },
                when (variant) {
                    0 -> lt("Gustarea Pinguinului", "Pip's Chilly Snack", "Goûter Polaire", "Merienda Polar", "Polar-Snack", "Merenda Polare")
                    1 -> lt("Festin pe Ghețar", "Iceberg Picnic", "Pique-Nique Glacé", "Picnic en el Hielo", "Eisberg-Picknick", "Picnic sul Ghiaccio")
                    else -> lt("Răsfăț de Iarnă", "Arctic Wonder Feast", "Festin d'Hiver", "Fiesta Ártica", "Winterfest", "Festa Artica")
                },
                lt(
                    "Dă-i lui ${resident.name.ro} $needed comori reci de iarnă!",
                    "Give ${resident.name.en} $needed chilly arctic treats!",
                    "Donne $needed douceurs polaires à ${resident.name.fr} !",
                    "¡Dale $needed premios polares a ${resident.name.es}!",
                    "Gib ${resident.name.de} $needed eisige Leckereien!",
                    "Dai a ${resident.name.it} $needed spuntini polari!"
                )
            )
        }

        val goodies = goodCandidates.shuffled(rng).take(needed.coerceAtMost(goodCandidates.size))
        val actualNeeded = goodies.size
        val distractors = if (difficulty == DifficultyLevel.DISCOVERY) {
            emptyList()
        } else {
            distractorCandidates.shuffled(rng).take(if (difficulty == DifficultyLevel.KINDERGARTEN) 2 else 1)
        }
        val allItems = (goodies.map { it to true } + distractors.map { it to false }).shuffled(rng)

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = chapterTitle,
            narration = customPrompt,
            celebrationText = resident.cheering,
            props = allItems.mapIndexed { idx, (item, isGood) ->
                StoryProp(
                    id = "${idPrefix}_f$idx",
                    visualKind = item.kind,
                    tintColor = item.primary,
                    secondaryColor = item.secondary,
                    label = item.label,
                    spokenPhrase = item.phrase,
                    soundCue = if (isGood && worldId != StoryWorldId.MUSIC_TOWN && worldId != StoryWorldId.CLOUD_KINGDOM) SoundCue.CRUNCH_BITE else item.cue,
                    isTarget = isGood
                )
            },
            mechanic = SceneMechanic.FeedBuddy(requiredFeeds = actualNeeded)
        )
    }

    fun buildFloatingCatchScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        rng: Random,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val count = when (difficulty) {
            DifficultyLevel.DISCOVERY -> 3
            DifficultyLevel.ADVENTURE -> 4
            DifficultyLevel.KINDERGARTEN -> 5
        }
        val variant = (chapterNumber - 1).mod(3)

        val (kind, primary, secondary, itemName, sceneTitle) = when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> when (variant) {
                0 -> CatchSpec(PropVisualKind.BUTTERFLY, LearnPink, LearnYellow, lt("fluturi", "butterflies", "papillons", "mariposas", "Schmetterlinge", "farfalle"), lt("Dansul Fluturilor", "Catch the Butterflies", "Vole Papillons !", "¡Atrapa Mariposas!", "Schmetterlinge fangen", "Prendi le Farfalle"))
                1 -> CatchSpec(PropVisualKind.BALLOON, LearnBlue, LearnYellow, lt("baloane", "balloons", "ballons", "globos", "Ballons", "palloncini"), lt("Baloane Colorate", "Pop Color Balloons", "Ballons Colorés", "Globos Alegres", "Bunte Ballons", "Palloncini Colorati"))
                else -> CatchSpec(PropVisualKind.FLOWER, LearnOrange, LearnYellow, lt("flori", "flowers", "fleurs", "flores", "Blumen", "fiori"), lt("Ploaia de Petale", "Petal Whirlwind", "Pluie de Fleurs", "Lluvia Floral", "Blütenwirbel", "Pioggia di Fiori"))
            }
            StoryWorldId.CORAL_LAGOON -> when (variant) {
                0 -> CatchSpec(PropVisualKind.BUBBLE_GROUP, LearnBlue, LearnTeal, lt("bule", "bubbles", "bulles", "burbujas", "Blasen", "bolle"), lt("Bule din Adâncuri", "Pop Ocean Bubbles", "Bulles Marines", "Burbujas del Mar", "Meeresblasen", "Bolle Marine"))
                1 -> CatchSpec(PropVisualKind.SEA_FISH, LearnOrange, LearnYellow, lt("peștișori", "fish", "poissons", "peces", "Fische", "pesciolini"), lt("Cârdul de Peștișori", "Catch Swimming Fish", "Poissons Rapides", "Peces Saltarines", "Flinke Fische", "Pesciolini Veloci"))
                else -> CatchSpec(PropVisualKind.SEA_SHELL, LearnPink, LearnYellow, lt("scoici", "sea shells", "coquillages", "conchas", "Muscheln", "conchiglie"), lt("Scoici Plutitoare", "Floating Shells", "Coquillages Magiques", "Conchas Flotantes", "Zaubermuscheln", "Conchiglie Magiche"))
            }
            StoryWorldId.ENCHANTED_FOREST -> when (variant) {
                0 -> CatchSpec(PropVisualKind.ANIMAL_BEE, LearnYellow, LearnBrown, lt("albine", "bees", "abeilles", "abejas", "Bienen", "api"), lt("Albine Zumzăitoare", "Buzzing Bees Catch", "Abeilles Joyeuses", "Abejas Zumbonas", "Fleißige Bienen", "Api Allegre"))
                1 -> CatchSpec(PropVisualKind.FOREST_ACORN, LearnBrown, LearnOrange, lt("ghinde", "acorns", "glands", "bellotas", "Eicheln", "ghiande"), lt("Ploaia de Ghinde", "Falling Acorn Catch", "Pluie de Glands", "Lluvia de Bellotas", "Eichelregen", "Pioggia di Ghiande"))
                else -> CatchSpec(PropVisualKind.ANIMAL_OWL, LearnPurple, LearnYellow, lt("bufnițe", "owls", "hiboux", "búhos", "Eulen", "gufi"), lt("Zbor de Noapte", "Night Owl Gliders", "Vol des Hiboux", "Vuelo de Búhos", "Eulenflug", "Volo dei Gufi"))
            }
            StoryWorldId.CLOUD_KINGDOM -> when (variant) {
                0 -> CatchSpec(PropVisualKind.SNOWFLAKE, LearnTeal, LearnBlue, lt("fulgi", "snowflakes", "flocons", "copos", "Schneeflocken", "fiocchi"), lt("Dansul Fulgilor", "Catch Snowflakes", "Danse des Flocons", "Copos de Nieve", "Schneeflockentanz", "Danza dei Fiocchi"))
                1 -> CatchSpec(PropVisualKind.RAINDROP, LearnBlue, LearnTeal, lt("picături", "raindrops", "gouttes", "gotas", "Tropfen", "goccioline"), lt("Picături Jucăușe", "Playful Raindrops", "Gouttes Joyeuses", "Gotas Alegres", "Regentropfen", "Gocce Allegre"))
                else -> CatchSpec(PropVisualKind.CLOUD_SMALL, LearnPurple, Color.White, lt("norișori", "clouds", "nuages", "nubecitas", "Wölkchen", "nuvolette"), lt("Norișori Pufosi", "Catch Tiny Clouds", "Petits Nuages", "Nubecitas", "Kleine Wolken", "Nuvolette Soffici"))
            }
            StoryWorldId.STAR_GALAXY -> when (variant) {
                0 -> CatchSpec(PropVisualKind.COMET, LearnYellow, LearnOrange, lt("comete", "comets", "comètes", "cometas", "Kometen", "comete"), lt("Ploaie de Comete", "Catch Cosmic Comets", "Pluie de Comètes", "Lluvia de Cometas", "Kometenregen", "Pioggia di Comete"))
                1 -> CatchSpec(PropVisualKind.UFO_SAUCER, LearnPurple, LearnTeal, lt("farfurii OZN", "UFOs", "soucoupes", "OVNIs", "Ufos", "UFO"), lt("Dansul OZN-urilor", "Zooming UFOs", "Ballet des OVNIs", "OVNIs Veloces", "Fliegende Ufos", "UFO Volanti"))
                else -> CatchSpec(PropVisualKind.PLANET_SATURN, LearnOrange, LearnYellow, lt("planete", "planets", "planètes", "planetas", "Planeten", "pianeti"), lt("Planete Călătoare", "Orbiting Planets", "Planètes Magiques", "Planetas Mágicos", "Zauberplaneten", "Pianeti Magici"))
            }
            StoryWorldId.DINO_VALLEY -> when (variant) {
                0 -> CatchSpec(PropVisualKind.DINO_EGG, LearnOrange, LearnYellow, lt("ouă dino", "dino eggs", "œufs dino", "huevos dino", "Dino-Eier", "uova dino"), lt("Ouă Săltărețe", "Bouncing Dino Eggs", "Œufs Sauteurs", "Huevos Saltarines", "Hüpf-Eier", "Uova Salterine"))
                1 -> CatchSpec(PropVisualKind.DINO_AMBER, LearnYellow, LearnOrange, lt("pietre chihlimbar", "amber gems", "ambres", "ámbares", "Bernsteine", "ambre"), lt("Chihlimbar Zburător", "Catch Amber Gems", "Chasse aux Ambres", "Atrapa Ámbares", "Bernsteinfang", "Prendi le Ambre"))
                else -> CatchSpec(PropVisualKind.DINO_FOOTPRINT, LearnBrown, LearnOrange, lt("urme dino", "footprints", "empreintes", "huellas", "Spuren", "orme"), lt("Urme în Zbor", "Dino Stomp Trail", "Pistes de Dino", "Huellas Mágicas", "Dino-Spurenflug", "Orme Magiche"))
            }
            StoryWorldId.MUSIC_TOWN -> when (variant) {
                0 -> CatchSpec(PropVisualKind.MUSIC_NOTE, LearnPurple, LearnPink, lt("note muzicale", "music notes", "notes", "notas", "Noten", "note"), lt("Note Zburătoare", "Catch Flying Notes", "Notes Volantes", "Notas Voladoras", "Fliegende Noten", "Note Volanti"))
                1 -> CatchSpec(PropVisualKind.XYLOPHONE, LearnTeal, LearnYellow, lt("xilofoane", "xylophones", "xylophones", "xilófonos", "Xylophone", "xilofoni"), lt("Clopoței în Zbor", "Floating Xylophones", "Xylophones Magiques", "Xilófonos Mágicos", "Zauber-Xylophone", "Xilofoni Magici"))
                else -> CatchSpec(PropVisualKind.TRUMPET, LearnOrange, LearnYellow, lt("trompete", "trumpets", "trompettes", "trompetas", "Trompeten", "trombe"), lt("Trompete Vesele", "Soaring Trumpets", "Trompettes en Vol", "Trompetas Alegres", "Fliegende Trompeten", "Trombe Allegre"))
            }
            StoryWorldId.SWEET_BAKERY -> when (variant) {
                0 -> CatchSpec(PropVisualKind.DONUT, LearnPink, LearnYellow, lt("gogoși", "donuts", "beignets", "rosquillas", "Donuts", "ciambelle"), lt("Gogoși Zburătoare", "Flying Donuts", "Beignets Volants", "Rosquillas Voladoras", "Fliegende Donuts", "Ciambelle Volanti"))
                1 -> CatchSpec(PropVisualKind.LOLLIPOP, LearnRed, LearnPink, lt("acadele", "lollipops", "sucettes", "piruletas", "Lutscher", "lecca-lecca"), lt("Acadele Colorate", "Sweet Lollipop Catch", "Sucettes Magiques", "Piruletas Dulces", "Bunte Lutscher", "Lecca-lecca Volanti"))
                else -> CatchSpec(PropVisualKind.CUPCAKE, LearnPurple, LearnPink, lt("brioșe", "cupcakes", "cupcakes", "magdalenas", "Cupcakes", "cupcake"), lt("Brioșe în Zbor", "Floating Cupcakes", "Cupcakes Volants", "Magdalenas en Vuelo", "Schwebende Cupcakes", "Cupcake Volanti"))
            }
            StoryWorldId.SUNNY_FARM -> when (variant) {
                0 -> CatchSpec(PropVisualKind.FARM_CHICK, LearnYellow, LearnOrange, lt("puișori", "chicks", "poussins", "pollitos", "Küken", "pulcini"), lt("Puișori Săltăreți", "Bouncing Farm Chicks", "Poussins Joyeux", "Pollitos Saltarines", "Hüpfende Küken", "Pulcini Salterini"))
                1 -> CatchSpec(PropVisualKind.FARM_CARROT, LearnOrange, LearnGreen, lt("morcovi", "carrots", "carottes", "zanahorias", "Möhren", "carote"), lt("Morcovi Zburători", "Harvest Flying Carrots", "Carottes Volantes", "Zanahorias Alegres", "Fliegende Möhren", "Carote Volanti"))
                else -> CatchSpec(PropVisualKind.ANIMAL_SHEEP, Color.White, LearnBrown, lt("oițe", "sheep", "moutons", "ovejas", "Schafe", "pecorelle"), lt("Dansul Oițelor", "Fluffy Sheep Hop", "Moutons Sauteurs", "Ovejas Saltarinas", "Schäfchen-Hüpfen", "Pecorelle Allegro"))
            }
            StoryWorldId.ARCTIC_ICE -> when (variant) {
                0 -> CatchSpec(PropVisualKind.ARCTIC_PENGUIN, LearnBlue, LearnOrange, lt("pinguini", "penguins", "pingouins", "pingüinos", "Pinguine", "pinguini"), lt("Pinguini Alunecoși", "Sliding Penguins", "Pingouins Glisseurs", "Pingüinos Veloces", "Rutschende Pinguine", "Pinguini Veloci"))
                1 -> CatchSpec(PropVisualKind.ARCTIC_NARWHAL, LearnPurple, LearnYellow, lt("narvali", "narwhals", "narvals", "narvales", "Narwale", "narvali"), lt("Dansul Narvalilor!", "Catch Sea Narwhals", "Attrape les Narvals", "Atrapa Narvales", "Narwale fangen", "Prendi i Narvali"))
                else -> CatchSpec(PropVisualKind.ARCTIC_ICICLE, LearnTeal, Color.White, lt("cristale de gheață", "ice gems", "cristaux", "cristales", "Eiskristalle", "cristalli"), lt("Cristale Polare", "Sparkling Ice Crystals", "Cristaux Polaires", "Cristales Polares", "Eiskristalle", "Cristalli Polari"))
            }
        }

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = sceneTitle,
            narration = lt(
                "Ajută-l pe ${resident.name.ro}! Prinde $count ${itemName.ro} care plutesc!",
                "Help ${resident.name.en}! Tap and catch $count floating ${itemName.en}!",
                "Aide ${resident.name.fr} ! Attrape $count ${itemName.fr} !",
                "¡Ayuda a ${resident.name.es}! ¡Atrapa $count ${itemName.es}!",
                "Hilf ${resident.name.de}! Fang $count fliegende ${itemName.de}!",
                "Aiuta ${resident.name.it}! Prendi $count ${itemName.it} che volano!"
            ),
            celebrationText = resident.cheering,
            props = emptyList(),
            mechanic = SceneMechanic.FloatingCatch(
                targetCount = count,
                targetKind = kind,
                targetColor = primary,
                secondaryColor = secondary,
                targetLabel = itemName
            )
        )
    }

    fun buildMelodyEchoScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        rng: Random,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val variant = (chapterNumber - 1).mod(3)
        val length = when (difficulty) {
            DifficultyLevel.DISCOVERY -> 2
            DifficultyLevel.ADVENTURE -> 2
            DifficultyLevel.KINDERGARTEN -> 3
        }
        val padCount = 4
        val pattern = List(length) { rng.nextInt(padCount) }
        val padColors = when (variant) {
            0 -> listOf(LearnRed, LearnYellow, LearnGreen, LearnBlue)
            1 -> listOf(LearnPurple, LearnPink, LearnTeal, LearnOrange)
            else -> listOf(LearnBlue, LearnOrange, LearnPink, LearnGreen)
        }
        val padLabels = when (variant) {
            0 -> listOf("DO", "RE", "MI", "SOL")
            1 -> listOf("LA", "SI", "DO", "MI")
            else -> listOf("DING", "DONG", "BIM", "BAM")
        }
        val title = when (variant) {
            0 -> lt("Ecoul lui ${resident.name.ro}", "${resident.name.en}'s Echo", "Écho de ${resident.name.fr}", "Eco de ${resident.name.es}", "${resident.name.de}s Echo", "Eco di ${resident.name.it}")
            1 -> lt("Melodia Magică", "Magic Tune Repeat", "Air Magique", "Melodía Mágica", "Zaubermelodie", "Melodia Magica")
            else -> lt("Cântecul Stelelor", "Rhythm Lights Game", "Jeu de Rythme", "Juego de Ritmo", "Rhythmus-Spiel", "Gioco di Ritmo")
        }

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = title,
            narration = lt(
                "${resident.name.ro} cântă o melodie! Ascultă și repetă cele $length culori!",
                "${resident.name.en} plays a tune! Watch and repeat the $length glowing pads!",
                "${resident.name.fr} joue un air ! Répète les $length notes !",
                "¡${resident.name.es} toca una melodía! ¡Repite las $length notas!",
                "${resident.name.de} spielt ein Lied! Wiederhole die $length Töne!",
                "${resident.name.it} suona una melodia! Ripeti i $length colori!"
            ),
            celebrationText = lt("Bravooo! Ai ureche muzicală magică!", "Encore! You have magic musical ears!", "Bravo ! Quelle oreille musicale !", "¡Bravo! ¡Oído mágico!", "Toll! Ein echtes Musiktalent!", "Bis! Hai un orecchio musicale magico!"),
            props = emptyList(),
            mechanic = SceneMechanic.MelodyEcho(
                patternIndices = pattern,
                padColors = padColors,
                padLabels = padLabels
            )
        )
    }

    fun buildSequenceOrderScene(
        idPrefix: String,
        worldId: StoryWorldId,
        rng: Random,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val variant = (chapterNumber - 1).mod(3)

        val (title, narration, celebration, orderedProps) = when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> when (variant) {
                0 -> QuadSeq(
                    lt("De la Strop la Fluture", "Paint to Butterfly", "De la Goutte au Papillon", "De Gota a Mariposa", "Von Farbe zu Falter", "Dal Colore alla Farfalla"),
                    lt("Atinge în ordine: Stropul → Floarea → Fluturele!", "Tap in order: Paint → Flower → Butterfly!", "Ordre : Goutte → Fleur → Papillon !", "Orden: Gota → Flor → Mariposa", "Farbe → Blume → Falter!", "Ordine: Goccia → Fiore → Farfalla!"),
                    lt("Natura a prins viață!", "Color bloomed to life!", "Magnifique transformation !", "¡Cobró vida!", "Wunderbar verwandelt!", "Che bella trasformazione!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.PAINT_SPLASH, LearnRed, LearnYellow, lt("1. Strop", "1. Splash", "1. Goutte", "1. Gota", "1. Farbe", "1. Goccia"), lt("Unu!", "First!", "Un !", "¡Uno!", "Eins!", "Uno!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.FLOWER, LearnPink, LearnYellow, lt("2. Floare", "2. Flower", "2. Fleur", "2. Flor", "2. Blume", "2. Fiore"), lt("Doi!", "Second!", "Deux !", "¡Dos!", "Zwei!", "Due!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.BUTTERFLY, LearnYellow, LearnOrange, lt("3. Fluture", "3. Butterfly", "3. Papillon", "3. Mariposa", "3. Falter", "3. Farfalla"), lt("Trei!", "Third!", "Trois !", "¡Tres!", "Drei!", "Tre!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
                1 -> QuadSeq(
                    lt("Baloane 1-2-3", "Balloons 1-2-3", "Ballons 1-2-3", "Globos 1-2-3", "Ballons 1-2-3", "Palloncini 1-2-3"),
                    lt("Numără baloanele în ordine: 1 → 2 → 3!", "Tap the balloons in order: 1 → 2 → 3!", "Touche dans l'ordre : 1 → 2 → 3 !", "¡Orden: 1 → 2 → 3!", "Reihenfolge: 1 → 2 → 3!", "Ordine: 1 → 2 → 3!"),
                    lt("1, 2, 3 baloane sus!", "1, 2, 3 balloons away!", "1, 2, 3 envolé !", "¡1, 2, 3 arriba!", "1, 2, 3 hoch!", "1, 2, 3 via!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.BALLOON, LearnRed, LearnYellow, lt("1", "1", "1", "1", "1", "1"), lt("Unu!", "One!", "Un !", "¡Uno!", "Eins!", "Uno!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.BALLOON, LearnBlue, LearnTeal, lt("2", "2", "2", "2", "2", "2"), lt("Doi!", "Two!", "Deux !", "¡Dos!", "Zwei!", "Due!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.BALLOON, LearnGreen, LearnYellow, lt("3", "3", "3", "3", "3", "3"), lt("Trei!", "Three!", "Trois !", "¡Tres!", "Drei!", "Tre!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
                else -> QuadSeq(
                    lt("Atelierul Curcubeului", "Draw the Rainbow Steps", "Étapes Arc-en-Ciel", "Pasos del Arcoíris", "Regenbogen-Schritte", "Passi Arcobaleno"),
                    lt("Atinge în ordine: Creion → Vopsea → Curcubeu!", "Tap in order: Crayon → Paint → Rainbow!", "Ordre : Crayon → Tache → Arc !", "Orden: Lápiz → Gota → Arcoíris", "Stift → Klecks → Regenbogen!", "Ordine: Pastello → Colore → Arcobaleno!"),
                    lt("Artist adevărat!", "True rainbow artist!", "Vrai artiste !", "¡Gran artista!", "Echter Künstler!", "Vero artista!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.CRAYON, LearnOrange, LearnYellow, lt("1. Creion", "1. Crayon", "1. Crayon", "1. Lápiz", "1. Stift", "1. Pastello"), lt("Creion!", "Crayon!", "Crayon !", "¡Lápiz!", "Stift!", "Pastello!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.PAINT_SPLASH, LearnTeal, LearnBlue, lt("2. Vopsea", "2. Paint", "2. Couleur", "2. Color", "2. Farbe", "2. Colore"), lt("Culoare!", "Paint!", "Couleur !", "¡Color!", "Farbe!", "Colore!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.RAINBOW_ARC, LearnRed, LearnPurple, lt("3. Curcubeu", "3. Rainbow", "3. Arc-en-ciel", "3. Arcoíris", "3. Regenbogen", "3. Arcobaleno"), lt("Curcubeu!", "Rainbow!", "Arc-en-ciel !", "¡Arcoíris!", "Regenbogen!", "Arcobaleno!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
            }
            StoryWorldId.CORAL_LAGOON -> when (variant) {
                0 -> QuadSeq(
                    lt("Bule în Ordine 1-2-3", "Bubbles 1-2-3", "Bulles 1-2-3", "Burbujas 1-2-3", "Blasen 1-2-3", "Bolle 1-2-3"),
                    lt("Atinge bulele în ordine: 1 → 2 → 3!", "Tap bubbles in order: 1 → 2 → 3!", "Ordre : 1 → 2 → 3 !", "Orden: 1 → 2 → 3", "Reihe: 1 → 2 → 3!", "Ordine: 1 → 2 → 3!"),
                    lt("1, 2, 3! Perfect!", "1, 2, 3! Perfect!", "1, 2, 3 ! Parfait !", "¡1, 2, 3! ¡Perfecto!", "1, 2, 3! Perfekt!", "1, 2, 3! Perfetto!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.BUBBLE_GROUP, LearnBlue, LearnTeal, lt("1", "1", "1", "1", "1", "1"), lt("Unu!", "One!", "Un !", "¡Uno!", "Eins!", "Uno!"), countBadge = 1, soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.BUBBLE_GROUP, LearnGreen, LearnYellow, lt("2", "2", "2", "2", "2", "2"), lt("Doi!", "Two!", "Deux !", "¡Dos!", "Zwei!", "Due!"), countBadge = 2, soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.BUBBLE_GROUP, LearnPurple, LearnPink, lt("3", "3", "3", "3", "3", "3"), lt("Trei!", "Three!", "Trois !", "¡Tres!", "Drei!", "Tre!"), countBadge = 3, soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
                1 -> QuadSeq(
                    lt("Prieteni din Mare: Mic la Mare", "Sea Friends Small to Big", "Petit à Grand", "De Pequeño a Grande", "Klein nach Groß", "Dal Piccolo al Grande"),
                    lt("Pune-i în ordine: Peștișor → Caracatiță → Balenă!", "Order smallest to biggest: Fish → Octopus → Whale!", "Poisson → Pieuvre → Baleine !", "Pez → Pulpo → Ballena", "Fisch → Krake → Wal!", "Pesce → Polpo → Balena!"),
                    lt("Super echipa oceanului!", "Awesome ocean crew!", "Super équipe !", "¡Gran equipo!", "Tolles Team!", "Grande squadra!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.SEA_FISH, LearnOrange, LearnYellow, lt("1. Peștișor", "1. Small Fish", "1. Poisson", "1. Pez", "1. Fisch", "1. Pesce"), lt("Mic!", "Small!", "Petit !", "¡Pequeño!", "Klein!", "Piccolo!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.ANIMAL_OCTOPUS, LearnPurple, LearnPink, lt("2. Caracatiță", "2. Octopus", "2. Pieuvre", "2. Pulpo", "2. Krake", "2. Polpo"), lt("Mijlociu!", "Medium!", "Moyen !", "¡Mediano!", "Mittel!", "Medio!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.ANIMAL_WHALE, LearnBlue, Color.White, lt("3. Balenă", "3. Big Whale", "3. Baleine", "3. Ballena", "3. Wal", "3. Balena"), lt("Mare!", "Big!", "Grand !", "¡Grande!", "Groß!", "Grande!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
                else -> QuadSeq(
                    lt("Laturile Formelor: 3, 4, 6", "Shape Sides 3-4-6", "Côtés 3-4-6", "Lados 3-4-6", "Ecken 3-4-6", "Lati 3-4-6"),
                    lt("Atinge de la 3 la 6 laturi: Triunghi → Pătrat → Hexagon!", "Tap from 3 to 6 sides: Triangle → Square → Hexagon!", "Triangle → Carré → Hexagone !", "Triángulo → Cuadrado → Hexágono", "Dreieck → Quadrat → Sechseck!", "Triangolo → Quadrato → Esagono!"),
                    lt("3, 4, 6 laturi perfecte!", "3, 4, 6 sides! Genius!", "3, 4, 6 côtés !", "¡3, 4, 6 lados!", "3, 4, 6 Ecken!", "3, 4, 6 lati!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.SHAPE_TRIANGLE, LearnOrange, LearnYellow, lt("3 laturi", "3 sides", "3 côtés", "3 lados", "3 Ecken", "3 lati"), lt("Trei!", "Three!", "Trois !", "¡Tres!", "Drei!", "Tre!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.SHAPE_SQUARE, LearnBlue, LearnTeal, lt("4 laturi", "4 sides", "4 côtés", "4 lados", "4 Ecken", "4 lati"), lt("Patru!", "Four!", "Quatre !", "¡Cuatro!", "Vier!", "Quattro!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.SHAPE_HEXAGON, LearnPurple, LearnPink, lt("6 laturi", "6 sides", "6 côtés", "6 lados", "6 Ecken", "6 lati"), lt("Șase!", "Six!", "Six !", "¡Seis!", "Sechs!", "Sei!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
            }
            StoryWorldId.ENCHANTED_FOREST -> when (variant) {
                0 -> QuadSeq(
                    lt("Animale: Mic → Mare", "Forest Size Order", "Ordre de Taille", "De Pequeño a Grande", "Klein nach Groß", "Dal Piccolo al Grande"),
                    lt("Atinge în ordine: Albină → Broscuță → Elefant!", "Tap small to big: Bee → Frog → Elephant!", "Abeille → Grenouille → Éléphant !", "Abeja → Rana → Elefante", "Biene → Frosch → Elefant!", "Ape → Rana → Elefante!"),
                    lt("De la micuț la uriaș!", "Tiny to giant! Yay!", "Du tout petit au géant !", "¡De pequeño a gigante!", "Klein bis riesig!", "Da piccolo a gigante!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.ANIMAL_BEE, LearnYellow, LearnBrown, lt("1. Albină", "1. Bee", "1. Abeille", "1. Abeja", "1. Biene", "1. Ape"), lt("Micuță!", "Tiny!", "Petite !", "¡Pequeña!", "Winzig!", "Piccola!"), soundCue = SoundCue.ANIMAL_BEE, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.ANIMAL_FROG, LearnGreen, LearnYellow, lt("2. Broscuță", "2. Frog", "2. Grenouille", "2. Rana", "2. Frosch", "2. Rana"), lt("Mijlocie!", "Medium!", "Moyenne !", "¡Mediana!", "Mittel!", "Media!"), soundCue = SoundCue.ANIMAL_FROG, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.ANIMAL_ELEPHANT, LearnBlue, LearnPink, lt("3. Elefant", "3. Elephant", "3. Éléphant", "3. Elefante", "3. Elefant", "3. Elefante"), lt("Uriaș!", "Giant!", "Géant !", "¡Gigante!", "Riesig!", "Gigante!"), soundCue = SoundCue.ANIMAL_ELEPHANT, isTarget = true)
                    )
                )
                1 -> QuadSeq(
                    lt("Picnic în Pădure", "Forest Picnic Steps", "Pique-Nique Forêt", "Picnic en Bosque", "Waldpicknick", "Picnic nel Bosco"),
                    lt("Atinge: Ghindă → Ciupercuță → Ursuleț!", "Order: Acorn → Mushroom → Bear!", "Gland → Champignon → Ours !", "Bellota → Seta → Oso", "Eichel → Pilz → Bär!", "Ghianda → Fungo → Orso!"),
                    lt("Poftă bună, ursulețule!", "Happy forest picnic!", "Bon appétit !", "¡Buen provecho!", "Guten Appetit!", "Buon appetito!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.FOREST_ACORN, LearnBrown, LearnOrange, lt("1. Ghindă", "1. Acorn", "1. Gland", "1. Bellota", "1. Eichel", "1. Ghianda"), lt("Ghindă!", "Acorn!", "Gland !", "¡Bellota!", "Eichel!", "Ghianda!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.FOREST_MUSHROOM, LearnRed, Color.White, lt("2. Ciupercuță", "2. Mushroom", "2. Champignon", "2. Seta", "2. Pilz", "2. Fungo"), lt("Ciupercuță!", "Mushroom!", "Champignon !", "¡Seta!", "Pilz!", "Fungo!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.ANIMAL_BEAR, LearnBrown, LearnOrange, lt("3. Ursuleț", "3. Bear", "3. Ours", "3. Oso", "3. Bär", "3. Orso"), lt("Ursuleț!", "Bear!", "Ours !", "¡Oso!", "Bär!", "Orso!"), soundCue = SoundCue.ANIMAL_BEAR, isTarget = true)
                    )
                )
                else -> QuadSeq(
                    lt("Corul Pădurii 1-2-3", "Forest Choir 1-2-3", "Chœur 1-2-3", "Coro 1-2-3", "Waldchor 1-2-3", "Coro 1-2-3"),
                    lt("Atinge în ordine 1 → 2 → 3!", "Tap the forest choir: 1 → 2 → 3!", "Ordre : 1 → 2 → 3 !", "Orden: 1 → 2 → 3", "Reihe: 1 → 2 → 3!", "Ordine: 1 → 2 → 3!"),
                    lt("Concert perfect în pădure!", "1, 2, 3 forest song!", "Concert parfait !", "¡Concierto perfecto!", "Tolles Waldlied!", "Concerto perfetto!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.ANIMAL_CAT, LearnOrange, LearnYellow, lt("1", "1", "1", "1", "1", "1"), lt("Miau! 1!", "One!", "Un !", "¡Uno!", "Eins!", "Uno!"), soundCue = SoundCue.ANIMAL_CAT, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.ANIMAL_DOG, LearnBrown, LearnYellow, lt("2", "2", "2", "2", "2", "2"), lt("Ham! 2!", "Two!", "Deux !", "¡Dos!", "Zwei!", "Due!"), soundCue = SoundCue.ANIMAL_DOG, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.ANIMAL_DUCK, LearnYellow, LearnOrange, lt("3", "3", "3", "3", "3", "3"), lt("Mac! 3!", "Three!", "Trois !", "¡Tres!", "Drei!", "Tre!"), soundCue = SoundCue.ANIMAL_DUCK, isTarget = true)
                    )
                )
            }
            StoryWorldId.CLOUD_KINGDOM -> when (variant) {
                0 -> QuadSeq(
                    lt("Rutina de Dimineață", "Morning Routine Order", "Routine du Matin", "Rutina de Mañana", "Morgenroutine", "Routine del Mattino"),
                    lt("Atinge în ordine: Trezire → Dinți → Ghiozdan!", "Order: Wake up → Brush teeth → Backpack!", "Réveil → Dents → Cartable !", "Despertar → Dientes → Mochila", "Aufwachen → Zähne → Rucksack!", "Sveglia → Denti → Zaino!"),
                    lt("Gata de grădiniță!", "Kindergarten ready!", "Prêt pour l'école !", "¡Listo para clase!", "Bereit für die Kita!", "Pronto per l'asilo!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.SUN_DAY, LearnYellow, LearnOrange, lt("1. Ne trezim", "1. Wake up", "1. Réveil", "1. Despertar", "1. Aufwachen", "1. Sveglia"), lt("Bună dimineața!", "Good morning!", "Bonjour !", "¡Buenos días!", "Guten Morgen!", "Buongiorno!"), soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.ROUTINE_TOOTHBRUSH, LearnTeal, LearnBlue, lt("2. Dinții", "2. Brush teeth", "2. Dents", "2. Dientes", "2. Zähne", "2. Denti"), lt("Dinți curați!", "Clean teeth!", "Dents propres !", "¡Dientes limpios!", "Saubere Zähne!", "Denti puliti!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.BACKPACK, LearnBlue, LearnYellow, lt("3. Grădiniță", "3. Backpack", "3. Cartable", "3. Mochila", "3. Rucksack", "3. Zaino"), lt("La drum!", "Let's go!", "En route !", "¡En marcha!", "Los geht's!", "Pronti via!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
                1 -> QuadSeq(
                    lt("De la Mic la Mare", "Small to Big Sky", "Petit au Grand", "Pequeño a Grande", "Klein nach Groß", "Piccolo a Grande"),
                    lt("Sortează: Nor Mic → Fulg → Nor Mare!", "Order small to big: Small Cloud → Umbrella → Big Cloud!", "Petit Nuage → Parapluie → Gros Nuage !", "Nube Pequeña → Paraguas → Nube Grande", "Kleine Wolke → Schirm → Große Wolke!", "Nuvola Piccola → Ombrello → Nuvola Grande!"),
                    lt("Mic → Mijlociu → Mare!", "Small → Medium → Big!", "Petit → Moyen → Grand !", "¡Pequeño → Mediano → Grande!", "Klein → Mittel → Groß!", "Piccolo → Medio → Grande!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.CLOUD_SMALL, LearnTeal, Color.White, lt("1. Mic", "1. Small", "1. Petit", "1. Pequeño", "1. Klein", "1. Piccolo"), lt("Mic!", "Small!", "Petit !", "¡Pequeño!", "Klein!", "Piccolo!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.UMBRELLA, LearnRed, LearnYellow, lt("2. Mijlociu", "2. Medium", "2. Moyen", "2. Mediano", "2. Mittel", "2. Medio"), lt("Mijlociu!", "Medium!", "Moyen !", "¡Mediano!", "Mittel!", "Medio!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.CLOUD_BIG, LearnPurple, Color.White, lt("3. Mare", "3. Big", "3. Grand", "3. Grande", "3. Groß", "3. Grande"), lt("Mare!", "Big!", "Grand !", "¡Grande!", "Groß!", "Grande!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
                else -> QuadSeq(
                    lt("Rutina de Seară", "Bedtime Routine Order", "Routine du Soir", "Rutina de Noche", "Abendroutine", "Routine della Sera"),
                    lt("Înainte de somn: Săpun → Carte → Lună!", "Bedtime order: Soap → Story Book → Moon!", "Savon → Livre → Lune !", "Jabón → Libro → Luna", "Seife → Buch → Mond!", "Sapone → Libro → Luna!"),
                    lt("Somn ușor, vise frumoase!", "Sweet dreams!", "Fais de beaux rêves !", "¡Dulces sueños!", "Träum süß!", "Sogni d'oro!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.ROUTINE_SOAP, LearnPink, LearnBlue, lt("1. Spălat", "1. Wash", "1. Laver", "1. Lavar", "1. Waschen", "1. Lavarsi"), lt("Curat!", "Clean!", "Propre !", "¡Limpio!", "Sauber!", "Pulito!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.ROUTINE_BOOK, LearnOrange, LearnYellow, lt("2. Poveste", "2. Story", "2. Histoire", "2. Cuento", "2. Buch", "2. Storia"), lt("Poveste!", "Story!", "Histoire !", "¡Cuento!", "Buch!", "Storia!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.MOON_NIGHT, LearnPurple, LearnYellow, lt("3. Somn", "3. Sleep", "3. Dodo", "3. Dormir", "3. Schlaf", "3. Nanna"), lt("Noapte bună!", "Goodnight!", "Bonne nuit !", "¡Buenas noches!", "Gute Nacht!", "Buonanotte!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
            }
            StoryWorldId.STAR_GALAXY -> when (variant) {
                0 -> QuadSeq(
                    lt("Pregătire de Zbor", "Space Mission Order", "Mission Spatiale", "Misión Espacial", "Weltraum-Start", "Missione Spaziale"),
                    lt("Atinge: Cască → Rachetă → Planetă!", "Order: Helmet → Rocket → Planet!", "Casque → Fusée → Planète !", "Casco → Cohete → Planeta", "Helm → Rakete → Planet!", "Casco → Razzo → Pianeta!"),
                    lt("Misiune îndeplinită!", "Mission complete!", "Mission réussie !", "¡Misión cumplida!", "Mission erfüllt!", "Missione compiuta!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.ASTRONAUT_HELMET, LearnBlue, Color.White, lt("1. Cască", "1. Helmet", "1. Casque", "1. Casco", "1. Helm", "1. Casco"), lt("Echipat!", "Suited up!", "Équipé !", "¡Equipado!", "Startklar!", "Pronto!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.ROCKET, LearnRed, LearnYellow, lt("2. Rachetă", "2. Rocket", "2. Fusée", "2. Cohete", "2. Rakete", "2. Razzo"), lt("Decolare!", "Blast off!", "Décollage !", "¡Despegue!", "Abflug!", "Decollo!"), soundCue = SoundCue.ROCKET_WHOOSH, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.PLANET_SATURN, LearnOrange, LearnYellow, lt("3. Planetă", "3. Planet", "3. Planète", "3. Planeta", "3. Planet", "3. Pianeta"), lt("Am ajuns!", "Arrived!", "Arrivés !", "¡Llegamos!", "Angekommen!", "Arrivati!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
                1 -> QuadSeq(
                    lt("Călătorie Cosmică", "Orbit Order", "Ordre Cosmique", "Orden Cósmico", "Kosmische Reihe", "Ordine Cosmico"),
                    lt("Atinge în ordine: OZN → Cometă → Extraterestru!", "Tap in order: UFO → Comet → Alien Buddy!", "OVNI → Comète → Alien !", "OVNI → Cometa → Alienígena", "Ufo → Komet → Alien!", "UFO → Cometa → Alieno!"),
                    lt("Prieteni în galaxie!", "Galactic friends!", "Amis galactiques !", "¡Amigos galácticos!", "Freunde im All!", "Amici galattici!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.UFO_SAUCER, LearnPurple, LearnTeal, lt("1. OZN", "1. UFO", "1. Soucoupe", "1. OVNI", "1. Ufo", "1. UFO"), lt("Zzzap!", "Zzzap!", "Zzzap !", "¡Zzzap!", "Zzzap!", "Zzzap!"), soundCue = SoundCue.UFO_ZAP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.COMET, LearnYellow, LearnOrange, lt("2. Cometă", "2. Comet", "2. Comète", "2. Cometa", "2. Komet", "2. Cometa"), lt("Zoom!", "Zoom!", "Vroum !", "¡Zum!", "Wusch!", "Zoom!"), soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.ALIEN_FRIEND, LearnGreen, LearnYellow, lt("3. Prieten", "3. Alien", "3. Alien", "3. Alien", "3. Alien", "3. Alieno"), lt("Bip-bop!", "Beep-bop!", "Bip-bop !", "¡Bip-bop!", "Piep!", "Bip-bop!"), soundCue = SoundCue.POP, isTarget = true)
                    )
                )
                else -> QuadSeq(
                    lt("Numărătoare Stelară 1-2-3", "Starry Count 1-2-3", "Compte 1-2-3", "Cuenta 1-2-3", "Sternenzählen 1-2-3", "Conta 1-2-3"),
                    lt("Numără rachetele: 1 → 2 → 3!", "Count the rockets in order: 1 → 2 → 3!", "Ordre : 1 → 2 → 3 !", "Orden: 1 → 2 → 3", "Reihe: 1 → 2 → 3!", "Ordine: 1 → 2 → 3!"),
                    lt("1, 2, 3 spre stele!", "1, 2, 3 blast off!", "1, 2, 3 décollage !", "¡1, 2, 3 despegue!", "1, 2, 3 Start!", "1, 2, 3 via!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.ROCKET, LearnRed, LearnYellow, lt("1", "1", "1", "1", "1", "1"), lt("Unu!", "One!", "Un !", "¡Uno!", "Eins!", "Uno!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.ROCKET, LearnBlue, LearnTeal, lt("2", "2", "2", "2", "2", "2"), lt("Doi!", "Two!", "Deux !", "¡Dos!", "Zwei!", "Due!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.ROCKET, LearnGreen, LearnYellow, lt("3", "3", "3", "3", "3", "3"), lt("Trei!", "Three!", "Trois !", "¡Tres!", "Drei!", "Tre!"), soundCue = SoundCue.ROCKET_WHOOSH, isTarget = true)
                    )
                )
            }
            StoryWorldId.DINO_VALLEY -> when (variant) {
                0 -> QuadSeq(
                    lt("Crește Dinozaurul", "Grow Little Dino", "Grandir le Dino", "Crece el Dino", "Dino wächst", "Cresce il Dino"),
                    lt("Ordinea corectă: Ou → Pui T-Rex → Dino Mare!", "Order: Egg → Baby T-Rex → Longneck Dino!", "Œuf → T-Rex → Diplodocus !", "Huevo → T-Rex → Cuello Largo", "Ei → T-Rex → Langhals!", "Uovo → T-Rex → Diplodoco!"),
                    lt("Dino a crescut mare!", "Look how tall dino grew!", "Qu'il est grand !", "¡Qué grande creció!", "Wie groß!", "Che grande!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.DINO_EGG, LearnYellow, LearnOrange, lt("1. Ou", "1. Egg", "1. Œuf", "1. Huevo", "1. Ei", "1. Uovo"), lt("Ou!", "Egg!", "Œuf !", "¡Huevo!", "Ei!", "Uovo!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.DINO_TREX, LearnGreen, LearnYellow, lt("2. Pui Dino", "2. Baby Dino", "2. Bébé Dino", "2. Bebé Dino", "2. Baby Dino", "2. Cucciolo"), lt("Raaawr!", "Raaawr!", "Graou !", "¡Raaawr!", "Raaawr!", "Raaawr!"), soundCue = SoundCue.DINO_ROAR, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.DINO_LONGNECK, LearnTeal, LearnGreen, lt("3. Gât-Lung", "3. Giant Dino", "3. Grand Dino", "3. Gran Dino", "3. Großer Dino", "3. Dino Grande"), lt("Uriaș!", "Giant!", "Géant !", "¡Gigante!", "Riesig!", "Gigante!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
                1 -> QuadSeq(
                    lt("Expediția Dino", "Dino Fossil Trail", "Piste Fossile", "Ruta Fósil", "Dino-Pfad", "Sentiero Dino"),
                    lt("Urmează indiciile: Urmă → Chihlimbar → Palmier!", "Tap clues: Footprint → Amber → Palm Tree!", "Empreinte → Ambre → Palmier !", "Huella → Ámbar → Palmera", "Spur → Bernstein → Palme!", "Orma → Ambra → Palma!"),
                    lt("Mare explorator dino!", "Super dino explorer!", "Super explorateur !", "¡Gran explorador!", "Super Forscher!", "Grande esploratore!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.DINO_FOOTPRINT, LearnBrown, LearnOrange, lt("1. Urmă", "1. Track", "1. Trace", "1. Huella", "1. Spur", "1. Orma"), lt("Trop!", "Stomp!", "Piste !", "¡Huella!", "Spur!", "Orma!"), soundCue = SoundCue.DRUM_BOOM, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.DINO_AMBER, LearnOrange, LearnYellow, lt("2. Chihlimbar", "2. Amber", "2. Ambre", "2. Ámbar", "2. Bernstein", "2. Ambra"), lt("Comoară!", "Amber!", "Ambre !", "¡Ámbar!", "Bernstein!", "Ambra!"), soundCue = SoundCue.CHIME, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.PALM_TREE, LearnGreen, LearnBrown, lt("3. Palmier", "3. Palm", "3. Palmier", "3. Palmera", "3. Palme", "3. Palma"), lt("Ajuns!", "Found!", "Trouvé !", "¡Encontrado!", "Gefunden!", "Trovato!"), soundCue = SoundCue.DINO_ROAR, isTarget = true)
                    )
                )
                else -> QuadSeq(
                    lt("Numără Ouăle 1-2-3", "Dino Eggs 1-2-3", "Œufs 1-2-3", "Huevos 1-2-3", "Dino-Eier 1-2-3", "Uova 1-2-3"),
                    lt("Atinge ouăle de dino în ordine: 1 → 2 → 3!", "Tap the dino eggs in order: 1 → 2 → 3!", "Ordre : 1 → 2 → 3 !", "Orden: 1 → 2 → 3", "Reihe: 1 → 2 → 3!", "Ordine: 1 → 2 → 3!"),
                    lt("1, 2, 3 puișori gata!", "1, 2, 3 ready to hatch!", "1, 2, 3 prêts !", "¡1, 2, 3 listos!", "1, 2, 3 fertig!", "1, 2, 3 pronti!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.DINO_EGG, LearnOrange, LearnYellow, lt("1", "1", "1", "1", "1", "1"), lt("Unu!", "One!", "Un !", "¡Uno!", "Eins!", "Uno!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.DINO_EGG, LearnGreen, LearnYellow, lt("2", "2", "2", "2", "2", "2"), lt("Doi!", "Two!", "Deux !", "¡Dos!", "Zwei!", "Due!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.DINO_EGG, LearnTeal, LearnYellow, lt("3", "3", "3", "3", "3", "3"), lt("Trei!", "Three!", "Trois !", "¡Tres!", "Drei!", "Tre!"), soundCue = SoundCue.DINO_ROAR, isTarget = true)
                    )
                )
            }
            StoryWorldId.MUSIC_TOWN -> when (variant) {
                0 -> QuadSeq(
                    lt("Încălzirea Orchestrei", "Band Warmup Order", "Ordre du Concert", "Orden Musical", "Konzert-Start", "Ordine del Concerto"),
                    lt("Atinge în ordine: Notă → Tobă → Chitară!", "Tap in order: Note → Drum → Guitar!", "Note → Tambour → Guitare !", "Nota → Tambor → Guitarra", "Note → Trommel → Gitarre!", "Nota → Tamburo → Chitarra!"),
                    lt("Concertul a început!", "Let the music play!", "La musique commence !", "¡Comienza la música!", "Musik ab!", "Via alla musica!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.MUSIC_NOTE, LearnPurple, LearnPink, lt("1. Notă", "1. Note", "1. Note", "1. Nota", "1. Note", "1. Nota"), lt("La-la!", "Note!", "Note !", "¡Nota!", "Note!", "Nota!"), soundCue = SoundCue.XYLOPHONE_SCALE, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.DRUM, LearnRed, LearnYellow, lt("2. Tobă", "2. Drum", "2. Tambour", "2. Tambor", "2. Trommel", "2. Tamburo"), lt("Bum!", "Boom!", "Boum !", "¡Bum!", "Bumm!", "Bum!"), soundCue = SoundCue.DRUM_BOOM, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.GUITAR, LearnOrange, LearnBrown, lt("3. Chitară", "3. Guitar", "3. Guitare", "3. Guitarra", "3. Gitarre", "3. Chitarra"), lt("Tring!", "Strum!", "Dring !", "¡Tring!", "Kling!", "Tring!"), soundCue = SoundCue.GUITAR_TWANG, isTarget = true)
                    )
                )
                1 -> QuadSeq(
                    lt("Parada din Oraș", "Town Music Parade", "Parade en Ville", "Desfile Musical", "Stadtparade", "Parata in Città"),
                    lt("Atinge în ordine: Mașinuță → Trenuleț → Trompetă!", "Tap parade: Car → Train → Trumpet!", "Voiture → Train → Trompette !", "Coche → Tren → Trompeta", "Auto → Zug → Trompete!", "Auto → Treno → Tromba!"),
                    lt("Ura pentru paradă!", "Hooray for the parade!", "Vive la parade !", "¡Viva el desfile!", "Hurra Parade!", "Evviva la parata!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.CAR_BEEP, LearnRed, LearnBlue, lt("1. Mașinuță", "1. Car", "1. Voiture", "1. Coche", "1. Auto", "1. Macchina"), lt("Bip-bip!", "Beep!", "Bip !", "¡Bip!", "Tut!", "Bip!"), soundCue = SoundCue.CAR_HORN, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.TRAIN_CHOO, LearnBlue, LearnRed, lt("2. Tren", "2. Train", "2. Train", "2. Tren", "2. Zug", "2. Treno"), lt("Uuu-uuu!", "Choo!", "Tchou !", "¡Chú!", "Tschu!", "Ciuf!"), soundCue = SoundCue.TRAIN_CHOO, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.TRUMPET, LearnYellow, LearnOrange, lt("3. Trompetă", "3. Trumpet", "3. Trompette", "3. Trompeta", "3. Trompete", "3. Tromba"), lt("Ta-daaa!", "Ta-daaa!", "Ta-da !", "¡Ta-da!", "Täterätä!", "Ta-daaa!"), soundCue = SoundCue.ANIMAL_ELEPHANT, isTarget = true)
                    )
                )
                else -> QuadSeq(
                    lt("Ritmul 1-2-3", "Music Beat 1-2-3", "Rythme 1-2-3", "Ritmo 1-2-3", "Takt 1-2-3", "Ritmo 1-2-3"),
                    lt("Bate ritmul în ordine: 1 → 2 → 3!", "Tap the rhythm notes: 1 → 2 → 3!", "Ordre : 1 → 2 → 3 !", "Orden: 1 → 2 → 3", "Reihe: 1 → 2 → 3!", "Ordine: 1 → 2 → 3!"),
                    lt("1, 2, 3, cântăm!", "1, 2, 3 in tune!", "1, 2, 3 en rythme !", "¡1, 2, 3 a ritmo!", "1, 2, 3 im Takt!", "1, 2, 3 a tempo!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.MUSIC_NOTE, LearnBlue, LearnTeal, lt("1", "1", "1", "1", "1", "1"), lt("Unu!", "One!", "Un !", "¡Uno!", "Eins!", "Uno!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.MUSIC_NOTE, LearnOrange, LearnYellow, lt("2", "2", "2", "2", "2", "2"), lt("Doi!", "Two!", "Deux !", "¡Dos!", "Zwei!", "Due!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.MUSIC_NOTE, LearnPurple, LearnPink, lt("3", "3", "3", "3", "3", "3"), lt("Trei!", "Three!", "Trois !", "¡Tres!", "Drei!", "Tre!"), soundCue = SoundCue.XYLOPHONE_SCALE, isTarget = true)
                    )
                )
            }
            StoryWorldId.SWEET_BAKERY -> when (variant) {
                0 -> QuadSeq(
                    lt("Coacem Tortul Mare", "Bake Mic to Mare", "Ordre Pâtissier", "Orden de Pasteles", "Backen Schrittweise", "Ordine in Pasticceria"),
                    lt("De la mic la mare: Biscuit → Brioșă → Tort!", "Small to big: Cookie → Cupcake → Party Cake!", "Biscuit → Cupcake → Gâteau !", "Galleta → Cupcake → Tarta", "Keks → Cupcake → Torte!", "Biscotto → Cupcake → Torta!"),
                    lt("Cel mai dulce tort!", "Sweetest cake ever!", "Délicieux !", "¡Qué rico!", "Köstlich!", "Che dolcezza!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.COOKIE, LearnBrown, Color(0xFF4A2C1A), lt("1. Biscuit", "1. Cookie", "1. Biscuit", "1. Galleta", "1. Keks", "1. Biscotto"), lt("Mic!", "Small!", "Petit !", "¡Pequeño!", "Klein!", "Piccolo!"), soundCue = SoundCue.CRUNCH_BITE, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.CUPCAKE, LearnPink, LearnYellow, lt("2. Brioșă", "2. Cupcake", "2. Cupcake", "2. Cupcake", "2. Cupcake", "2. Cupcake"), lt("Mijlociu!", "Medium!", "Moyen !", "¡Mediano!", "Mittel!", "Medio!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.BIRTHDAY_CAKE, LearnPurple, LearnYellow, lt("3. Tort", "3. Party Cake", "3. Gâteau", "3. Tarta", "3. Torte", "3. Torta"), lt("Mare!", "Grand!", "Grand !", "¡Grande!", "Groß!", "Grande!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
                1 -> QuadSeq(
                    lt("Fructe în Ordine", "Rainbow Fruit Lineup", "Fruits en Ordre", "Frutas en Orden", "Fruchtfolge", "Frutta in Ordine"),
                    lt("Atinge: Afine → Măr → Banană!", "Tap in order: Berries → Apple → Banana!", "Myrtilles → Pomme → Banane !", "Arándanos → Manzana → Plátano", "Beeren → Apfel → Banane!", "Mirtilli → Mela → Banana!"),
                    lt("Salată plină de vitamine!", "Yummy fruit salad!", "Salade de fruits !", "¡Rica macedonia!", "Toller Obstsalat!", "Ottima macedonia!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.FRUIT_BERRY, LearnBlue, LearnPurple, lt("1. Afine", "1. Berries", "1. Myrtilles", "1. Arándanos", "1. Beeren", "1. Mirtilli"), lt("Afine!", "Berries!", "Myrtilles !", "¡Arándanos!", "Beeren!", "Mirtilli!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.FRUIT_APPLE, LearnRed, LearnGreen, lt("2. Măr", "2. Apple", "2. Pomme", "2. Manzana", "2. Apfel", "2. Mela"), lt("Măr!", "Apple!", "Pomme !", "¡Manzana!", "Apfel!", "Mela!"), soundCue = SoundCue.CRUNCH_BITE, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.FRUIT_BANANA, LearnYellow, LearnOrange, lt("3. Banană", "3. Banana", "3. Banane", "3. Plátano", "3. Banane", "3. Banana"), lt("Banană!", "Banana!", "Banane !", "¡Plátano!", "Banane!", "Banana!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
                else -> QuadSeq(
                    lt("Numără Gogoșile 1-2-3", "Donut Count 1-2-3", "Beignets 1-2-3", "Rosquillas 1-2-3", "Donuts 1-2-3", "Ciambelle 1-2-3"),
                    lt("Atinge gogoșile în ordine: 1 → 2 → 3!", "Tap donuts in order: 1 → 2 → 3!", "Ordre : 1 → 2 → 3 !", "Orden: 1 → 2 → 3", "Reihe: 1 → 2 → 3!", "Ordine: 1 → 2 → 3!"),
                    lt("1, 2, 3! Gata desertul!", "1, 2, 3! Dessert ready!", "1, 2, 3 ! Dessert prêt !", "¡1, 2, 3! ¡Postre listo!", "1, 2, 3! Fertig!", "1, 2, 3! Dolce pronto!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.DONUT, LearnPink, LearnYellow, lt("1", "1", "1", "1", "1", "1"), lt("Unu!", "One!", "Un !", "¡Uno!", "Eins!", "Uno!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.DONUT, LearnTeal, LearnPink, lt("2", "2", "2", "2", "2", "2"), lt("Doi!", "Two!", "Deux !", "¡Dos!", "Zwei!", "Due!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.DONUT, LearnOrange, LearnYellow, lt("3", "3", "3", "3", "3", "3"), lt("Trei!", "Three!", "Trois !", "¡Tres!", "Drei!", "Tre!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
            }
            StoryWorldId.SUNNY_FARM -> when (variant) {
                0 -> QuadSeq(
                    lt("Prietenii Fermei: Mic → Mare", "Farm Animals Small to Big", "Petit au Grand", "Pequeño a Grande", "Klein nach Groß", "Piccolo a Grande"),
                    lt("Atinge în ordine: Puișor → Oiță → Văcuță!", "Tap small to big: Chick → Sheep → Cow!", "Poussin → Mouton → Vache !", "Pollito → Oveja → Vaca", "Küken → Schaf → Kuh!", "Pulcino → Pecora → Mucca!"),
                    lt("Ce fermă minunată!", "Wonderful farm lineup!", "Belle ferme !", "¡Qué granja!", "Toller Bauernhof!", "Che bella fattoria!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.FARM_CHICK, LearnYellow, LearnOrange, lt("1. Puișor", "1. Chick", "1. Poussin", "1. Pollito", "1. Küken", "1. Pulcino"), lt("Piu!", "Peep!", "Piou !", "¡Pío!", "Piep!", "Pio!"), soundCue = SoundCue.BIRD_CHIRP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.ANIMAL_SHEEP, Color.White, LearnBrown, lt("2. Oiță", "2. Sheep", "2. Mouton", "2. Oveja", "2. Schaf", "2. Pecora"), lt("Beee!", "Baa!", "Bêê !", "¡Bee!", "Mäh!", "Beee!"), soundCue = SoundCue.ANIMAL_SHEEP, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.ANIMAL_COW, Color.White, LearnBrown, lt("3. Văcuță", "3. Cow", "3. Vache", "3. Vaca", "3. Kuh", "3. Mucca"), lt("Muuu!", "Mooo!", "Meuh !", "¡Muu!", "Muh!", "Muuu!"), soundCue = SoundCue.ANIMAL_COW, isTarget = true)
                    )
                )
                1 -> QuadSeq(
                    lt("Dimineața la Fermă", "Farm Morning Chore", "Matin à la Ferme", "Mañana en Granja", "Morgen am Hof", "Mattina in Fattoria"),
                    lt("Atinge în ordine: Tractor → Morcov → Ulcior cu Lapte!", "Order: Tractor → Carrot → Milk Jug!", "Tracteur → Carotte → Pichet !", "Tractor → Zanahoria → Leche", "Traktor → Möhre → Milch!", "Trattore → Carota → Latte!"),
                    lt("Treaba e gata!", "All chores finished!", "Tout est fini !", "¡Todo listo!", "Alles erledigt!", "Lavoro finito!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.FARM_TRACTOR, LearnGreen, LearnYellow, lt("1. Tractor", "1. Tractor", "1. Tracteur", "1. Tractor", "1. Traktor", "1. Trattore"), lt("Brum!", "Chug!", "Vroum !", "¡Brum!", "Brumm!", "Brum!"), soundCue = SoundCue.TRACTOR_CHUG, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.FARM_CARROT, LearnOrange, LearnGreen, lt("2. Morcov", "2. Carrot", "2. Carotte", "2. Zanahoria", "2. Möhre", "2. Carota"), lt("Recoltă!", "Harvest!", "Récolte !", "¡Cosecha!", "Ernte!", "Raccolto!"), soundCue = SoundCue.CRUNCH_BITE, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.FARM_MILK_JUG, LearnBlue, Color.White, lt("3. Lapte", "3. Milk", "3. Lait", "3. Leche", "3. Milch", "3. Latte"), lt("Proaspăt!", "Fresh!", "Frais !", "¡Fresco!", "Frisch!", "Fresco!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
                else -> QuadSeq(
                    lt("Porumb Auriu 1-2-3", "Golden Corn 1-2-3", "Maïs 1-2-3", "Maíz 1-2-3", "Mais 1-2-3", "Mais 1-2-3"),
                    lt("Numără știuleții: 1 → 2 → 3!", "Count the corn: 1 → 2 → 3!", "Ordre : 1 → 2 → 3 !", "Orden: 1 → 2 → 3", "Reihe: 1 → 2 → 3!", "Ordine: 1 → 2 → 3!"),
                    lt("1, 2, 3 știuleți aurii!", "1, 2, 3 golden ears!", "1, 2, 3 épis !", "¡1, 2, 3 mazorcas!", "1, 2, 3 Kolben!", "1, 2, 3 pannocchie!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.FARM_CORN, LearnYellow, LearnGreen, lt("1", "1", "1", "1", "1", "1"), lt("Unu!", "One!", "Un !", "¡Uno!", "Eins!", "Uno!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.FARM_CORN, LearnOrange, LearnGreen, lt("2", "2", "2", "2", "2", "2"), lt("Doi!", "Two!", "Deux !", "¡Dos!", "Zwei!", "Due!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.FARM_CORN, LearnRed, LearnGreen, lt("3", "3", "3", "3", "3", "3"), lt("Trei!", "Three!", "Trois !", "¡Tres!", "Drei!", "Tre!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
            }
            StoryWorldId.ARCTIC_ICE -> when (variant) {
                0 -> QuadSeq(
                    lt("Prietenii Polari: Mic → Mare", "Arctic Friends Small to Big", "Petit au Grand", "Pequeño a Grande", "Klein nach Groß", "Piccolo a Grande"),
                    lt("Atinge de la mic la mare: Pinguin → Focă → Urs Polar!", "Small to big: Penguin → Seal → Polar Bear!", "Pingouin → Phoque → Ours !", "Pingüino → Foca → Oso", "Pinguin → Robbe → Eisbär!", "Pinguino → Foca → Orso!"),
                    lt("Super echipă arctică!", "Awesome arctic team!", "Super équipe !", "¡Gran equipo!", "Tolles Team!", "Grande squadra!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.ARCTIC_PENGUIN, LearnBlue, LearnOrange, lt("1. Pinguin", "1. Penguin", "1. Pingouin", "1. Pingüino", "1. Pinguin", "1. Pinguino"), lt("Mic!", "Small!", "Petit !", "¡Pequeño!", "Klein!", "Piccolo!"), soundCue = SoundCue.PENGUIN_CHIRP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.ARCTIC_SEAL, LearnTeal, Color.White, lt("2. Focă", "2. Seal", "2. Phoque", "2. Foca", "2. Robbe", "2. Foca"), lt("Mijlocie!", "Medium!", "Moyen !", "¡Mediana!", "Mittel!", "Media!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.ARCTIC_POLAR_BEAR, LearnTeal, LearnBlue, lt("3. Urs Polar", "3. Polar Bear", "3. Ours Polaire", "3. Oso Polar", "3. Eisbär", "3. Orso Polare"), lt("Mare!", "Big!", "Grand !", "¡Grande!", "Groß!", "Grande!"), soundCue = SoundCue.ANIMAL_BEAR, isTarget = true)
                    )
                )
                1 -> QuadSeq(
                    lt("Plimbare pe Zăpadă", "Snowy Trail Steps", "Balade Polaire", "Paseo Polar", "Schneespaziergang", "Passeggiata Polare"),
                    lt("Atinge: Brad Înzăpezit → Săniuță → Iglu!", "Order: Snowy Pine → Sled → Igloo!", "Sapin → Luge → Iglou !", "Pino → Trineo → Iglú", "Tanne → Schlitten → Iglu!", "Abete → Slitta → Igloo!"),
                    lt("La căldură în iglu!", "Cozy inside the igloo!", "Bien au chaud !", "¡A gusto en el iglú!", "Gemütlich im Iglu!", "Al caldo nell'igloo!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.ARCTIC_PINE_SNOWY, LearnGreen, Color.White, lt("1. Brad", "1. Pine", "1. Sapin", "1. Pino", "1. Tanne", "1. Abete"), lt("Brad!", "Pine!", "Sapin !", "¡Pino!", "Tanne!", "Abete!"), soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.ARCTIC_SLED, LearnBrown, LearnRed, lt("2. Săniuță", "2. Sled", "2. Luge", "2. Trineo", "2. Schlitten", "2. Slitta"), lt("Vuuuum!", "Whoosh!", "Glisse !", "¡Fiuuu!", "Saus!", "Vuuuum!"), soundCue = SoundCue.WIND_WHOOSH, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.ARCTIC_IGLOO, LearnBlue, Color.White, lt("3. Iglu", "3. Igloo", "3. Iglou", "3. Iglú", "3. Iglu", "3. Igloo"), lt("Acasă!", "Home!", "Maison !", "¡Hogar!", "Zuhause!", "Casa!"), soundCue = SoundCue.ICE_TINKLE, isTarget = true)
                    )
                )
                else -> QuadSeq(
                    lt("Cristale de Gheață 1-2-3", "Ice Crystals 1-2-3", "Cristaux 1-2-3", "Cristales 1-2-3", "Eiskristalle 1-2-3", "Cristalli 1-2-3"),
                    lt("Numără în ordine: 1 → 2 → 3!", "Count in order: 1 → 2 → 3!", "Ordre : 1 → 2 → 3 !", "Orden: 1 → 2 → 3", "Reihe: 1 → 2 → 3!", "Ordine: 1 → 2 → 3!"),
                    lt("1, 2, 3 cristale sclipitoare!", "1, 2, 3 icy crystals!", "1, 2, 3 cristaux !", "¡1, 2, 3 cristales!", "1, 2, 3 Kristalle!", "1, 2, 3 cristalli!"),
                    listOf(
                        StoryProp("${idPrefix}_1", PropVisualKind.ARCTIC_ICICLE, LearnTeal, Color.White, lt("1", "1", "1", "1", "1", "1"), lt("Unu!", "One!", "Un !", "¡Uno!", "Eins!", "Uno!"), soundCue = SoundCue.ICE_TINKLE, isTarget = true),
                        StoryProp("${idPrefix}_2", PropVisualKind.ARCTIC_ICICLE, LearnBlue, Color.White, lt("2", "2", "2", "2", "2", "2"), lt("Doi!", "Two!", "Deux !", "¡Dos!", "Zwei!", "Due!"), soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_3", PropVisualKind.ARCTIC_ICICLE, LearnPurple, Color.White, lt("3", "3", "3", "3", "3", "3"), lt("Trei!", "Three!", "Trois !", "¡Tres!", "Drei!", "Tre!"), soundCue = SoundCue.CHIME, isTarget = true)
                    )
                )
            }
        }

        val expected = orderedProps.map { it.id }
        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = title,
            narration = narration,
            celebrationText = celebration,
            props = orderedProps.shuffled(rng),
            mechanic = SceneMechanic.SequenceOrder(expectedIds = expected)
        )
    }

    fun buildPeekABooScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        rng: Random,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val count = if (difficulty == DifficultyLevel.DISCOVERY) 3 else 4
        val worldItems = StoryVocabulary.itemsForWorld(worldId)
        val shift = ((chapterNumber - 1) * 2).mod(worldItems.size)
        val rotated = worldItems.drop(shift) + worldItems.take(shift)
        val pool = rotated.distinctBy { it.kind }.take(count)

        val cover = when (worldId) {
            StoryWorldId.ENCHANTED_FOREST, StoryWorldId.DINO_VALLEY -> CoverStyle.BUSH
            StoryWorldId.CORAL_LAGOON -> CoverStyle.SHELL
            StoryWorldId.CLOUD_KINGDOM, StoryWorldId.STAR_GALAXY, StoryWorldId.ARCTIC_ICE -> CoverStyle.CLOUD
            StoryWorldId.RAINBOW_MEADOW, StoryWorldId.MUSIC_TOWN, StoryWorldId.SWEET_BAKERY, StoryWorldId.SUNNY_FARM -> CoverStyle.GIFT_BOX
        }

        val variant = (chapterNumber - 1).mod(3)
        val title = when (variant) {
            0 -> lt("Cucubau! Cine e acolo?", "Peek-a-Boo Surprise!", "Coucou ! Qui est là ?", "¡Cucú! ¿Quién está ahí?", "Kuckuck! Wer ist da?", "Bubù-settete! Chi c'è?")
            1 -> lt("V-ați Ascunselea Magic", "Magic Hide & Seek", "Cache-Cache Magique", "Escondite Mágico", "Zauberversteck", "Nascondino Magico")
            else -> lt("Cutiuțele cu Surprize", "Secret Wonder Spots", "Cachettes Secrètes", "Sorpresas Escondidas", "Geheime Verstecke", "Scatole a Sorpresa")
        }

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = title,
            narration = lt(
                "Cucubau cu ${resident.name.ro}! Apasă ascunzătorile să descoperi cine stă pitit!",
                "Peek-a-boo with ${resident.name.en}! Tap each hiding spot to see who is inside!",
                "Coucou avec ${resident.name.fr} ! Touche chaque cachette !",
                "¡Cucú con ${resident.name.es}! ¡Toca cada escondite!",
                "Kuckuck mit ${resident.name.de}! Tippe jedes Versteck an!",
                "Bubù-settete con ${resident.name.it}! Tocca i nascondigli!"
            ),
            celebrationText = lt(
                "Cucubau! I-ai găsit pe toți prietenii!",
                "Peek-a-boo! You found every surprise friend!",
                "Coucou ! Tu as tout trouvé !",
                "¡Cucú! ¡Los encontraste a todos!",
                "Kuckuck! Alle gefunden!",
                "Bubù! Li hai trovati tutti!"
            ),
            props = pool.mapIndexed { idx, item ->
                StoryProp(
                    id = "${idPrefix}_p$idx",
                    visualKind = item.kind,
                    tintColor = item.primary,
                    secondaryColor = item.secondary,
                    label = item.label,
                    spokenPhrase = item.phrase,
                    soundCue = item.cue,
                    isTarget = true
                )
            },
            mechanic = SceneMechanic.PeekABoo(coverStyle = cover)
        )
    }

    fun buildMagicPotionMixScene(
        idPrefix: String,
        worldId: StoryWorldId,
        rng: Random,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val variant = (chapterNumber - 1).mod(3)

        val (title, p1, p2, res, cauldron) = when (worldId) {
            StoryWorldId.RAINBOW_MEADOW -> {
                val red = StoryVocabulary.colors[0]
                val blue = StoryVocabulary.colors[1]
                val yellow = StoryVocabulary.colors[2]
                val green = StoryVocabulary.colors[3]
                val orange = StoryVocabulary.colors[4]
                val purple = StoryVocabulary.colors[5]
                when (variant) {
                    0 -> PotionSpec(
                        lt("Cazanul de Culori", "Orange Butterfly Mix", "Mélange Papillon", "Mezcla Mariposa", "Falterzauber", "Pozione Farfalla"),
                        StoryProp("${idPrefix}_c1", PropVisualKind.PAINT_SPLASH, red.color, red.secondary, red.name, red.name, soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_c2", PropVisualKind.PAINT_SPLASH, yellow.color, yellow.secondary, yellow.name, yellow.name, soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_res", PropVisualKind.BUTTERFLY, orange.color, yellow.color, lt("Fluture Portocaliu", "Orange Butterfly", "Papillon Orange", "Mariposa Naranja", "Oranger Falter", "Farfalla Arancione"), lt("Roșu + Galben = Portocaliu!", "Red + Yellow = Orange!", "Rouge + Jaune = Orange !", "¡Rojo + Amarillo = Naranja!", "Rot + Gelb = Orange!", "Rosso + Giallo = Arancione!"), soundCue = SoundCue.CHIME, isTarget = true),
                        LearnPurple
                    )
                    1 -> PotionSpec(
                        lt("Poțiunea Florii Verzi", "Green Flower Alchemy", "Fleur Émeraude", "Flor Esmeralda", "Grüne Blume", "Fiore Verde"),
                        StoryProp("${idPrefix}_c1", PropVisualKind.PAINT_SPLASH, blue.color, blue.secondary, blue.name, blue.name, soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_c2", PropVisualKind.PAINT_SPLASH, yellow.color, yellow.secondary, yellow.name, yellow.name, soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_res", PropVisualKind.FLOWER, green.color, yellow.color, lt("Floare Verde", "Emerald Flower", "Fleur Verte", "Flor Verde", "Grüne Blume", "Fiore Verde"), lt("Albastru + Galben = Verde!", "Blue + Yellow = Green!", "Bleu + Jaune = Vert !", "¡Azul + Amarillo = Verde!", "Blau + Gelb = Grün!", "Blu + Giallo = Verde!"), soundCue = SoundCue.CHIME, isTarget = true),
                        LearnGreen
                    )
                    else -> PotionSpec(
                        lt("Arcul Mov Magic", "Purple Rainbow Mix", "Arc Violet Magique", "Arcoíris Morado", "Lila Regenbogen", "Arcobaleno Viola"),
                        StoryProp("${idPrefix}_c1", PropVisualKind.PAINT_SPLASH, red.color, red.secondary, red.name, red.name, soundCue = SoundCue.POP, isTarget = true),
                        StoryProp("${idPrefix}_c2", PropVisualKind.PAINT_SPLASH, blue.color, blue.secondary, blue.name, blue.name, soundCue = SoundCue.BOING, isTarget = true),
                        StoryProp("${idPrefix}_res", PropVisualKind.RAINBOW_ARC, purple.color, pinkColor(), lt("Curcubeu Mov", "Royal Rainbow", "Arc Violet", "Arcoíris Morado", "Zauberbogen", "Arcobaleno Viola"), lt("Roșu + Albastru = Mov!", "Red + Blue = Purple!", "Rouge + Bleu = Violet !", "¡Rojo + Azul = Morado!", "Rot + Blau = Lila!", "Rosso + Blu = Viola!"), soundCue = SoundCue.CHIME, isTarget = true),
                        LearnBlue
                    )
                }
            }
            StoryWorldId.CORAL_LAGOON -> when (variant) {
                0 -> PotionSpec(
                    lt("Poțiunea Comoară", "Ocean Gem Potion", "Potion Trésor", "Poción Gema", "Meerschatz-Mix", "Pozione Gemma"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.BUBBLE_GROUP, LearnBlue, LearnTeal, lt("Bulă", "Bubble", "Bulle", "Burbuja", "Blase", "Bolla"), lt("Bulă!", "Bubble!", "Bulle !", "¡Burbuja!", "Blase!", "Bolla!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.SHAPE_STAR, LearnYellow, LearnOrange, lt("Stea de Mare", "Sea Star", "Étoile", "Estrella", "Seestern", "Stella Marina"), lt("Stea!", "Star!", "Étoile !", "¡Estrella!", "Stern!", "Stella!"), soundCue = SoundCue.CHIME, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.SHAPE_DIAMOND, LearnTeal, LearnYellow, lt("Diamantul Mării", "Sea Diamond", "Diamant Marin", "Diamante Marino", "Meeresdiamant", "Diamante del Mare"), lt("Diamantul mării!", "Sparkling sea gem!", "Trésor marin !", "¡Gema marina!", "Ein Meerschatz!", "Gemma del mare!"), soundCue = SoundCue.CHIME, isTarget = true),
                    LearnBlue
                )
                1 -> PotionSpec(
                    lt("Scoica Fermecată", "Clownfish Surprise", "Surprise Poisson", "Pez Sorpresa", "Fisch-Zauber", "Sorpresa Pesciolino"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.SEA_SHELL, LearnPink, LearnYellow, lt("Scoică", "Shell", "Coquillage", "Concha", "Muschel", "Conchiglia"), lt("Scoică!", "Shell!", "Coquillage !", "¡Concha!", "Muschel!", "Conchiglia!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.SHAPE_TRIANGLE, LearnOrange, LearnYellow, lt("Triunghi", "Triangle", "Triangle", "Triángulo", "Dreieck", "Triangolo"), lt("Triunghi!", "Triangle!", "Triangle !", "¡Triángulo!", "Dreieck!", "Triangolo!"), soundCue = SoundCue.BOING, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.SEA_FISH, LearnOrange, LearnYellow, lt("Peștișor Aurit", "Golden Fish", "Poisson d'Or", "Pez Dorado", "Goldfisch", "Pesce d'Oro"), lt("Blub-blub! Peștișor!", "Blub! Cute clownfish!", "Plouf ! Poisson !", "¡Glup! ¡Pecito!", "Blubb! Fischlein!", "Blub! Pesciolino!"), soundCue = SoundCue.CHIME, isTarget = true),
                    LearnTeal
                )
                else -> PotionSpec(
                    lt("Cazanul Coralilor", "Big Whale Conjure", "Magie Baleine", "Magia Ballena", "Wal-Zauber", "Magia Balena"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.SHAPE_CIRCLE, LearnBlue, LearnTeal, lt("Cerc", "Circle", "Cercle", "Círculo", "Kreis", "Cerchio"), lt("Cerc!", "Circle!", "Cercle !", "¡Círculo!", "Kreis!", "Cerchio!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.BOAT_SAIL, LearnTeal, Color.White, lt("Bărcuță", "Boat", "Bateau", "Barco", "Boot", "Barchetta"), lt("Bărcuță!", "Boat!", "Bateau !", "¡Barco!", "Boot!", "Barca!"), soundCue = SoundCue.BOING, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.ANIMAL_WHALE, LearnBlue, Color.White, lt("Balena Prietenă", "Friendly Whale", "Baleine Amie", "Ballena Amiga", "Wal-Freund", "Balena Amica"), lt("Splash! Balena veselă!", "Splash! Whale is here!", "Plouf ! La baleine !", "¡Splash! ¡Ballena!", "Platsch! Der Wal!", "Splash! La balena!"), soundCue = SoundCue.CHIME, isTarget = true),
                    LearnBlue
                )
            }
            StoryWorldId.ENCHANTED_FOREST -> when (variant) {
                0 -> PotionSpec(
                    lt("Poțiunea Albinei", "Forest Honey Brew", "Potion Miel", "Poción de Miel", "Honigtrank", "Pozione del Miele"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.FOREST_ACORN, LearnBrown, LearnOrange, lt("Ghindă", "Acorn", "Gland", "Bellota", "Eichel", "Ghianda"), lt("Ghindă!", "Acorn!", "Gland !", "¡Bellota!", "Eichel!", "Ghianda!"), soundCue = SoundCue.CRUNCH_BITE, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.FOREST_MUSHROOM, LearnRed, Color.White, lt("Ciupercuță", "Mushroom", "Champignon", "Seta", "Pilz", "Fungo"), lt("Ciupercuță!", "Mushroom!", "Champignon !", "¡Seta!", "Pilz!", "Fungo!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.ANIMAL_BEE, LearnYellow, LearnBrown, lt("Albinuța Veselă", "Happy Bee", "Abeille", "Abeja", "Biene", "Ape Felice"), lt("Bzzz! Albinuța a apărut!", "Bzzz! Happy bee appeared!", "Bzzz ! L'abeille !", "¡Bzzz! ¡Salió la abeja!", "Bzzz! Die Biene!", "Bzzz! Ecco l'apina!"), soundCue = SoundCue.ANIMAL_BEE, isTarget = true),
                    LearnGreen
                )
                1 -> PotionSpec(
                    lt("Magia de Seară", "Wise Owl Brew", "Potion du Hibou", "Poción del Búho", "Eulenzauber", "Pozione del Gufo"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.ANIMAL_FROG, LearnGreen, LearnYellow, lt("Broscuță", "Frog", "Grenouille", "Rana", "Frosch", "Rana"), lt("Oac!", "Ribbit!", "Croa !", "¡Croac!", "Quak!", "Cra!"), soundCue = SoundCue.ANIMAL_FROG, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.ANIMAL_DUCK, LearnYellow, LearnOrange, lt("Rățușcă", "Duck", "Canard", "Pato", "Ente", "Anatra"), lt("Mac!", "Quack!", "Coin !", "¡Cuac!", "Quak!", "Qua!"), soundCue = SoundCue.ANIMAL_DUCK, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.ANIMAL_OWL, LearnPurple, LearnYellow, lt("Bufnița Înțeleaptă", "Wise Owl", "Hibou Sage", "Búho Sabio", "Kluge Eule", "Gufo Saggio"), lt("Hu-hu! Bufnița magică!", "Whoo! Wise owl!", "Hou ! Hibou sage !", "¡Uh! ¡Búho sabio!", "Hu-hu! Kluge Eule!", "Uhu! Gufo saggio!"), soundCue = SoundCue.ANIMAL_OWL, isTarget = true),
                    LearnGreen
                )
                else -> PotionSpec(
                    lt("Îmbrățișarea Pădurii", "Cuddly Bear Mix", "Potion de l'Ours", "Poción del Oso", "Bärenzauber", "Pozione dell'Orso"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.FOREST_MUSHROOM, LearnRed, Color.White, lt("Ciupercuță", "Mushroom", "Champignon", "Seta", "Pilz", "Fungo"), lt("Poc!", "Pop!", "Plop !", "¡Pop!", "Plopp!", "Pop!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.ANIMAL_CAT, LearnOrange, LearnYellow, lt("Pisicuță", "Kitty", "Chaton", "Gatito", "Kätzchen", "Gattino"), lt("Miau!", "Meow!", "Miaou !", "¡Miau!", "Miau!", "Miao!"), soundCue = SoundCue.ANIMAL_CAT, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.ANIMAL_BEAR, LearnBrown, LearnOrange, lt("Ursuleț Prietenos", "Friendly Bear", "Ours Ami", "Oso Amigo", "Lieber Bär", "Orso Amico"), lt("Mor-mor! Ce îmbrățișare!", "Grrr! Big bear hug!", "Grrr ! Gros câlin !", "¡Grrr! ¡Abrazo!", "Brumm! Bärenumarmung!", "Grrr! Abbraccio d'orso!"), soundCue = SoundCue.ANIMAL_BEAR, isTarget = true),
                    LearnGreen
                )
            }
            StoryWorldId.CLOUD_KINGDOM -> when (variant) {
                0 -> PotionSpec(
                    lt("Magia Curcubeului de Nor", "Sunny Umbrella Mix", "Parapluie Soleil", "Paraguas Mágico", "Regenschirm-Mix", "Ombrello Magico"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.RAINDROP, LearnBlue, LearnTeal, lt("Picătură", "Raindrop", "Goutte", "Gota", "Tropfen", "Goccia"), lt("Pic-pic!", "Drip!", "Plouf !", "¡Plic!", "Plitsch!", "Plic!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.SUN_DAY, LearnYellow, LearnOrange, lt("Soare", "Sun", "Soleil", "Sol", "Sonne", "Sole"), lt("Raze!", "Rays!", "Soleil !", "¡Sol!", "Sonne!", "Sole!"), soundCue = SoundCue.CHIME, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.UMBRELLA, LearnRed, LearnYellow, lt("Umbrela Veselă", "Rainbow Umbrella", "Joli Parapluie", "Paraguas Alegre", "Bunter Schirm", "Ombrello Allegro"), lt("Umbrela ne ține uscați!", "Bright magic umbrella!", "Super parapluie !", "¡Gran paraguas!", "Toller Regenschirm!", "Fantastico ombrello!"), soundCue = SoundCue.CHIME, isTarget = true),
                    LearnPurple
                )
                1 -> PotionSpec(
                    lt("Praf de Zâmbete", "Winter Joy Cauldron", "Joie d'Hiver", "Alegría Invernal", "Schnee-Freude", "Gioia Invernale"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.SNOWFLAKE, LearnTeal, Color.White, lt("Fulg", "Snowflake", "Flocon", "Copo", "Flocke", "Fiocco"), lt("Fulg!", "Snowflake!", "Flocon !", "¡Copo!", "Flocke!", "Fiocco!"), soundCue = SoundCue.CHIME, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.CLOUD_BIG, LearnBlue, Color.White, lt("Nor", "Cloud", "Nuage", "Nube", "Wolke", "Nuvola"), lt("Nor pufos!", "Fluffy cloud!", "Nuage !", "¡Nube!", "Wolke!", "Nuvola!"), soundCue = SoundCue.BOING, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.MOOD_HAPPY, LearnYellow, LearnOrange, lt("Zâmbet Luminos", "Happy Smile", "Grand Sourire", "Gran Sonrisa", "Lachen", "Sorriso"), lt("Toată lumea zâmbește!", "Everyone is happy!", "Tout le monde sourit !", "¡Todos felices!", "Alle lachen!", "Tutti felici!"), soundCue = SoundCue.CHIME, isTarget = true),
                    LearnTeal
                )
                else -> PotionSpec(
                    lt("Visul de Noapte", "Bedtime Moon Mix", "Lune des Rêves", "Leche de Luna", "Schlafmond-Mix", "Luna dei Sogni"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.ROUTINE_BOOK, LearnOrange, LearnYellow, lt("Carte", "Book", "Livre", "Libro", "Buch", "Libro"), lt("Poveste!", "Story!", "Histoire !", "¡Cuento!", "Buch!", "Storia!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.MOOD_SLEEPY, LearnPurple, LearnBlue, lt("Somn", "Sleepy", "Endormi", "Sueño", "Müde", "Sonno"), lt("Căscat!", "Yawn!", "Dodo !", "¡Sueño!", "Gähn!", "Sbadiglio!"), soundCue = SoundCue.BOING, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.MOON_NIGHT, LearnPurple, LearnYellow, lt("Luna Stelelor", "Dreamy Moon", "Lune Douce", "Luna Dulce", "Traummond", "Luna Dolce"), lt("Noapte bună, prieteni!", "Goodnight, sky friends!", "Bonne nuit !", "¡Buenas noches!", "Gute Nacht!", "Buonanotte!"), soundCue = SoundCue.CHIME, isTarget = true),
                    LearnPurple
                )
            }
            StoryWorldId.STAR_GALAXY -> when (variant) {
                0 -> PotionSpec(
                    lt("Combustibil Galactic", "Turbo Rocket Mix", "Mélange Fusée", "Mezcla Cohete", "Raketen-Mix", "Mix Razzo"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.ASTRONAUT_HELMET, LearnBlue, Color.White, lt("Cască", "Helmet", "Casque", "Casco", "Helm", "Casco"), lt("Echipat!", "Helmet!", "Casque !", "¡Casco!", "Helm!", "Casco!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.COMET, LearnPurple, LearnPink, lt("Cometă", "Comet", "Comète", "Cometa", "Komet", "Cometa"), lt("Zoom cometă!", "Zoom comet!", "Comète !", "¡Cometa!", "Komet!", "Cometa veloce!"), soundCue = SoundCue.ROCKET_WHOOSH, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.ROCKET, LearnRed, LearnYellow, lt("Racheta Turbo", "Turbo Rocket", "Fusée Turbo", "Cohete Turbo", "Turbo-Rakete", "Razzo Turbo"), lt("Vuuuum! Racheta magică!", "Whoosh! Magic rocket!", "Vroum ! La fusée !", "¡Fiuuu! ¡El cohete!", "Wusch! Die Rakete!", "Vuuuum! Il razzo magico!"), soundCue = SoundCue.ROCKET_WHOOSH, isTarget = true),
                    LearnPurple
                )
                1 -> PotionSpec(
                    lt("Întâlnire pe Planetă", "Alien Buddy Mix", "Mélange Alien", "Mezcla Alien", "Alien-Mix", "Mix Alieno"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.ROCKET, LearnRed, LearnYellow, lt("Rachetă", "Rocket", "Fusée", "Cohete", "Rakete", "Razzo"), lt("Vuuuum!", "Whoosh!", "Vroum !", "¡Fiuuu!", "Wusch!", "Vuuuum!"), soundCue = SoundCue.ROCKET_WHOOSH, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.PLANET_SATURN, LearnOrange, LearnYellow, lt("Planetă", "Planet", "Planète", "Planeta", "Planet", "Pianeta"), lt("Inele!", "Rings!", "Anneaux !", "¡Anillos!", "Ringe!", "Anelli!"), soundCue = SoundCue.CHIME, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.ALIEN_FRIEND, LearnGreen, LearnYellow, lt("Extraterestru Vesel", "Happy Alien", "Alien Joyeux", "Alien Feliz", "Lieber Alien", "Alieno Felice"), lt("Bip-bop! Salutare!", "Beep-boop! New friend!", "Bip-bop ! Nouvel ami !", "¡Bip-bop! ¡Amigo!", "Piep! Neuer Freund!", "Bip-bop! Nuovo amico!"), soundCue = SoundCue.UFO_ZAP, isTarget = true),
                    LearnBlue
                )
                else -> PotionSpec(
                    lt("Atelierul OZN", "Cosmic Saucer Brew", "Atelier OVNI", "Taller OVNI", "Ufo-Werkstatt", "Officina UFO"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.ALIEN_FRIEND, LearnGreen, LearnYellow, lt("Alien", "Alien", "Alien", "Alien", "Alien", "Alieno"), lt("Salut!", "Hi!", "Coucou !", "¡Hola!", "Hallo!", "Ciao!"), soundCue = SoundCue.UFO_ZAP, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.COMET, LearnYellow, LearnOrange, lt("Cometă", "Comet", "Comète", "Cometa", "Komet", "Cometa"), lt("Sclipici!", "Sparkle!", "Brille !", "¡Brilla!", "Funkel!", "Brilla!"), soundCue = SoundCue.CHIME, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.UFO_SAUCER, LearnPurple, LearnTeal, lt("Farfuria OZN", "Glowing UFO", "Soucoupe Magique", "OVNI Mágico", "Leucht-Ufo", "UFO Magico"), lt("Zzzap! Zbor lin!", "Zzzap! Glowing UFO!", "Zzzap ! Soucoupe !", "¡Zzzap! ¡OVNI!", "Zzzap! Ufo!", "Zzzap! Disco volante!"), soundCue = SoundCue.UFO_ZAP, isTarget = true),
                    LearnPurple
                )
            }
            StoryWorldId.DINO_VALLEY -> when (variant) {
                0 -> PotionSpec(
                    lt("Cazanul Dinozaurilor", "Longneck Dino Mix", "Mélange Dino", "Mezcla Dino", "Dino-Mix", "Mix dei Dinosauri"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.PALM_TREE, LearnGreen, LearnBrown, lt("Frunze", "Leaves", "Feuilles", "Hojas", "Blätter", "Foglie"), lt("Frunze verzi!", "Crunchy leaves!", "Feuilles !", "¡Hojas verdes!", "Blätter!", "Foglie verdi!"), soundCue = SoundCue.CRUNCH_BITE, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.DINO_EGG, LearnYellow, LearnOrange, lt("Ou Dino", "Dino Egg", "Œuf Dino", "Huevo Dino", "Dino-Ei", "Uovo Dino"), lt("Ou dino!", "Warm egg!", "Œuf chaud !", "¡Huevo tibio!", "Warmes Ei!", "Uovo dino!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.DINO_LONGNECK, LearnTeal, LearnYellow, lt("Dino Prieten", "Friendly Dino", "Gentil Dino", "Dino Amigo", "Lieber Dino", "Dino Amico"), lt("Raaawr vesel! Dino prieten!", "Friendly raaawr! Dino friend!", "Graou ! Ami dino !", "¡Raaawr! ¡Amigo dino!", "Raaawr! Dino-Freund!", "Raaawr felice! Amico dino!"), soundCue = SoundCue.DINO_ROAR, isTarget = true),
                    LearnOrange
                )
                1 -> PotionSpec(
                    lt("Urma lui T-Rex", "T-Rex Amber Mix", "Mélange T-Rex", "Mezcla T-Rex", "T-Rex-Zauber", "Mix T-Rex"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.DINO_FOOTPRINT, LearnBrown, LearnOrange, lt("Urmă", "Footprint", "Empreinte", "Huella", "Spur", "Orma"), lt("Trop!", "Stomp!", "Patatras !", "¡Pum!", "Stampf!", "Tonf!"), soundCue = SoundCue.DRUM_BOOM, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.DINO_AMBER, LearnOrange, LearnYellow, lt("Chihlimbar", "Amber", "Ambre", "Ámbar", "Bernstein", "Ambra"), lt("Strălucește!", "Glow!", "Brille !", "¡Brilla!", "Funkel!", "Brilla!"), soundCue = SoundCue.CHIME, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.DINO_TREX, LearnGreen, LearnYellow, lt("T-Rex Vesel", "Happy T-Rex", "T-Rex Joyeux", "T-Rex Feliz", "Fröhlicher T-Rex", "T-Rex Felice"), lt("Raaawr! T-Rex a venit la joacă!", "Raaawr! T-Rex came to play!", "Graou ! T-Rex arrive !", "¡Raaawr! ¡Vino T-Rex!", "Raaawr! T-Rex spielt mit!", "Raaawr! È arrivato T-Rex!"), soundCue = SoundCue.DINO_ROAR, isTarget = true),
                    LearnOrange
                )
                else -> PotionSpec(
                    lt("Piatra Vulcanului", "Golden Amber Forge", "Forge d'Ambre", "Forja de Ámbar", "Bernsteinschmiede", "Forgia d'Ambra"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.VOLCANO_HAPPY, LearnBrown, LearnOrange, lt("Vulcan", "Volcano", "Volcan", "Volcán", "Vulkan", "Vulcano"), lt("Bum!", "Boom!", "Boum !", "¡Bum!", "Bumm!", "Bum!"), soundCue = SoundCue.DRUM_BOOM, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.PALM_TREE, LearnGreen, LearnBrown, lt("Palmier", "Palm", "Palmier", "Palmera", "Palme", "Palma"), lt("Frunze!", "Leaves!", "Feuilles !", "¡Hojas!", "Blätter!", "Foglie!"), soundCue = SoundCue.BOING, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.DINO_AMBER, LearnOrange, LearnYellow, lt("Chihlimbar Auriu", "Golden Amber", "Ambre Doré", "Ámbar Dorado", "Goldbernstein", "Ambra Dorata"), lt("O bijuterie preistorică!", "Glowing amber treasure!", "Un trésor d'ambre !", "¡Tesoro de ámbar!", "Leuchtender Bernstein!", "Tesoro d'ambra!"), soundCue = SoundCue.CHIME, isTarget = true),
                    LearnBrown
                )
            }
            StoryWorldId.MUSIC_TOWN -> when (variant) {
                0 -> PotionSpec(
                    lt("Orchestra Magică", "Rainbow Xylophone Mix", "Mélange Musical", "Mezcla Musical", "Klang-Kessel", "Mix Musicale"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.DRUM, LearnRed, LearnYellow, lt("Tobă", "Drum", "Tambour", "Tambor", "Trommel", "Tamburo"), lt("Bum-bum! Toba!", "Boom! Drum!", "Boum ! Tambour !", "¡Bum! ¡Tambor!", "Bumm! Trommel!", "Bum! Tamburo!"), soundCue = SoundCue.DRUM_BOOM, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.TRUMPET, LearnOrange, LearnYellow, lt("Trompetă", "Trumpet", "Trompette", "Trompeta", "Trompete", "Tromba"), lt("Ta-ta-ta! Trompeta!", "Toot! Trumpet!", "Tut ! Trompette !", "¡Tut! ¡Trompeta!", "Tüt! Trompete!", "Tut! Tromba!"), soundCue = SoundCue.ANIMAL_ELEPHANT, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.XYLOPHONE, LearnPurple, LearnPink, lt("Xilofon Curcubeu", "Rainbow Xylophone", "Xylophone", "Xilófono", "Xylophon", "Xilofono"), lt("Ding-ding! Xilofonul magic!", "Ding! Rainbow xylophone!", "Ding ! Xylophone !", "¡Ding! ¡Xilófono!", "Ding! Regenbogen-Xylophon!", "Ding! Xilofono magico!"), soundCue = SoundCue.XYLOPHONE_SCALE, isTarget = true),
                    LearnPink
                )
                1 -> PotionSpec(
                    lt("Trenul Muzical", "Sound Train Alchemy", "Train Sonore", "Tren Sonoro", "Klangzug-Mix", "Treno Sonoro"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.MUSIC_NOTE, LearnPurple, LearnPink, lt("Notă", "Note", "Note", "Nota", "Note", "Nota"), lt("La-la!", "La-la!", "La-la !", "¡La-la!", "La-la!", "La-la!"), soundCue = SoundCue.XYLOPHONE_SCALE, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.CAR_BEEP, LearnRed, LearnBlue, lt("Mașinuță", "Car", "Voiture", "Coche", "Auto", "Auto"), lt("Bip-bip!", "Beep!", "Bip !", "¡Bip!", "Tut!", "Bip!"), soundCue = SoundCue.CAR_HORN, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.TRAIN_CHOO, LearnBlue, LearnRed, lt("Trenul Melodiilor", "Melody Train", "Train Mélodie", "Tren Melodía", "Melodiezug", "Treno Melodia"), lt("Uuu-uuu! Toți la bord!", "Choo-choo! All aboard!", "Tchou ! En voiture !", "¡Chú-chú! ¡Subid!", "Tschu! Einsteigen!", "Ciuf-ciuf! Tutti a bordo!"), soundCue = SoundCue.TRAIN_CHOO, isTarget = true),
                    LearnBlue
                )
                else -> PotionSpec(
                    lt("Chitara Fermecată", "Rock Guitar Blend", "Mélange Guitare", "Mezcla Guitarra", "Gitarren-Mix", "Mix Chitarra"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.XYLOPHONE, LearnTeal, LearnPink, lt("Xilofon", "Xylophone", "Xylophone", "Xilófono", "Xylophon", "Xilofono"), lt("Ding!", "Ding!", "Ding !", "¡Ding!", "Ding!", "Din!"), soundCue = SoundCue.XYLOPHONE_SCALE, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.MUSIC_NOTE, LearnYellow, LearnOrange, lt("Notă", "Note", "Note", "Nota", "Note", "Nota"), lt("Melodie!", "Note!", "Note !", "¡Nota!", "Note!", "Nota!"), soundCue = SoundCue.CHIME, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.GUITAR, LearnOrange, LearnBrown, lt("Chitara Veselă", "Happy Guitar", "Guitare Joyeuse", "Guitarra Alegre", "Tolle Gitarre", "Chitarra Allegra"), lt("Tring-tring! Ce sunet grozav!", "Strum! Awesome guitar!", "Dring ! Super guitare !", "¡Tring! ¡Gran guitarra!", "Kling! Tolle Gitarre!", "Tring! Fantastica chitarra!"), soundCue = SoundCue.GUITAR_TWANG, isTarget = true),
                    LearnPurple
                )
            }
            StoryWorldId.SWEET_BAKERY -> when (variant) {
                0 -> PotionSpec(
                    lt("Rețeta Dulce", "Ice Cream Recipe", "Recette Glacée", "Receta Helada", "Eis-Rezept", "Ricetta Gelato"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.FRUIT_BERRY, LearnPurple, LearnPink, lt("Afine", "Berries", "Myrtilles", "Arándanos", "Beeren", "Mirtilli"), lt("Afine dulci!", "Sweet berries!", "Myrtilles !", "¡Arándanos!", "Beeren!", "Mirtilli dolci!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.COOKIE, LearnBrown, LearnYellow, lt("Biscuit", "Cookie", "Biscuit", "Galleta", "Keks", "Biscotto"), lt("Biscuit crocant!", "Crunchy cookie!", "Biscuit !", "¡Galleta!", "Keks!", "Biscotto croccante!"), soundCue = SoundCue.CRUNCH_BITE, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.ICE_CREAM, LearnPink, LearnYellow, lt("Înghețată Curcubeu", "Rainbow Ice Cream", "Glace Arc-en-Ciel", "Helado Mágico", "Regenbogen-Eis", "Gelato Arcobaleno"), lt("Miam! Înghețată magică!", "Yum! Rainbow ice cream!", "Miam ! Glace magique !", "¡Ñam! ¡Helado mágico!", "Lecker! Regenbogen-Eis!", "Gnam! Gelato arcobaleno!"), soundCue = SoundCue.CHIME, isTarget = true),
                    LearnPink
                )
                1 -> PotionSpec(
                    lt("Brioșa cu Fructe", "Fruit Cupcake Mix", "Mélange Cupcake", "Mezcla Cupcake", "Frucht-Cupcake", "Mix Cupcake"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.FRUIT_APPLE, LearnRed, LearnGreen, lt("Măr", "Apple", "Pomme", "Manzana", "Apfel", "Mela"), lt("Măr dulce!", "Sweet apple!", "Pomme !", "¡Manzana!", "Apfel!", "Mela!"), soundCue = SoundCue.CRUNCH_BITE, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.FRUIT_BANANA, LearnYellow, LearnOrange, lt("Banană", "Banana", "Banane", "Plátano", "Banane", "Banana"), lt("Banană!", "Banana!", "Banane !", "¡Plátano!", "Banane!", "Banana!"), soundCue = SoundCue.BOING, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.CUPCAKE, LearnPink, LearnYellow, lt("Brioșă cu Fructe", "Fruit Cupcake", "Cupcake aux Fruits", "Magdalena Frutal", "Frucht-Cupcake", "Cupcake alla Frutta"), lt("Miam! Brioșă pufoasă!", "Yum! Fluffy cupcake!", "Miam ! Super cupcake !", "¡Ñam! ¡Magdalena!", "Lecker! Cupcake!", "Gnam! Cupcake soffice!"), soundCue = SoundCue.CHIME, isTarget = true),
                    LearnOrange
                )
                else -> PotionSpec(
                    lt("Tortul de Petrecere", "Party Cake Alchemy", "Gâteau de Fête", "Tarta Festiva", "Festtorten-Mix", "Torta delle Feste"),
                    StoryProp("${idPrefix}_m1", PropVisualKind.DONUT, LearnPink, LearnYellow, lt("Gogoașă", "Donut", "Beignet", "Rosquilla", "Donut", "Ciambella"), lt("Gogoașă!", "Donut!", "Beignet !", "¡Rosquilla!", "Donut!", "Ciambella!"), soundCue = SoundCue.POP, isTarget = true),
                    StoryProp("${idPrefix}_m2", PropVisualKind.LOLLIPOP, LearnRed, LearnPink, lt("Acadea", "Lollipop", "Sucette", "Piruleta", "Lutscher", "Lecca-lecca"), lt("Dulce!", "Sweet!", "Sucré !", "¡Dulce!", "Süß!", "Dolce!"), soundCue = SoundCue.BOING, isTarget = true),
                    StoryProp("${idPrefix}_res", PropVisualKind.BIRTHDAY_CAKE, LearnPink, LearnYellow, lt("Tort Festiv", "Party Cake", "Gâteau de Fête", "Tarta de Fiesta", "Festtorte", "Torta di Festa"), lt("Uraaa! Cel mai bun tort!", "Hooray! Yummiest party cake!", "Hourra ! Quel gâteau !", "¡Viva! ¡Rica tarta!", "Hurra! Beste Torte!", "Evviva! Che torta!"), soundCue = SoundCue.CHIME, isTarget = true),
                    LearnPurple
                )
            }
            StoryWorldId.SUNNY_FARM -> PotionSpec(
                lt("Coșul Fermei", "Farm Harvest Bowl", "Panier de Ferme", "Cesta de Granja", "Bauern-Korb", "Cesto Fattoria"),
                StoryProp("${idPrefix}_m1", PropVisualKind.FARM_CARROT, LearnOrange, LearnGreen, lt("Morcov", "Carrot", "Carotte", "Zanahoria", "Möhre", "Carota"), lt("Morcov!", "Carrot!", "Carotte !", "¡Zanahoria!", "Möhre!", "Carota!"), soundCue = SoundCue.CRUNCH_BITE, isTarget = true),
                StoryProp("${idPrefix}_m2", PropVisualKind.FARM_CORN, LearnYellow, LearnGreen, lt("Porumb", "Corn", "Maïs", "Maíz", "Mais", "Mais"), lt("Porumb!", "Corn!", "Maïs !", "¡Maíz!", "Mais!", "Mais!"), soundCue = SoundCue.POP, isTarget = true),
                StoryProp("${idPrefix}_res", PropVisualKind.FARM_CHICK, LearnYellow, LearnOrange, lt("Puișor Vesel", "Happy Chick", "Poussin", "Pollito", "Küken", "Pulcino"), lt("Piu-piu! Ce bucurie!", "Peep-peep! Farm joy!", "Piou !", "¡Pío!", "Piep!", "Pio!"), soundCue = SoundCue.BIRD_CHIRP, isTarget = true),
                LearnGreen
            )
            StoryWorldId.ARCTIC_ICE -> PotionSpec(
                lt("Cristalul Arctic", "Frosty Gem Sparkle", "Cristal Polaire", "Cristal Polar", "Eiskristall", "Cristallo Polare"),
                StoryProp("${idPrefix}_m1", PropVisualKind.ARCTIC_PINE_SNOWY, LearnGreen, Color.White, lt("Brad", "Pine", "Sapin", "Pino", "Tanne", "Abete"), lt("Zăpadă!", "Snowy!", "Neige !", "¡Nieve!", "Schnee!", "Neve!"), soundCue = SoundCue.POP, isTarget = true),
                StoryProp("${idPrefix}_m2", PropVisualKind.ARCTIC_ICICLE, LearnTeal, Color.White, lt("Gheață", "Ice", "Glace", "Hielo", "Eis", "Ghiaccio"), lt("Cling!", "Clink!", "Tint !", "¡Clinc!", "Kling!", "Din!"), soundCue = SoundCue.ICE_TINKLE, isTarget = true),
                StoryProp("${idPrefix}_res", PropVisualKind.ARCTIC_PENGUIN, LearnBlue, LearnOrange, lt("Pinguin Prieten", "Penguin Pal", "Ami Pingouin", "Amigo Pingüino", "Pinguin-Freund", "Amico Pinguino"), lt("Plic-plic! Prieten nou!", "Waddle! New friend!", "Coucou !", "¡Amigo!", "Hallo!", "Nuovo amico!"), soundCue = SoundCue.CHIME, isTarget = true),
                LearnBlue
            )
        }

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = title,
            narration = lt(
                "Pune ${p1.label.ro} și ${p2.label.ro} în cazanul lui ${resident.name.ro} pentru magie!",
                "Toss ${p1.label.en} and ${p2.label.en} into ${resident.name.en}'s cauldron for magic!",
                "Mélange ${p1.label.fr} et ${p2.label.fr} dans le chaudron !",
                "¡Mezcla ${p1.label.es} y ${p2.label.es} en el caldero!",
                "Gib ${p1.label.de} und ${p2.label.de} in den Kessel!",
                "Metti ${p1.label.it} e ${p2.label.it} nel calderone!"
            ),
            celebrationText = res.spokenPhrase,
            props = listOf(p1, p2),
            mechanic = SceneMechanic.MagicPotionMix(resultProp = res, cauldronColor = cauldron)
        )
    }

    fun buildMusicalJamScene(
        idPrefix: String,
        worldId: StoryWorldId,
        difficulty: DifficultyLevel,
        rng: Random,
        chapterNumber: Int = 1
    ): StoryScene {
        val resident = WorldResidents.forWorld(worldId)
        val notesNeeded = when (difficulty) {
            DifficultyLevel.DISCOVERY -> 4
            DifficultyLevel.ADVENTURE -> 5
            DifficultyLevel.KINDERGARTEN -> 6
        }
        val worldItems = StoryVocabulary.itemsForWorld(worldId)
        val shift = ((chapterNumber - 1) * 2).mod(worldItems.size)
        val rotated = worldItems.drop(shift) + worldItems.take(shift)
        val distinctCueBand = rotated.distinctBy { it.cue }
        val bandPool = if (distinctCueBand.size >= 3) {
            distinctCueBand.take(3)
        } else {
            rotated.distinctBy { it.kind }.take(3)
        }

        val variant = (chapterNumber - 1).mod(3)
        val title = when (variant) {
            0 -> lt("Trupa Veselă!", "Happy Band Jam!", "Concert Joyeux !", "¡Banda Alegre!", "Fröhliche Band!", "Banda Allegra!")
            1 -> lt("Dansul Sunetelor", "Sound Party Jam", "Fête des Sons", "Fiesta de Ritmo", "Klang-Party", "Festa dei Suoni")
            else -> lt("Ritm și Distracție", "Rhythm Makers", "Rois du Rythme", "Reyes del Ritmo", "Rhythmus-Stars", "Stelle del Ritmo")
        }

        return StoryScene(
            sceneId = idPrefix,
            chapterTitle = title,
            narration = lt(
                "Cântă cu trupa lui ${resident.name.ro}! Apasă prietenii în orice ritm ($notesNeeded ori)!",
                "Jam with ${resident.name.en}'s band! Tap any friend $notesNeeded times to dance!",
                "Joue avec l'orchestre de ${resident.name.fr} ! Touche $notesNeeded fois !",
                "¡Toca con la banda de ${resident.name.es}! ¡Pulsa $notesNeeded veces!",
                "Spiel mit ${resident.name.de}s Band! Tippe $notesNeeded-mal!",
                "Suona con la band di ${resident.name.it}! Tocca $notesNeeded volte!"
            ),
            celebrationText = lt(
                "Uraaa! Ce concert grozav ați făcut!",
                "Hooray! What an awesome concert!",
                "Hourra ! Quel concert génial !",
                "¡Hurra! ¡Qué concierto genial!",
                "Hurra! Was für ein tolles Konzert!",
                "Evviva! Che concerto fantastico!"
            ),
            props = bandPool.mapIndexed { idx, item ->
                StoryProp(
                    id = "${idPrefix}_j$idx",
                    visualKind = item.kind,
                    tintColor = item.primary,
                    secondaryColor = item.secondary,
                    label = item.label,
                    spokenPhrase = item.phrase,
                    soundCue = item.cue,
                    isTarget = true
                )
            },
            mechanic = SceneMechanic.MusicalJam(requiredNotes = notesNeeded)
        )
    }

    private fun pinkColor() = LearnPink

    private data class CatchSpec(
        val kind: PropVisualKind,
        val primary: Color,
        val secondary: Color,
        val label: LocalizedText,
        val title: LocalizedText
    )

    private data class QuadSeq(
        val title: LocalizedText,
        val narration: LocalizedText,
        val celebration: LocalizedText,
        val props: List<StoryProp>
    )

    private data class QuadFeed(
        val goodies: List<VocabItem>,
        val distractors: List<VocabItem>,
        val title: LocalizedText,
        val prompt: LocalizedText
    )

    private data class PotionSpec(
        val title: LocalizedText,
        val p1: StoryProp,
        val p2: StoryProp,
        val res: StoryProp,
        val cauldron: Color
    )
}
