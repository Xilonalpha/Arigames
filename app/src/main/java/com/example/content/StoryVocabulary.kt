package com.example.content

import androidx.compose.ui.graphics.Color
import com.example.model.LocalizedText
import com.example.model.PropVisualKind
import com.example.model.SoundCue
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnBrown
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnRed
import com.example.ui.theme.LearnTeal
import com.example.ui.theme.LearnYellow

fun lt(ro: String, en: String, fr: String, es: String, de: String, it: String) =
    LocalizedText(ro, en, fr, es, de, it)

data class VocabItem(
    val id: String,
    val kind: PropVisualKind,
    val primary: Color,
    val secondary: Color,
    val label: LocalizedText,
    val phrase: LocalizedText,
    val cue: SoundCue
)

data class ColorEntry(
    val id: String,
    val color: Color,
    val secondary: Color,
    val name: LocalizedText
)

object StoryVocabulary {
    val colors = listOf(
        ColorEntry("red", LearnRed, LearnYellow, lt("Roșu", "Red", "Rouge", "Rojo", "Rot", "Rosso")),
        ColorEntry("blue", LearnBlue, LearnTeal, lt("Albastru", "Blue", "Bleu", "Azul", "Blau", "Blu")),
        ColorEntry("yellow", LearnYellow, LearnOrange, lt("Galben", "Yellow", "Jaune", "Amarillo", "Gelb", "Giallo")),
        ColorEntry("green", LearnGreen, LearnYellow, lt("Verde", "Green", "Vert", "Verde", "Grün", "Verde")),
        ColorEntry("orange", LearnOrange, LearnYellow, lt("Portocaliu", "Orange", "Orange", "Naranja", "Orange", "Arancione")),
        ColorEntry("purple", LearnPurple, LearnPink, lt("Mov", "Purple", "Violet", "Morado", "Lila", "Viola")),
        ColorEntry("pink", LearnPink, LearnPurple, lt("Roz", "Pink", "Rose", "Rosa", "Rosa", "Rosa")),
        ColorEntry("teal", LearnTeal, LearnBlue, lt("Turcoaz", "Teal", "Turquoise", "Turquesa", "Türkis", "Turchese"))
    )

    val numbers = listOf(
        1 to lt("Unu", "One", "Un", "Uno", "Eins", "Uno"),
        2 to lt("Doi", "Two", "Deux", "Dos", "Zwei", "Due"),
        3 to lt("Trei", "Three", "Trois", "Tres", "Drei", "Tre"),
        4 to lt("Patru", "Four", "Quatre", "Cuatro", "Vier", "Quattro"),
        5 to lt("Cinci", "Five", "Cinq", "Cinco", "Fünf", "Cinque"),
        6 to lt("Șase", "Six", "Six", "Seis", "Sechs", "Sei"),
        7 to lt("Șapte", "Seven", "Sept", "Siete", "Sieben", "Sette"),
        8 to lt("Opt", "Eight", "Huit", "Ocho", "Acht", "Otto"),
        9 to lt("Nouă", "Nine", "Neuf", "Nueve", "Neun", "Nove"),
        10 to lt("Zece", "Ten", "Dix", "Diez", "Zehn", "Dieci")
    )

    val shapes = listOf(
        VocabItem("circle", PropVisualKind.SHAPE_CIRCLE, LearnYellow, LearnOrange, lt("Cerc", "Circle", "Cercle", "Círculo", "Kreis", "Cerchio"), lt("Cerc rotund!", "Round circle!", "Cercle rond !", "¡Círculo redondo!", "Runder Kreis!", "Cerchio tondo!"), SoundCue.BOING),
        VocabItem("triangle", PropVisualKind.SHAPE_TRIANGLE, LearnOrange, LearnYellow, lt("Triunghi", "Triangle", "Triangle", "Triángulo", "Dreieck", "Triangolo"), lt("Triunghi cu 3 colțuri!", "3-corner triangle!", "Triangle !", "¡Triángulo!", "Dreieck!", "Triangolo!"), SoundCue.CHIME),
        VocabItem("square", PropVisualKind.SHAPE_SQUARE, LearnBlue, LearnTeal, lt("Pătrat", "Square", "Carré", "Cuadrado", "Quadrat", "Quadrato"), lt("Pătrat cu 4 laturi!", "4-sided square!", "Carré !", "¡Cuadrado!", "Quadrat!", "Quadrato!"), SoundCue.POP),
        VocabItem("star", PropVisualKind.SHAPE_STAR, LearnYellow, LearnOrange, lt("Stea", "Star", "Étoile", "Estrella", "Stern", "Stella"), lt("Stea strălucitoare!", "Shining star!", "Étoile !", "¡Estrella!", "Stern!", "Stella brillante!"), SoundCue.CHIME),
        VocabItem("heart", PropVisualKind.SHAPE_HEART, LearnPink, LearnRed, lt("Inimă", "Heart", "Cœur", "Corazón", "Herz", "Cuore"), lt("Inimă veselă!", "Happy heart!", "Cœur !", "¡Corazón!", "Herz!", "Cuore felice!"), SoundCue.BOING),
        VocabItem("diamond", PropVisualKind.SHAPE_DIAMOND, LearnTeal, LearnBlue, lt("Romb", "Diamond", "Losange", "Rombo", "Raute", "Rombo"), lt("Romb strălucitor!", "Sparkling diamond!", "Losange !", "¡Rombo!", "Raute!", "Rombo brillante!"), SoundCue.CHIME),
        VocabItem("hexagon", PropVisualKind.SHAPE_HEXAGON, LearnPurple, LearnPink, lt("Hexagon", "Hexagon", "Hexagone", "Hexágono", "Sechseck", "Esagono"), lt("Hexagon cu 6 laturi!", "6-sided hexagon!", "Hexagone !", "¡Hexágono!", "Sechseck!", "Esagono!"), SoundCue.POP)
    )

    val animals = listOf(
        VocabItem("cat", PropVisualKind.ANIMAL_CAT, LearnOrange, LearnYellow, lt("Pisica", "Cat", "Chat", "Gato", "Katze", "Gatto"), lt("Miau! Pisica!", "Meow! Cat!", "Miaou ! Chat !", "¡Miau! ¡Gato!", "Miau! Katze!", "Miao! Gatto!"), SoundCue.ANIMAL_CAT),
        VocabItem("dog", PropVisualKind.ANIMAL_DOG, LearnBrown, LearnYellow, lt("Cățelul", "Dog", "Chien", "Perro", "Hund", "Cane"), lt("Ham, ham! Cățelul!", "Woof! Dog!", "Ouaf ! Chien !", "¡Guau! ¡Perro!", "Wau! Hund!", "Bau, bau! Cane!"), SoundCue.ANIMAL_DOG),
        VocabItem("frog", PropVisualKind.ANIMAL_FROG, LearnGreen, LearnYellow, lt("Broscuța", "Frog", "Grenouille", "Rana", "Frosch", "Rana"), lt("Oac, oac! Broscuța!", "Ribbit! Frog!", "Croa ! Grenouille !", "¡Croac! ¡Rana!", "Quak! Frosch!", "Cra, cra! Rana!"), SoundCue.ANIMAL_FROG),
        VocabItem("duck", PropVisualKind.ANIMAL_DUCK, LearnYellow, LearnOrange, lt("Rățușca", "Duck", "Canard", "Pato", "Ente", "Anatra"), lt("Mac, mac! Rățușca!", "Quack! Duck!", "Coin ! Canard !", "¡Cuac! ¡Pato!", "Quak! Ente!", "Qua, qua! Anatra!"), SoundCue.ANIMAL_DUCK),
        VocabItem("owl", PropVisualKind.ANIMAL_OWL, LearnPurple, LearnYellow, lt("Bufnița", "Owl", "Hibou", "Búho", "Eule", "Gufo"), lt("Hu-hu! Bufnița!", "Whoo! Owl!", "Hou ! Hibou !", "¡Uh! ¡Búho!", "Hu-hu! Eule!", "Uhu! Gufo!"), SoundCue.ANIMAL_OWL),
        VocabItem("bee", PropVisualKind.ANIMAL_BEE, LearnYellow, LearnBrown, lt("Albina", "Bee", "Abeille", "Abeja", "Biene", "Ape"), lt("Bzzz! Albina!", "Bzzz! Bee!", "Bzzz ! Abeille !", "¡Bzzz! ¡Abeja!", "Bzzz! Biene!", "Bzzz! Ape!"), SoundCue.ANIMAL_BEE),
        VocabItem("bear", PropVisualKind.ANIMAL_BEAR, LearnBrown, LearnOrange, lt("Ursul", "Bear", "Ours", "Oso", "Bär", "Orso"), lt("Mor-mor! Ursul!", "Grrr! Bear!", "Grrr ! Ours !", "¡Grrr! ¡Oso!", "Brumm! Bär!", "Grrr! Orso!"), SoundCue.ANIMAL_BEAR),
        VocabItem("cow", PropVisualKind.ANIMAL_COW, LearnPink, LearnYellow, lt("Văcuța", "Cow", "Vache", "Vaca", "Kuh", "Mucca"), lt("Muuu! Văcuța!", "Mooo! Cow!", "Meuh ! Vache !", "¡Muuu! ¡Vaca!", "Muhhh! Kuh!", "Muuu! Mucca!"), SoundCue.ANIMAL_COW),
        VocabItem("sheep", PropVisualKind.ANIMAL_SHEEP, LearnTeal, LearnPink, lt("Oița", "Sheep", "Mouton", "Oveja", "Schaf", "Pecora"), lt("Beee! Oița!", "Baaa! Sheep!", "Bêê ! Mouton !", "¡Beee! ¡Oveja!", "Mähhh! Schaf!", "Beee! Pecora!"), SoundCue.ANIMAL_SHEEP),
        VocabItem("lion", PropVisualKind.ANIMAL_LION, LearnYellow, LearnOrange, lt("Leul", "Lion", "Lion", "León", "Löwe", "Leone"), lt("Roooar! Leul!", "Roaaar! Lion!", "Roar ! Lion !", "¡Roar! ¡León!", "Roaaar! Löwe!", "Roooar! Leone!"), SoundCue.ANIMAL_LION),
        VocabItem("elephant", PropVisualKind.ANIMAL_ELEPHANT, LearnBlue, LearnPink, lt("Elefantul", "Elephant", "Éléphant", "Elefante", "Elefant", "Elefante"), lt("Prrr! Elefantul!", "Toot! Elephant!", "Barr ! Éléphant !", "¡Prrr! ¡Elefante!", "Töröö! Elefant!", "Prrr! Elefante!"), SoundCue.ANIMAL_ELEPHANT),
        VocabItem("octopus", PropVisualKind.ANIMAL_OCTOPUS, LearnPurple, LearnPink, lt("Caracatița", "Octopus", "Pieuvre", "Pulpo", "Krake", "Polpo"), lt("Bloop! Caracatița!", "Bloop! Octopus!", "Plouf ! Pieuvre !", "¡Bloop! ¡Pulpo!", "Blubb! Krake!", "Bloop! Polpo!"), SoundCue.WATER_SPLASH),
        VocabItem("whale", PropVisualKind.ANIMAL_WHALE, LearnBlue, Color.White, lt("Balena", "Whale", "Baleine", "Ballena", "Wal", "Balena"), lt("Splash! Balena!", "Splash! Whale!", "Plouf ! Baleine !", "¡Splash! ¡Ballena!", "Platsch! Wal!", "Splash! Balena!"), SoundCue.WHALE_SONG)
    )

    val spaceItems = listOf(
        VocabItem("rocket", PropVisualKind.ROCKET, LearnRed, LearnYellow, lt("Racheta", "Rocket", "Fusée", "Cohete", "Rakete", "Razzo"), lt("Vuuuum! Racheta!", "Whoosh! Rocket!", "Vroum ! Fusée !", "¡Fiuuu! ¡Cohete!", "Wusch! Rakete!", "Vuuuum! Razzo!"), SoundCue.ROCKET_WHOOSH),
        VocabItem("planet", PropVisualKind.PLANET_SATURN, LearnOrange, LearnYellow, lt("Planeta", "Planet", "Planète", "Planeta", "Planet", "Pianeta"), lt("Planeta cu inele!", "Ringed planet!", "Planète !", "¡Planeta!", "Planet!", "Pianeta con anelli!"), SoundCue.CHIME),
        VocabItem("alien", PropVisualKind.ALIEN_FRIEND, LearnGreen, LearnYellow, lt("Extraterestrul", "Alien Buddy", "Petit Alien", "Alienígena", "Alien-Freund", "Alieno"), lt("Bip-bop! Salut!", "Beep-boop! Hi!", "Bip-bop !", "¡Bip-bop!", "Piep-piep!", "Bip-bop! Ciao!"), SoundCue.UFO_ZAP),
        VocabItem("ufo", PropVisualKind.UFO_SAUCER, LearnPurple, LearnTeal, lt("Farfuria OZN", "UFO", "Soucoupe", "OVNI", "Ufo", "UFO"), lt("Zzzap! Farfuria!", "Zzzap! UFO!", "Zzzap ! Soucoupe !", "¡Zzzap! ¡OVNI!", "Zzzap! Ufo!", "Zzzap! Disco volante!"), SoundCue.UFO_ZAP),
        VocabItem("comet", PropVisualKind.COMET, LearnYellow, LearnOrange, lt("Cometa", "Comet", "Comète", "Cometa", "Komet", "Cometa"), lt("Cometa rapidă!", "Zooming comet!", "Comète !", "¡Cometa!", "Komet!", "Cometa veloce!"), SoundCue.CHIME)
    )

    val dinoItems = listOf(
        VocabItem("trex", PropVisualKind.DINO_TREX, LearnGreen, LearnYellow, lt("T-Rex Vesel", "Happy T-Rex", "T-Rex Joyeux", "T-Rex Feliz", "Fröhlicher T-Rex", "T-Rex Felice"), lt("Raaawr! Dino!", "Raaawr! Dino!", "Graou ! Dino !", "¡Raaawr! ¡Dino!", "Raaawr! Dino!", "Raaawr! Dino!"), SoundCue.DINO_ROAR),
        VocabItem("longneck", PropVisualKind.DINO_LONGNECK, LearnTeal, LearnGreen, lt("Dino Gât-Lung", "Longneck Dino", "Diplodocus", "Cuello Largo", "Langhals-Dino", "Diplodoco"), lt("Munch! Frunze!", "Munch! Leaves!", "Miam ! Feuilles !", "¡Ñam! ¡Hojas!", "Mampf! Blätter!", "Gnam! Foglie!"), SoundCue.CRUNCH_BITE),
        VocabItem("egg", PropVisualKind.DINO_EGG, LearnYellow, LearnOrange, lt("Oul de Dino", "Dino Egg", "Œuf de Dino", "Huevo de Dino", "Dino-Ei", "Uovo Dino"), lt("Tic-tac! Ou magic!", "Tap-tap! Dino egg!", "Toc-toc ! Œuf !", "¡Toc-toc! ¡Huevo!", "Klopf-klopf! Dino-Ei!", "Tic-tac! Uovo magico!"), SoundCue.POP),
        VocabItem("volcano", PropVisualKind.VOLCANO_HAPPY, LearnBrown, LearnOrange, lt("Vulcanul", "Volcano", "Volcan", "Volcán", "Vulkan", "Vulcano"), lt("Bum! Vulcan vesel!", "Boom! Happy volcano!", "Boum ! Volcan !", "¡Bum! ¡Volcán!", "Bumm! Vulkan!", "Bum! Vulcano allegro!"), SoundCue.DRUM_BOOM),
        VocabItem("palm", PropVisualKind.PALM_TREE, LearnGreen, LearnBrown, lt("Palmierul", "Palm Tree", "Palmier", "Palmera", "Palme", "Palma"), lt("Palmier înalt!", "Tall palm tree!", "Grand palmier !", "¡Palmera alta!", "Hohe Palme!", "Palma alta!"), SoundCue.BOING)
    )

    val musicAndVehicles = listOf(
        VocabItem("drum", PropVisualKind.DRUM, LearnRed, LearnYellow, lt("Toba", "Drum", "Tambour", "Tambor", "Trommel", "Tamburo"), lt("Bum-bum! Toba!", "Boom-boom! Drum!", "Boum ! Tambour !", "¡Bum! ¡Tambor!", "Bumm! Trommel!", "Bum-bum! Tamburo!"), SoundCue.DRUM_BOOM),
        VocabItem("guitar", PropVisualKind.GUITAR, LearnOrange, LearnBrown, lt("Chitara", "Guitar", "Guitare", "Guitarra", "Gitarre", "Chitarra"), lt("Tring! Chitara!", "Strum! Guitar!", "Dring ! Guitare !", "¡Tring! ¡Guitarra!", "Kling! Gitarre!", "Tring! Chitarra!"), SoundCue.GUITAR_TWANG),
        VocabItem("xylophone", PropVisualKind.XYLOPHONE, LearnPurple, LearnPink, lt("Xilofonul", "Xylophone", "Xylophone", "Xilófono", "Xylophon", "Xilofono"), lt("Ding-dong! Xilofon!", "Ding-dong! Xylophone!", "Ding ! Xylophone !", "¡Ding! ¡Xilófono!", "Klingeling! Xylophon!", "Din-don! Xilofono!"), SoundCue.XYLOPHONE_SCALE),
        VocabItem("trumpet", PropVisualKind.TRUMPET, LearnYellow, LearnOrange, lt("Trompeta", "Trumpet", "Trompette", "Trompeta", "Trompete", "Tromba"), lt("Ta-daaa! Trompeta!", "Ta-daaa! Trumpet!", "Ta-da ! Trompette !", "¡Ta-da! ¡Trompeta!", "Täterätä! Trompete!", "Ta-daaa! Tromba!"), SoundCue.ANIMAL_ELEPHANT),
        VocabItem("train", PropVisualKind.TRAIN_CHOO, LearnBlue, LearnRed, lt("Trenulețul", "Choo-Choo Train", "Petit Train", "Tren", "Zug", "Trenino"), lt("Uuu-uuu! Trenul!", "Choo-choo! Train!", "Tchou-tchou ! Train !", "¡Chú-chú! ¡Tren!", "Tschu-tschu! Zug!", "Ciuf-ciuf! Trenino!"), SoundCue.TRAIN_CHOO),
        VocabItem("car", PropVisualKind.CAR_BEEP, LearnRed, LearnBlue, lt("Mașinuța", "Beep Car", "Voiture", "Coche", "Auto", "Macchinina"), lt("Bip-bip! Mașinuța!", "Beep-beep! Car!", "Bip-bip ! Voiture !", "¡Bip-bip! ¡Coche!", "Tut-tut! Auto!", "Bip-bip! Macchinina!"), SoundCue.CAR_HORN),
        VocabItem("boat", PropVisualKind.BOAT_SAIL, LearnTeal, Color.White, lt("Bărcuța", "Sailboat", "Bateau", "Barco", "Segelboot", "Barchetta"), lt("Vâslind pe valuri!", "Sailing on waves!", "Sur les vagues !", "¡Sobre las olas!", "Auf den Wellen!", "Sulle onde!"), SoundCue.WATER_SPLASH)
    )

    val bakeryTreats = listOf(
        VocabItem("cupcake", PropVisualKind.CUPCAKE, LearnPink, LearnYellow, lt("Brioșa", "Cupcake", "Cupcake", "Magdalena", "Cupcake", "Cupcake"), lt("Miam! Brioșă dulce!", "Yum! Sweet cupcake!", "Miam ! Cupcake !", "¡Ñam! ¡Magdalena!", "Lecker! Cupcake!", "Gnam! Dolce cupcake!"), SoundCue.CRUNCH_BITE),
        VocabItem("icecream", PropVisualKind.ICE_CREAM, LearnTeal, LearnPink, lt("Înghețata", "Ice Cream", "Glace", "Helado", "Eis", "Gelato"), lt("Înghețată răcoroasă!", "Cool ice cream!", "Glace fraîche !", "¡Helado rico!", "Kühles Eis!", "Gelato fresco!"), SoundCue.POP),
        VocabItem("donut", PropVisualKind.DONUT, LearnPink, LearnYellow, lt("Gogoașa", "Donut", "Beignet", "Rosquilla", "Donut", "Ciambella"), lt("Gogoașă cu bombonele!", "Sprinkle donut!", "Beignet sucré !", "¡Rosquilla dulce!", "Süßer Donut!", "Ciambella dolce!"), SoundCue.CRUNCH_BITE),
        VocabItem("cookie", PropVisualKind.COOKIE, LearnBrown, Color(0xFF4A2C1A), lt("Biscuitul", "Cookie", "Biscuit", "Galleta", "Keks", "Biscotto"), lt("Cronț-cronț! Biscuite!", "Crunch! Cookie!", "Croc ! Biscuit !", "¡Crac! ¡Galleta!", "Knusper! Keks!", "Croc! Biscotto!"), SoundCue.CRUNCH_BITE),
        VocabItem("pizza", PropVisualKind.PIZZA_SLICE, LearnYellow, LearnOrange, lt("Pizza", "Pizza Slice", "Part de Pizza", "Pizza", "Pizza", "Pizza"), lt("Felie caldă de pizza!", "Warm pizza slice!", "Bonne pizza !", "¡Rica pizza!", "Warme Pizza!", "Buona pizza!"), SoundCue.CRUNCH_BITE),
        VocabItem("apple", PropVisualKind.FRUIT_APPLE, LearnRed, LearnGreen, lt("Mărul", "Apple", "Pomme", "Manzana", "Apfel", "Mela"), lt("Cronț! Măr roșu!", "Crunch! Red apple!", "Croc ! Pomme !", "¡Crac! ¡Manzana!", "Knack! Apfel!", "Croc! Mela rossa!"), SoundCue.CRUNCH_BITE),
        VocabItem("banana", PropVisualKind.FRUIT_BANANA, LearnYellow, LearnOrange, lt("Banana", "Banana", "Banane", "Plátano", "Banane", "Banana"), lt("Banană dulce!", "Sweet banana!", "Banane douce !", "¡Plátano dulce!", "Süße Banane!", "Banana dolce!"), SoundCue.BOING),
        VocabItem("berry", PropVisualKind.FRUIT_BERRY, LearnBlue, LearnPurple, lt("Afinele", "Blueberries", "Myrtilles", "Arándanos", "Beeren", "Mirtilli"), lt("Afine zemoase!", "Juicy berries!", "Myrtilles !", "¡Arándanos!", "Saftige Beeren!", "Mirtilli succosi!"), SoundCue.POP)
    )

    val weatherAndSchool = listOf(
        VocabItem("rainbow", PropVisualKind.RAINBOW_ARC, LearnRed, LearnPurple, lt("Curcubeul", "Rainbow", "Arc-en-ciel", "Arcoíris", "Regenbogen", "Arcobaleno"), lt("Curcubeu magic!", "Magic rainbow!", "Arc-en-ciel !", "¡Arcoíris!", "Regenbogen!", "Arcobaleno magico!"), SoundCue.CHIME),
        VocabItem("raindrop", PropVisualKind.RAINDROP, LearnBlue, LearnTeal, lt("Picătura", "Raindrop", "Goutte", "Gota", "Regentropfen", "Goccia"), lt("Pic-pic! Ploaie!", "Drip-drop! Rain!", "Plouf ! Pluie !", "¡Plic-plac! ¡Lluvia!", "Plitsch! Regen!", "Plic-ploc! Pioggia!"), SoundCue.POP),
        VocabItem("snowflake", PropVisualKind.SNOWFLAKE, LearnTeal, Color.White, lt("Fulgul", "Snowflake", "Flocon", "Copo", "Schneeflocke", "Fiocco di neve"), lt("Fulg pufos de nea!", "Fluffy snowflake!", "Flocon de neige !", "¡Copo de nieve!", "Schneeflocke!", "Soffice fiocco!"), SoundCue.CHIME),
        VocabItem("umbrella", PropVisualKind.UMBRELLA, LearnRed, LearnYellow, lt("Umbrela", "Umbrella", "Parapluie", "Paraguas", "Regenschirm", "Ombrello"), lt("Umbrela ne ferește!", "Umbrella keeps us dry!", "Parapluie !", "¡Paraguas!", "Regenschirm!", "Ombrello colorato!"), SoundCue.BOING),
        VocabItem("backpack", PropVisualKind.BACKPACK, LearnBlue, LearnYellow, lt("Ghiozdanul", "Backpack", "Cartable", "Mochila", "Rucksack", "Zainetto"), lt("Gata de grădiniță!", "Kindergarten ready!", "Prêt pour l'école !", "¡Listo para clase!", "Bereit für Kita!", "Pronti per l'asilo!"), SoundCue.CHIME),
        VocabItem("crayon", PropVisualKind.CRAYON, LearnOrange, LearnYellow, lt("Creionul", "Crayon", "Crayon", "Lápiz de color", "Buntstift", "Pastello"), lt("Desenăm frumos!", "Let's draw!", "On dessine !", "¡A dibujar!", "Wir malen!", "Disegniamo!"), SoundCue.POP),
        VocabItem("sun", PropVisualKind.SUN_DAY, LearnYellow, LearnOrange, lt("Soarele", "Sun", "Soleil", "Sol", "Sonne", "Sole"), lt("Soarele strălucește!", "Bright sunshine!", "Soleil brillant !", "¡Sol brillante!", "Sonnenschein!", "Sole splendente!"), SoundCue.CHIME),
        VocabItem("moon", PropVisualKind.MOON_NIGHT, LearnPurple, LearnYellow, lt("Luna", "Moon", "Lune", "Luna", "Mond", "Luna"), lt("Noapte bună, lună!", "Goodnight, moon!", "Bonne nuit, lune !", "¡Buenas noches!", "Gute Nacht, Mond!", "Buonanotte, luna!"), SoundCue.BOING)
    )

    val meadowWorldItems = listOf(
        VocabItem("meadow_flower_red", PropVisualKind.FLOWER, LearnRed, LearnYellow, lt("Mac Roșu", "Red Poppy", "Coquelicot", "Amapola", "Mohnblume", "Papavero"), lt("Floare roșie!", "Red flower!", "Fleur rouge !", "¡Flor roja!", "Rote Blume!", "Fiore rosso!"), SoundCue.CHIME),
        VocabItem("meadow_ladybug", PropVisualKind.MEADOW_LADYBUG, LearnRed, LearnYellow, lt("Buburuza", "Ladybug", "Coccinelle", "Mariquita", "Marienkäfer", "Coccinella"), lt("Buburuză cu buline!", "Spotted ladybug!", "Jolie coccinelle !", "¡Linda mariquita!", "Süßer Käfer!", "Simpatica coccinella!"), SoundCue.BIRD_CHIRP),
        VocabItem("meadow_sunflower", PropVisualKind.MEADOW_SUNFLOWER, LearnYellow, LearnBrown, lt("Floarea-Soarelui", "Sunflower", "Tournesol", "Girasol", "Sonnenblume", "Girasole"), lt("Floare mare spre soare!", "Sunny sunflower!", "Beau tournesol !", "¡Girasol brillante!", "Gelbe Sonnenblume!", "Bellissimo girasole!"), SoundCue.CHIME),
        VocabItem("meadow_windmill", PropVisualKind.MEADOW_WINDMILL, LearnTeal, LearnOrange, lt("Moara de Vânt", "Windmill", "Moulin", "Molino", "Windmühle", "Mulino a Vento"), lt("Vââj! Se învârte moara!", "Whoosh! Spinning windmill!", "Le moulin tourne !", "¡Gira el molino!", "Die Mühle dreht sich!", "Gira il mulino!"), SoundCue.WIND_WHOOSH),
        VocabItem("meadow_butterfly_pink", PropVisualKind.BUTTERFLY, LearnPink, LearnYellow, lt("Fluture Roz", "Pink Butterfly", "Papillon Rose", "Mariposa Rosa", "Rosa Falter", "Farfalla Rosa"), lt("Fluture vesel!", "Happy butterfly!", "Joli papillon !", "¡Linda mariposa!", "Bunter Falter!", "Farfalla allegra!"), SoundCue.BIRD_CHIRP),
        VocabItem("meadow_paint", PropVisualKind.PAINT_SPLASH, LearnPurple, LearnPink, lt("Strop de Culoare", "Paint Splash", "Tache Couleur", "Gota de Color", "Farbklecks", "Schizzo Colore"), lt("Culoare vie!", "Bright paint!", "Belle couleur !", "¡Color vivo!", "Bunte Farbe!", "Colore vivo!"), SoundCue.POP),
        VocabItem("meadow_balloon", PropVisualKind.BALLOON, LearnGreen, LearnYellow, lt("Balon Curcubeu", "Color Balloon", "Ballon", "Globo", "Ballon", "Palloncino"), lt("Plutește sus!", "Float up!", "Monte haut !", "¡Sube alto!", "Steig hoch!", "Vola su!"), SoundCue.BOING),
        VocabItem("meadow_rainbow", PropVisualKind.RAINBOW_ARC, LearnRed, LearnPurple, lt("Curcubeul", "Rainbow", "Arc-en-ciel", "Arcoíris", "Regenbogen", "Arcobaleno"), lt("Curcubeu magic!", "Magic rainbow!", "Arc-en-ciel !", "¡Arcoíris!", "Regenbogen!", "Arcobaleno magico!"), SoundCue.XYLOPHONE_SCALE),
        VocabItem("meadow_crayon", PropVisualKind.CRAYON, LearnOrange, LearnYellow, lt("Creionul Colorat", "Color Crayon", "Crayon", "Lápiz de color", "Buntstift", "Pastello"), lt("Desenăm flori!", "Let's draw!", "On dessine !", "¡A dibujar!", "Wir malen!", "Disegniamo!"), SoundCue.POP),
        VocabItem("meadow_flower_blue", PropVisualKind.FLOWER, LearnBlue, LearnTeal, lt("Clopoțel Albastru", "Bluebell", "Jacinthe", "Campanilla", "Glockenblume", "Campanula"), lt("Clopoțel albastru!", "Bluebell flower!", "Fleur bleue !", "¡Flor azul!", "Blaue Blume!", "Fiore blu!"), SoundCue.ICE_TINKLE)
    )

    val coralWorldItems = shapes + listOf(
        animals.first { it.id == "octopus" },
        animals.first { it.id == "whale" },
        VocabItem("sea_fish", PropVisualKind.SEA_FISH, LearnOrange, LearnYellow, lt("Peștișorul", "Clownfish", "Poisson", "Pez", "Fisch", "Pesciolino"), lt("Blub-blub! Peștișor!", "Blub! Little fish!", "Plouf ! Poisson !", "¡Glup! ¡Pecito!", "Blubb! Fischlein!", "Blub! Pesciolino!"), SoundCue.WATER_SPLASH),
        VocabItem("sea_shell", PropVisualKind.SEA_SHELL, LearnPink, LearnYellow, lt("Scoica", "Sea Shell", "Coquillage", "Concha", "Muschel", "Conchiglia"), lt("Scoică strălucitoare!", "Shiny sea shell!", "Joli coquillage !", "¡Concha brillante!", "Glänzende Muschel!", "Conchiglia brillante!"), SoundCue.CHIME),
        musicAndVehicles.first { it.id == "boat" },
        VocabItem("sea_bubbles", PropVisualKind.BUBBLE_GROUP, LearnBlue, LearnTeal, lt("Bulele Mării", "Sea Bubbles", "Bulles", "Burbujas", "Blasen", "Bolle"), lt("Poc-poc! Bule!", "Pop! Sea bubbles!", "Plop ! Bulles !", "¡Pop! ¡Burbujas!", "Plopp! Blasen!", "Pop! Bolle!"), SoundCue.WATER_SPLASH),
        VocabItem("coral_branch", PropVisualKind.CORAL_BRANCH, LearnRed, LearnPink, lt("Coralul Roz", "Coral Reef", "Corail Rose", "Coral Rosa", "Korallenast", "Corallo Rosa"), lt("Coral colorat din adâncuri!", "Bright ocean coral!", "Joli corail !", "¡Lindo coral!", "Bunte Koralle!", "Bellissimo corallo!"), SoundCue.CHIME),
        VocabItem("sea_seahorse", PropVisualKind.SEA_SEAHORSE, LearnYellow, LearnOrange, lt("Căluțul de Mare", "Seahorse", "Hippocampe", "Caballito de Mar", "Seepferdchen", "Cavalluccio"), lt("Țup-țup! Căluț de mare!", "Hop! Cute seahorse!", "Hippocampe joyeux !", "¡Lindo caballito!", "Süßes Seepferdchen!", "Simpatico cavalluccio!"), SoundCue.BOING),
        VocabItem("sea_starfish", PropVisualKind.SEA_STARFISH, LearnOrange, LearnRed, lt("Steaua de Mare", "Starfish", "Étoile de Mer", "Estrella de Mar", "Seestern", "Stella Marina"), lt("Stea de mare zâmbitoare!", "Smiling starfish!", "Étoile de mer !", "¡Estrella feliz!", "Fröhlicher Seestern!", "Stella marina felice!"), SoundCue.CHIME)
    )

    val forestWorldItems = animals.filter {
        it.id !in setOf("octopus", "whale", "cow", "sheep")
    } + listOf(
        VocabItem("forest_mushroom", PropVisualKind.FOREST_MUSHROOM, LearnRed, Color.White, lt("Ciupercuța", "Mushroom", "Champignon", "Seta", "Pilz", "Fungo"), lt("Ciupercuță cu buline!", "Spotted mushroom!", "Joli champignon !", "¡Seta con lunares!", "Fliegenpilz!", "Fungo a pois!"), SoundCue.POP),
        VocabItem("forest_acorn", PropVisualKind.FOREST_ACORN, LearnBrown, LearnOrange, lt("Ghinda", "Acorn", "Gland", "Bellota", "Eichel", "Ghianda"), lt("Ghindă crocantă!", "Crunchy acorn!", "Gland croquant !", "¡Bellota rica!", "Knackige Eichel!", "Ghianda croccante!"), SoundCue.CRUNCH_BITE),
        VocabItem("forest_fox", PropVisualKind.FOREST_FOX, LearnOrange, LearnRed, lt("Vulpița", "Little Fox", "Renard", "Zorrito", "Fuchs", "Volpacchiotto"), lt("Vulpița roșcată!", "Clever red fox!", "Petit renard !", "¡Lindo zorrito!", "Schlauer Fuchs!", "Furbo volpacchiotto!"), SoundCue.WOLF_HOWL),
        VocabItem("forest_squirrel", PropVisualKind.FOREST_SQUIRREL, LearnBrown, LearnOrange, lt("Veverița", "Squirrel", "Écureuil", "Ardilla", "Eichhörnchen", "Scoiattolo"), lt("Ronț-ronț! Veverița!", "Nibbling squirrel!", "Vif écureuil !", "¡Ágil ardilla!", "Flinkes Hörnchen!", "Scoiattolo veloce!"), SoundCue.CRUNCH_BITE),
        VocabItem("forest_pinecone", PropVisualKind.FOREST_PINECONE, LearnBrown, LearnGreen, lt("Conul de Brad", "Pinecone", "Pomme de Pin", "Piña de Pino", "Tannenzapfen", "Pigna"), lt("Con parfumat de brad!", "Woodland pinecone!", "Jolie pomme de pin !", "¡Piña del bosque!", "Waldzapfen!", "Pigna profumata!"), SoundCue.POP),
        VocabItem("forest_hedgehog", PropVisualKind.FOREST_HEDGEHOG, LearnBrown, LearnYellow, lt("Ariciul", "Hedgehog", "Hérisson", "Erizo", "Igel", "Riccio"), lt("Arici țepos și simpatic!", "Cute little hedgehog!", "Petit hérisson !", "¡Tierno erizo!", "Süßer Igel!", "Dolce riccetto!"), SoundCue.BIRD_CHIRP)
    )

    val cloudWorldItems = listOf(
        VocabItem("cloud_big", PropVisualKind.CLOUD_BIG, LearnBlue, Color.White, lt("Nor Mare", "Big Cloud", "Gros Nuage", "Nube Grande", "Große Wolke", "Nuvola Grande"), lt("Nor mare și pufos!", "Big fluffy cloud!", "Gros nuage doux !", "¡Nube grande!", "Große Wolke!", "Nuvola grande!"), SoundCue.WIND_WHOOSH),
        VocabItem("cloud_small", PropVisualKind.CLOUD_SMALL, LearnTeal, Color.White, lt("Nor Mic", "Small Cloud", "Petit Nuage", "Nube Pequeña", "Kleine Wolke", "Nuvola Piccola"), lt("Nor micuț!", "Tiny cute cloud!", "Petit nuage !", "¡Nube pequeña!", "Kleine Wolke!", "Nuvola piccola!"), SoundCue.POP),
        VocabItem("sky_hot_air", PropVisualKind.SKY_HOT_AIR_BALLOON, LearnRed, LearnYellow, lt("Balon cu Aer Cald", "Hot Air Balloon", "Montgolfière", "Globo Aerostático", "Heißluftballon", "Mongolfiera"), lt("Zburăm printre nori!", "Floating in the sky!", "En montgolfière !", "¡Volando alto!", "Hoch im Himmel!", "In mongolfiera!"), SoundCue.WIND_WHOOSH),
        VocabItem("sky_lightning", PropVisualKind.SKY_LIGHTNING_SMILE, LearnYellow, LearnOrange, lt("Fulger Vesel", "Sparky Bolt", "Éclair Joyeux", "Rayo Feliz", "Lustiger Blitz", "Fulmine Allegro"), lt("Zing! Fulger prietenos!", "Zing! Friendly spark!", "Zing ! Bel éclair !", "¡Zing! ¡Rayo amigo!", "Zack! Lieber Blitz!", "Zing! Fulmine amico!"), SoundCue.UFO_ZAP),
        VocabItem("sky_kite", PropVisualKind.SKY_KITE, LearnPink, LearnBlue, lt("Zmeul Colorat", "Flying Kite", "Cerf-Volant", "Cometa de Papel", "Flugdrachen", "Aquilone"), lt("Zmeul dansează în vânt!", "Kite dancing in wind!", "Cerf-volant !", "¡Vuela la cometa!", "Der Drachen fliegt!", "Vola l'aquilone!"), SoundCue.WIND_WHOOSH),
        VocabItem("sky_sun", PropVisualKind.SUN_DAY, LearnYellow, LearnOrange, lt("Soarele", "Sun", "Soleil", "Sol", "Sonne", "Sole"), lt("Soarele strălucește!", "Bright sunshine!", "Soleil brillant !", "¡Sol brillante!", "Sonnenschein!", "Sole splendente!"), SoundCue.CHIME),
        VocabItem("sky_moon", PropVisualKind.MOON_NIGHT, LearnPurple, LearnYellow, lt("Luna", "Moon", "Lune", "Luna", "Mond", "Luna"), lt("Noapte bună, lună!", "Goodnight, moon!", "Bonne nuit, lune !", "¡Buenas noches!", "Gute Nacht, Mond!", "Buonanotte, luna!"), SoundCue.BOING),
        VocabItem("sky_raindrop", PropVisualKind.RAINDROP, LearnBlue, LearnTeal, lt("Picătura", "Raindrop", "Goutte", "Gota", "Regentropfen", "Goccia"), lt("Pic-pic! Ploaie!", "Drip-drop! Rain!", "Plouf ! Pluie !", "¡Plic-plac! ¡Lluvia!", "Plitsch! Regen!", "Plic-ploc! Pioggia!"), SoundCue.WATER_SPLASH),
        VocabItem("sky_snowflake", PropVisualKind.SNOWFLAKE, LearnTeal, Color.White, lt("Fulgul", "Snowflake", "Flocon", "Copo", "Schneeflocke", "Fiocco di neve"), lt("Fulg pufos de nea!", "Fluffy snowflake!", "Flocon de neige !", "¡Copo de nieve!", "Schneeflocke!", "Soffice fiocco!"), SoundCue.ICE_TINKLE),
        VocabItem("sky_umbrella", PropVisualKind.UMBRELLA, LearnRed, LearnYellow, lt("Umbrela", "Umbrella", "Parapluie", "Paraguas", "Regenschirm", "Ombrello"), lt("Umbrela colorată!", "Colorful umbrella!", "Joli parapluie !", "¡Paraguas alegre!", "Bunter Schirm!", "Ombrello colorato!"), SoundCue.BOING),
        VocabItem("sky_happy", PropVisualKind.MOOD_HAPPY, LearnYellow, LearnOrange, lt("Vesel", "Happy", "Joyeux", "Feliz", "Fröhlich", "Felice"), lt("Zâmbet vesel!", "Big happy smile!", "Sourire joyeux !", "¡Sonrisa feliz!", "Fröhliches Lachen!", "Sorriso felice!"), SoundCue.CHIME),
        VocabItem("sky_sleepy", PropVisualKind.MOOD_SLEEPY, LearnPurple, LearnBlue, lt("Somnoros", "Sleepy", "Endormi", "Dormido", "Müde", "Assonnato"), lt("Somn ușor!", "Sleepyhead!", "Fais dodo !", "¡A dormir!", "Schlaf schön!", "Buon riposo!"), SoundCue.BOING),
        VocabItem("sky_brush", PropVisualKind.ROUTINE_TOOTHBRUSH, LearnTeal, LearnBlue, lt("Periuța", "Toothbrush", "Brosse à dents", "Cepillo", "Zahnbürste", "Spazzolino"), lt("Dinți curați!", "Sparkly teeth!", "Dents propres !", "¡Dientes limpios!", "Saubere Zähne!", "Denti puliti!"), SoundCue.POP),
        VocabItem("sky_soap", PropVisualKind.ROUTINE_SOAP, LearnPink, LearnBlue, lt("Săpunul", "Soap", "Savon", "Jabón", "Seife", "Sapone"), lt("Mâini curate!", "Clean hands!", "Mains propres !", "¡Manos limpias!", "Saubere Hände!", "Mani pulite!"), SoundCue.WATER_SPLASH),
        VocabItem("sky_book", PropVisualKind.ROUTINE_BOOK, LearnOrange, LearnYellow, lt("Cartea", "Storybook", "Livre", "Libro", "Buch", "Libro"), lt("Citim povești!", "Story time!", "L'heure du conte !", "¡Hora del cuento!", "Vorlesezeit!", "Ora delle fiabe!"), SoundCue.CHIME),
        VocabItem("sky_backpack", PropVisualKind.BACKPACK, LearnBlue, LearnYellow, lt("Ghiozdanul", "Backpack", "Cartable", "Mochila", "Rucksack", "Zainetto"), lt("Gata de grădiniță!", "Kindergarten ready!", "Prêt pour l'école !", "¡Listo para clase!", "Bereit für Kita!", "Pronti per l'asilo!"), SoundCue.CHIME)
    )

    val galaxyWorldItems = spaceItems + listOf(
        VocabItem("astro_helmet", PropVisualKind.ASTRONAUT_HELMET, LearnBlue, Color.White, lt("Casca de Astronaut", "Space Helmet", "Casque Spatial", "Casco Espacial", "Raumhelm", "Casco Spaziale"), lt("Gata de zbor cosmic!", "Ready for space!", "En route vers l'espace !", "¡Listo para el espacio!", "Bereit fürs All!", "Pronti per lo spazio!"), SoundCue.POP),
        VocabItem("space_telescope", PropVisualKind.SPACE_TELESCOPE, LearnPurple, LearnYellow, lt("Telescopul", "Telescope", "Télescope", "Telescopio", "Teleskop", "Telescopio"), lt("Privim stelele îndepărtate!", "Stargazing!", "On regarde les étoiles !", "¡Miramos estrellas!", "Sterne schauen!", "Guardiamo le stelle!"), SoundCue.ICE_TINKLE),
        VocabItem("space_rover", PropVisualKind.SPACE_MOON_ROVER, LearnOrange, LearnYellow, lt("Roverul Lunar", "Moon Rover", "Rover Lunaire", "Rover Lunar", "Mond-Rover", "Rover Lunare"), lt("Huruit pe Lună!", "Zoom on the moon!", "En route sur la lune !", "¡En la luna!", "Auf dem Mond!", "Sulla luna!"), SoundCue.CAR_HORN),
        VocabItem("space_satellite", PropVisualKind.SPACE_SATELLITE, LearnTeal, LearnBlue, lt("Satelitul", "Satellite", "Satellite", "Satélite", "Satellit", "Satellite"), lt("Bip-bip din orbită!", "Orbit signal!", "Signal spatial !", "¡Señal espacial!", "Weltraum-Signal!", "Segnale orbitale!"), SoundCue.UFO_ZAP),
        VocabItem("space_constellation", PropVisualKind.SPACE_CONSTELLATION, LearnYellow, LearnPurple, lt("Constelația", "Constellation", "Constellation", "Constelación", "Sternbild", "Costellazione"), lt("Stele unite pe cer!", "Glowing stars!", "Belles étoiles !", "¡Estrellas unidas!", "Sternenbild!", "Stelle unite!"), SoundCue.XYLOPHONE_SCALE)
    )

    val dinoWorldItems = dinoItems + listOf(
        VocabItem("dino_footprint", PropVisualKind.DINO_FOOTPRINT, LearnBrown, LearnOrange, lt("Urma de Dino", "Dino Footprint", "Empreinte Dino", "Huella Dino", "Dino-Spur", "Orma Dino"), lt("Trop-trop! Urmă mare!", "Stomp! Giant footprint!", "Patatras ! Empreinte !", "¡Pum! ¡Gran huella!", "Stampf! Riesen-Spur!", "Tonf! Grande orma!"), SoundCue.DRUM_BOOM),
        VocabItem("dino_amber", PropVisualKind.DINO_AMBER, LearnOrange, LearnYellow, lt("Chihlimbarul", "Golden Amber", "Ambre Doré", "Ámbar Dorado", "Bernstein", "Ambra Dorata"), lt("Piatră magică strălucitoare!", "Glowing amber gem!", "Ambre brillant !", "¡Ámbar brillante!", "Leuchtender Bernstein!", "Ambra luminosa!"), SoundCue.ICE_TINKLE),
        VocabItem("dino_triceratops", PropVisualKind.DINO_TRICERATOPS, LearnBlue, LearnYellow, lt("Triceratops", "Triceratops", "Tricératops", "Triceratops", "Triceratops", "Triceratopo"), lt("Dino cu trei cornițe!", "Three-horned dino!", "Dino à 3 cornes !", "¡Dino con 3 cuernos!", "Dreihorn-Dino!", "Dino con 3 corna!"), SoundCue.DINO_ROAR),
        VocabItem("dino_pterodactyl", PropVisualKind.DINO_PTERODACTYL, LearnPurple, LearnPink, lt("Pterodactil", "Sky Dino", "Ptérodactyle", "Pterodáctilo", "Flugsaurier", "Pterodattilo"), lt("Zboară deasupra junglei!", "Soaring sky dino!", "Dino volant !", "¡Dino volador!", "Fliegender Dino!", "Dino volante!"), SoundCue.WIND_WHOOSH),
        VocabItem("dino_fern", PropVisualKind.DINO_FERN, LearnGreen, LearnTeal, lt("Feriga Preistorică", "Jungle Fern", "Fougère", "Helecho", "Urwald-Farn", "Felce"), lt("Frunze verzi din junglă!", "Lush dino fern!", "Belle fougère !", "¡Helecho verde!", "Grüner Farn!", "Felce verde!"), SoundCue.CRUNCH_BITE)
    )

    val musicWorldItems = musicAndVehicles.filter { it.id != "boat" } + listOf(
        VocabItem("music_note", PropVisualKind.MUSIC_NOTE, LearnPurple, LearnPink, lt("Nota Muzicală", "Music Note", "Note de Musique", "Nota Musical", "Musiknote", "Nota Musicale"), lt("La-la-la! Notă veselă!", "La-la! Happy note!", "La-la ! Note joyeuse !", "¡La-la! ¡Nota feliz!", "La-la! Musiknote!", "La-la! Nota allegra!"), SoundCue.XYLOPHONE_SCALE),
        VocabItem("music_piano", PropVisualKind.MUSIC_PIANO, LearnBlue, LearnTeal, lt("Pianul", "Piano", "Piano", "Piano", "Klavier", "Pianoforte"), lt("Clape magice de pian!", "Magic piano keys!", "Joli piano !", "¡Lindo piano!", "Tolles Klavier!", "Bel pianoforte!"), SoundCue.XYLOPHONE_SCALE),
        VocabItem("music_maracas", PropVisualKind.MUSIC_MARACAS, LearnOrange, LearnYellow, lt("Maracas", "Maracas", "Maracas", "Maracas", "Rasseln", "Maracas"), lt("Chic-chac! Dansăm!", "Shake, shake!", "Tchic-tchac !", "¡Suena el ritmo!", "Schüttel-Spaß!", "Cik-ciak! Balliamo!"), SoundCue.GUITAR_TWANG),
        VocabItem("music_bell", PropVisualKind.MUSIC_BELL, LearnYellow, LearnOrange, lt("Clopoțelul", "Golden Bell", "Clochette", "Campanita", "Glocke", "Campanella"), lt("Ding-aling! Clopoțel!", "Ding-aling! Bell!", "Ding-ding ! Cloche !", "¡Tin-tin! ¡Campana!", "Klingeling! Glocke!", "Din-don! Campanella!"), SoundCue.ICE_TINKLE)
    )

    val bakeryWorldItems = bakeryTreats + listOf(
        VocabItem("birthday_cake", PropVisualKind.BIRTHDAY_CAKE, LearnPink, LearnYellow, lt("Tortul Festiv", "Party Cake", "Gâteau de Fête", "Tarta de Fiesta", "Geburtstagstorte", "Torta di Festa"), lt("La mulți ani! Tort delicios!", "Yum! Party cake!", "Miam ! Gâteau de fête !", "¡Ñam! ¡Rica tarta!", "Lecker! Festtorte!", "Gnam! Torta di festa!"), SoundCue.XYLOPHONE_SCALE),
        VocabItem("lollipop", PropVisualKind.LOLLIPOP, LearnRed, LearnPink, lt("Acadeaua", "Lollipop", "Sucette", "Piruleta", "Lutscher", "Lecca-lecca"), lt("Acadea dulce în spirală!", "Swirly sweet lollipop!", "Sucette colorée !", "¡Piruleta dulce!", "Bunter Lutscher!", "Dolce lecca-lecca!"), SoundCue.ICE_TINKLE),
        VocabItem("bakery_pretzel", PropVisualKind.BAKERY_PRETZEL, LearnBrown, LearnYellow, lt("Covrigul Cald", "Warm Pretzel", "Bretzel", "Pretzel", "Brezel", "Brezel"), lt("Covrig cald și crocant!", "Crispy warm pretzel!", "Bon bretzel !", "¡Rico pretzel!", "Knusprige Brezel!", "Caldo brezel!"), SoundCue.CRUNCH_BITE),
        VocabItem("bakery_croissant", PropVisualKind.BAKERY_CROISSANT, LearnOrange, LearnYellow, lt("Cornulețul", "Croissant", "Croissant", "Croissant", "Hörnchen", "Cornetto"), lt("Cornuleț pufos cu unt!", "Flaky butter croissant!", "Bon croissant !", "¡Rico croissant!", "Leckeres Hörnchen!", "Soffice cornetto!"), SoundCue.CRUNCH_BITE),
        VocabItem("bakery_waffle", PropVisualKind.BAKERY_WAFFLE, LearnYellow, LearnOrange, lt("Gofra Aurie", "Golden Waffle", "Gaufre Dorée", "Gofre Dorado", "Goldwaffel", "Waffle Dorato"), lt("Gofră caldă cu miere!", "Sweet golden waffle!", "Bonne gaufre !", "¡Rico gofre!", "Süße Waffel!", "Dolce waffle!"), SoundCue.POP)
    )

    val farmWorldItems = listOf(
        animals.first { it.id == "cow" },
        animals.first { it.id == "sheep" },
        VocabItem("farm_barn", PropVisualKind.FARM_BARN, LearnRed, LearnBrown, lt("Hambarul Roșu", "Red Barn", "Grange Rouge", "Granero Rojo", "Rote Scheune", "Fienile Rosso"), lt("Bine ai venit la hambar!", "Welcome to the barn!", "Bienvenue à la grange !", "¡Bienvenido al granero!", "Willkommen in der Scheune!", "Benvenuto al fienile!"), SoundCue.DRUM_BOOM),
        VocabItem("farm_tractor", PropVisualKind.FARM_TRACTOR, LearnGreen, LearnYellow, lt("Tractorul", "Tractor", "Tracteur", "Tractor", "Traktor", "Trattore"), lt("Puf-puf! Tractorul harnic!", "Chug-chug! Farm tractor!", "Teuf-teuf ! Tracteur !", "¡Puf-puf! ¡Tractor!", "Tuck-tuck! Traktor!", "Puf-puf! Trattore!"), SoundCue.TRACTOR_CHUG),
        VocabItem("farm_rooster", PropVisualKind.FARM_ROOSTER, LearnOrange, LearnRed, lt("Cocoșul", "Rooster", "Coq", "Gallo", "Hahn", "Gallo"), lt("Cucurigu! Bună dimineața!", "Cock-a-doodle-doo!", "Cocorico ! Bonjour !", "¡Quiquiriquí!", "Kikeriki! Guten Morgen!", "Chicchirichì! Buongiorno!"), SoundCue.ANIMAL_ROOSTER),
        VocabItem("farm_pig", PropVisualKind.FARM_PIG, LearnPink, LearnRed, lt("Purcelușul", "Piglet", "Cochon", "Cerdito", "Ferkel", "Maialino"), lt("Groh-groh! Purceluș vesel!", "Oink-oink! Happy piglet!", "Groin-groin ! Cochon !", "¡Oinc-oinc! ¡Cerdito!", "Grunz! Lustiges Ferkel!", "Oink-oink! Maialino!"), SoundCue.ANIMAL_PIG),
        VocabItem("farm_carrot", PropVisualKind.FARM_CARROT, LearnOrange, LearnGreen, lt("Morcovul", "Carrot", "Carotte", "Zanahoria", "Karotte", "Carota"), lt("Cronț! Morcov proaspăt!", "Crunch! Fresh carrot!", "Croc ! Carotte !", "¡Crac! ¡Zanahoria!", "Knack! Frische Karotte!", "Croc! Carota fresca!"), SoundCue.CRUNCH_BITE),
        VocabItem("farm_corn", PropVisualKind.FARM_CORN, LearnYellow, LearnGreen, lt("Porumbul", "Golden Corn", "Maïs Doré", "Maíz Dorado", "Maiskolben", "Mais Dorato"), lt("Știulete auriu de porumb!", "Sweet golden corn!", "Beau maïs doré !", "¡Maíz dorado!", "Goldener Mais!", "Mais dorato!"), SoundCue.POP),
        VocabItem("farm_milk", PropVisualKind.FARM_MILK_JUG, LearnBlue, LearnTeal, lt("Ulciorul cu Lapte", "Milk Jug", "Pichet de Lait", "Jarra de Leche", "Milchkanne", "Brocca di Latte"), lt("Lapte cald de la fermă!", "Fresh farm milk!", "Bon lait de ferme !", "¡Leche fresca!", "Frische Milch!", "Latte fresco!"), SoundCue.WATER_SPLASH),
        VocabItem("farm_hay", PropVisualKind.FARM_HAY, LearnYellow, LearnBrown, lt("Balotul de Fân", "Hay Bale", "Botte de Foin", "Fardo de Heno", "Heuballen", "Balla di Fieno"), lt("Fân moale și auriu!", "Soft golden hay!", "Foin tout doux !", "¡Heno suave!", "Weiches Heu!", "Fieno morbido!"), SoundCue.WIND_WHOOSH),
        VocabItem("farm_chick", PropVisualKind.FARM_CHICK, LearnYellow, LearnOrange, lt("Puișorul", "Little Chick", "Poussin", "Pollito", "Küken", "Pulcino"), lt("Piu-piu! Puișor pufos!", "Cheep-cheep! Fluffy chick!", "Piou-piou ! Poussin !", "¡Pío-pío! ¡Pollito!", "Piep-piep! Küken!", "Pio-pio! Pulcino!"), SoundCue.BIRD_CHIRP)
    )

    val arcticWorldItems = listOf(
        VocabItem("arctic_penguin", PropVisualKind.ARCTIC_PENGUIN, LearnBlue, LearnOrange, lt("Pinguinul", "Penguin", "Pingouin", "Pingüino", "Pinguin", "Pinguino"), lt("Pip-pip! Pinguinul dansează!", "Chirp! Happy penguin!", "Pingouin joyeux !", "¡Pingüino alegre!", "Lustiger Pinguin!", "Pinguino allegro!"), SoundCue.PENGUIN_CHIRP),
        VocabItem("arctic_polar_bear", PropVisualKind.ARCTIC_POLAR_BEAR, LearnTeal, LearnBlue, lt("Ursul Polar", "Polar Bear", "Ours Polaire", "Oso Polar", "Eisbär", "Orso Polare"), lt("Brum-brum pe gheață!", "Cuddly polar bear!", "Gentil ours polaire !", "¡Oso polar suave!", "Lieber Eisbär!", "Tenero orso polare!"), SoundCue.ANIMAL_BEAR),
        VocabItem("arctic_igloo", PropVisualKind.ARCTIC_IGLOO, LearnBlue, LearnTeal, lt("Igloo-ul", "Snow Igloo", "Igloo", "Iglú", "Iglu", "Igloo"), lt("Căsuță caldă din zăpadă!", "Cozy snow igloo!", "Joli igloo !", "¡Iglú acogedor!", "Gemütliches Iglu!", "Caldo igloo!"), SoundCue.ICE_TINKLE),
        VocabItem("arctic_narwhal", PropVisualKind.ARCTIC_NARWHAL, LearnPurple, LearnYellow, lt("Narvalul", "Narwhal", "Narval", "Narval", "Narwal", "Narvalo"), lt("Unicornul mărilor reci!", "Ocean unicorn!", "Licorne des mers !", "¡Unicornio del mar!", "Meeres-Einhorn!", "Unicorno del mare!"), SoundCue.WHALE_SONG),
        VocabItem("arctic_sled", PropVisualKind.ARCTIC_SLED, LearnBrown, LearnRed, lt("Sania", "Snow Sled", "Traîneau", "Trineo", "Schlitten", "Slitta"), lt("Vââj pe derdeluș!", "Wheee! Fast sled!", "Youpi ! Traîneau !", "¡Fiuuu! ¡Trineo!", "Hui! Schneller Schlitten!", "Viii! Slitta veloce!"), SoundCue.WIND_WHOOSH),
        VocabItem("arctic_seal", PropVisualKind.ARCTIC_SEAL, LearnTeal, Color.White, lt("Foca", "Baby Seal", "Phoque", "Foca", "Robbe", "Foca"), lt("Arf-arf! Focă jucăușă!", "Splash! Playful seal!", "Petit phoque !", "¡Foca juguetona!", "Kleine Robbe!", "Foca giocherellona!"), SoundCue.WATER_SPLASH),
        VocabItem("arctic_aurora", PropVisualKind.ARCTIC_AURORA, LearnGreen, LearnPurple, lt("Aurora Boreală", "Aurora Lights", "Aurore Boréale", "Aurora Boreal", "Polarlicht", "Aurora Boreale"), lt("Lumini dansatoare pe cer!", "Dancing sky lights!", "Lumières du nord !", "¡Luces del norte!", "Tanzende Polarlichter!", "Luci danzanti!"), SoundCue.XYLOPHONE_SCALE),
        VocabItem("arctic_pine", PropVisualKind.ARCTIC_PINE_SNOWY, LearnGreen, Color.White, lt("Bradul Înzăpezit", "Snowy Pine", "Sapin Enneigé", "Pino Nevado", "Schneetanne", "Abete Innevato"), lt("Brad cu căciulă de nea!", "Frosty evergreen!", "Beau sapin blanc !", "¡Pino con nieve!", "Verschneite Tanne!", "Abete innevato!"), SoundCue.WIND_WHOOSH),
        VocabItem("arctic_icicle", PropVisualKind.ARCTIC_ICICLE, LearnBlue, Color.White, lt("Țurțurul de Gheață", "Ice Crystal", "Glaçon", "Carámbano", "Eiszapfen", "Ghiacciolo"), lt("Clin-clin! Cristal de gheață!", "Tinkle! Sparkling ice!", "Cristal de glace !", "¡Cristal de hielo!", "Eiskristall!", "Cristallo di ghiaccio!"), SoundCue.ICE_TINKLE)
    )

    fun itemsForWorld(worldId: com.example.model.StoryWorldId): List<VocabItem> = when (worldId) {
        com.example.model.StoryWorldId.RAINBOW_MEADOW -> meadowWorldItems
        com.example.model.StoryWorldId.CORAL_LAGOON -> coralWorldItems
        com.example.model.StoryWorldId.ENCHANTED_FOREST -> forestWorldItems
        com.example.model.StoryWorldId.CLOUD_KINGDOM -> cloudWorldItems
        com.example.model.StoryWorldId.STAR_GALAXY -> galaxyWorldItems
        com.example.model.StoryWorldId.DINO_VALLEY -> dinoWorldItems
        com.example.model.StoryWorldId.MUSIC_TOWN -> musicWorldItems
        com.example.model.StoryWorldId.SWEET_BAKERY -> bakeryWorldItems
        com.example.model.StoryWorldId.SUNNY_FARM -> farmWorldItems
        com.example.model.StoryWorldId.ARCTIC_ICE -> arcticWorldItems
    }

    fun allowedKindsForWorld(worldId: com.example.model.StoryWorldId): Set<PropVisualKind> =
        itemsForWorld(worldId).map { it.kind }.toSet()

    fun worldEmoji(worldId: com.example.model.StoryWorldId, variant: Int): String {
        val options = when (worldId) {
            com.example.model.StoryWorldId.RAINBOW_MEADOW -> listOf("🌸", "🐞", "🌻", "🎨")
            com.example.model.StoryWorldId.CORAL_LAGOON -> listOf("🫧", "🐠", "🐚", "🐙")
            com.example.model.StoryWorldId.ENCHANTED_FOREST -> listOf("🦉", "🦊", "🦔", "🍄")
            com.example.model.StoryWorldId.CLOUD_KINGDOM -> listOf("☁️", "🎈", "🪁", "☀️")
            com.example.model.StoryWorldId.STAR_GALAXY -> listOf("🚀", "🪐", "🔭", "☄️")
            com.example.model.StoryWorldId.DINO_VALLEY -> listOf("🦕", "🦖", "🥚", "🌋")
            com.example.model.StoryWorldId.MUSIC_TOWN -> listOf("🎹", "🥁", "🎸", "🔔")
            com.example.model.StoryWorldId.SWEET_BAKERY -> listOf("🧁", "🥐", "🥨", "🍩")
            com.example.model.StoryWorldId.SUNNY_FARM -> listOf("🐄", "🚜", "🐓", "🥕")
            com.example.model.StoryWorldId.ARCTIC_ICE -> listOf("🐧", "🐻‍❄️", "🦭", "🛷")
        }
        return options[variant.mod(options.size)]
    }

    fun worldOddOneOutPair(worldId: com.example.model.StoryWorldId, variant: Int): Pair<List<VocabItem>, List<VocabItem>> {
        val (a, b) = when (worldId) {
            com.example.model.StoryWorldId.RAINBOW_MEADOW -> {
                val nature = meadowWorldItems.filter { it.kind in setOf(PropVisualKind.FLOWER, PropVisualKind.BUTTERFLY, PropVisualKind.MEADOW_LADYBUG, PropVisualKind.MEADOW_SUNFLOWER) }
                val studio = meadowWorldItems.filter { it.kind in setOf(PropVisualKind.CRAYON, PropVisualKind.PAINT_SPLASH, PropVisualKind.BALLOON, PropVisualKind.MEADOW_WINDMILL) }
                if (variant % 2 == 0) nature to studio else studio to nature
            }
            com.example.model.StoryWorldId.CORAL_LAGOON -> {
                val seaLife = coralWorldItems.filter { it.kind in setOf(PropVisualKind.ANIMAL_OCTOPUS, PropVisualKind.ANIMAL_WHALE, PropVisualKind.SEA_FISH, PropVisualKind.SEA_SEAHORSE, PropVisualKind.SEA_STARFISH) }
                val seaShapes = coralWorldItems.filter { it.kind.name.startsWith("SHAPE_") }
                if (variant % 2 == 0) seaLife to seaShapes else seaShapes to seaLife
            }
            com.example.model.StoryWorldId.ENCHANTED_FOREST -> {
                val woodland = forestWorldItems.filter { it.kind in setOf(PropVisualKind.FOREST_MUSHROOM, PropVisualKind.FOREST_ACORN, PropVisualKind.FOREST_PINECONE) }
                val critters = forestWorldItems.filter { it.kind in setOf(PropVisualKind.FOREST_FOX, PropVisualKind.FOREST_SQUIRREL, PropVisualKind.FOREST_HEDGEHOG, PropVisualKind.ANIMAL_BEAR, PropVisualKind.ANIMAL_OWL) }
                if (variant % 2 == 0) critters to woodland else woodland to critters
            }
            com.example.model.StoryWorldId.CLOUD_KINGDOM -> {
                val routines = cloudWorldItems.filter { it.kind in setOf(PropVisualKind.ROUTINE_TOOTHBRUSH, PropVisualKind.ROUTINE_SOAP, PropVisualKind.ROUTINE_BOOK, PropVisualKind.BACKPACK) }
                val sky = cloudWorldItems.filter { it.kind in setOf(PropVisualKind.CLOUD_BIG, PropVisualKind.SKY_HOT_AIR_BALLOON, PropVisualKind.SKY_KITE, PropVisualKind.SNOWFLAKE) }
                if (variant % 2 == 0) routines to sky else sky to routines
            }
            com.example.model.StoryWorldId.STAR_GALAXY -> {
                val tech = galaxyWorldItems.filter { it.kind in setOf(PropVisualKind.ROCKET, PropVisualKind.UFO_SAUCER, PropVisualKind.SPACE_MOON_ROVER, PropVisualKind.SPACE_SATELLITE, PropVisualKind.SPACE_TELESCOPE) }
                val cosmos = galaxyWorldItems.filter { it.kind in setOf(PropVisualKind.PLANET_SATURN, PropVisualKind.COMET, PropVisualKind.SPACE_CONSTELLATION, PropVisualKind.ALIEN_FRIEND) }
                if (variant % 2 == 0) tech to cosmos else cosmos to tech
            }
            com.example.model.StoryWorldId.DINO_VALLEY -> {
                val dinos = dinoWorldItems.filter { it.kind in setOf(PropVisualKind.DINO_TREX, PropVisualKind.DINO_LONGNECK, PropVisualKind.DINO_TRICERATOPS, PropVisualKind.DINO_PTERODACTYL) }
                val earth = dinoWorldItems.filter { it.kind in setOf(PropVisualKind.PALM_TREE, PropVisualKind.DINO_FERN, PropVisualKind.VOLCANO_HAPPY, PropVisualKind.DINO_AMBER) }
                if (variant % 2 == 0) dinos to earth else earth to dinos
            }
            com.example.model.StoryWorldId.MUSIC_TOWN -> {
                val instruments = musicWorldItems.filter { it.kind in setOf(PropVisualKind.DRUM, PropVisualKind.GUITAR, PropVisualKind.XYLOPHONE, PropVisualKind.TRUMPET, PropVisualKind.MUSIC_PIANO, PropVisualKind.MUSIC_MARACAS, PropVisualKind.MUSIC_BELL) }
                val vehicles = musicWorldItems.filter { it.kind in setOf(PropVisualKind.TRAIN_CHOO, PropVisualKind.CAR_BEEP) }
                if (variant % 2 == 0) instruments to vehicles else vehicles to instruments
            }
            com.example.model.StoryWorldId.SWEET_BAKERY -> {
                val fruits = bakeryWorldItems.filter { it.kind in setOf(PropVisualKind.FRUIT_APPLE, PropVisualKind.FRUIT_BANANA, PropVisualKind.FRUIT_BERRY) }
                val pastries = bakeryWorldItems.filter { it.kind in setOf(PropVisualKind.CUPCAKE, PropVisualKind.DONUT, PropVisualKind.BAKERY_PRETZEL, PropVisualKind.BAKERY_CROISSANT, PropVisualKind.BAKERY_WAFFLE) }
                if (variant % 2 == 0) pastries to fruits else fruits to pastries
            }
            com.example.model.StoryWorldId.SUNNY_FARM -> {
                val animalsFarm = farmWorldItems.filter { it.kind in setOf(PropVisualKind.ANIMAL_COW, PropVisualKind.ANIMAL_SHEEP, PropVisualKind.FARM_ROOSTER, PropVisualKind.FARM_PIG, PropVisualKind.FARM_CHICK) }
                val harvest = farmWorldItems.filter { it.kind in setOf(PropVisualKind.FARM_CARROT, PropVisualKind.FARM_CORN, PropVisualKind.FARM_MILK_JUG, PropVisualKind.FARM_HAY, PropVisualKind.FARM_TRACTOR) }
                if (variant % 2 == 0) animalsFarm to harvest else harvest to animalsFarm
            }
            com.example.model.StoryWorldId.ARCTIC_ICE -> {
                val creatures = arcticWorldItems.filter { it.kind in setOf(PropVisualKind.ARCTIC_PENGUIN, PropVisualKind.ARCTIC_POLAR_BEAR, PropVisualKind.ARCTIC_NARWHAL, PropVisualKind.ARCTIC_SEAL) }
                val winter = arcticWorldItems.filter { it.kind in setOf(PropVisualKind.ARCTIC_IGLOO, PropVisualKind.ARCTIC_SLED, PropVisualKind.ARCTIC_AURORA, PropVisualKind.ARCTIC_PINE_SNOWY, PropVisualKind.ARCTIC_ICICLE) }
                if (variant % 2 == 0) creatures to winter else winter to creatures
            }
        }
        return a to b
    }
}

