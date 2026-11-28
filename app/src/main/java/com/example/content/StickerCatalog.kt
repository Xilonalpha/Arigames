package com.example.content

import androidx.compose.ui.graphics.Color
import com.example.model.LocalizedText
import com.example.model.PropVisualKind
import com.example.model.SoundCue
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

data class StickerSpec(
    val id: String,
    val worldId: StoryWorldId,
    val kind: PropVisualKind,
    val primaryColor: Color,
    val secondaryColor: Color,
    val title: LocalizedText,
    val soundCue: SoundCue
)

object StickerCatalog {
    val all: List<StickerSpec> = listOf(
        // Rainbow Meadow
        StickerSpec("stk_rainbow", StoryWorldId.RAINBOW_MEADOW, PropVisualKind.RAINBOW_ARC, LearnRed, LearnPurple, lt("Curcubeul", "Rainbow", "Arc-en-ciel", "Arcoíris", "Regenbogen", "Arcobaleno"), SoundCue.CHIME),
        StickerSpec("stk_butterfly", StoryWorldId.RAINBOW_MEADOW, PropVisualKind.BUTTERFLY, LearnPink, LearnYellow, lt("Fluturel", "Butterfly", "Papillon", "Mariposa", "Schmetterling", "Farfalla"), SoundCue.BOING),
        StickerSpec("stk_flower", StoryWorldId.RAINBOW_MEADOW, PropVisualKind.FLOWER, LearnRed, LearnYellow, lt("Floarea", "Flower", "Fleur", "Flor", "Blume", "Fiore"), SoundCue.POP),
        StickerSpec("stk_balloon", StoryWorldId.RAINBOW_MEADOW, PropVisualKind.BALLOON, LearnBlue, LearnTeal, lt("Balonul", "Balloon", "Ballon", "Globo", "Ballon", "Palloncino"), SoundCue.POP),

        // Coral Lagoon
        StickerSpec("stk_whale", StoryWorldId.CORAL_LAGOON, PropVisualKind.ANIMAL_WHALE, LearnBlue, Color.White, lt("Balena", "Whale", "Baleine", "Ballena", "Wal", "Balena"), SoundCue.BOING),
        StickerSpec("stk_octopus", StoryWorldId.CORAL_LAGOON, PropVisualKind.ANIMAL_OCTOPUS, LearnPurple, LearnPink, lt("Caracatița", "Octopus", "Pieuvre", "Pulpo", "Krake", "Polpo"), SoundCue.POP),
        StickerSpec("stk_star", StoryWorldId.CORAL_LAGOON, PropVisualKind.SHAPE_STAR, LearnYellow, LearnOrange, lt("Steaua", "Star", "Étoile", "Estrella", "Stern", "Stella"), SoundCue.CHIME),
        StickerSpec("stk_boat", StoryWorldId.CORAL_LAGOON, PropVisualKind.BOAT_SAIL, LearnTeal, Color.White, lt("Bărcuța", "Sailboat", "Bateau", "Barco", "Segelboot", "Barchetta"), SoundCue.BOING),

        // Enchanted Forest
        StickerSpec("stk_owl", StoryWorldId.ENCHANTED_FOREST, PropVisualKind.ANIMAL_OWL, LearnPurple, LearnYellow, lt("Bufnița", "Owl", "Hibou", "Búho", "Eule", "Gufo"), SoundCue.ANIMAL_OWL),
        StickerSpec("stk_frog", StoryWorldId.ENCHANTED_FOREST, PropVisualKind.ANIMAL_FROG, LearnGreen, LearnYellow, lt("Broscuța", "Frog", "Grenouille", "Rana", "Frosch", "Rana"), SoundCue.ANIMAL_FROG),
        StickerSpec("stk_bear", StoryWorldId.ENCHANTED_FOREST, PropVisualKind.ANIMAL_BEAR, LearnBrown, LearnOrange, lt("Ursulețul", "Bear", "Ours", "Oso", "Bär", "Orsetto"), SoundCue.ANIMAL_BEAR),
        StickerSpec("stk_bee", StoryWorldId.ENCHANTED_FOREST, PropVisualKind.ANIMAL_BEE, LearnYellow, LearnBrown, lt("Albina", "Bee", "Abeille", "Abeja", "Biene", "Ape"), SoundCue.ANIMAL_BEE),

        // Cloud Kingdom
        StickerSpec("stk_sun", StoryWorldId.CLOUD_KINGDOM, PropVisualKind.SUN_DAY, LearnYellow, LearnOrange, lt("Soarele", "Sun", "Soleil", "Sol", "Sonne", "Sole"), SoundCue.CHIME),
        StickerSpec("stk_moon", StoryWorldId.CLOUD_KINGDOM, PropVisualKind.MOON_NIGHT, LearnPurple, LearnYellow, lt("Luna", "Moon", "Lune", "Luna", "Mond", "Luna"), SoundCue.BOING),
        StickerSpec("stk_cloud", StoryWorldId.CLOUD_KINGDOM, PropVisualKind.CLOUD_BIG, LearnBlue, LearnTeal, lt("Norul", "Cloud", "Nuage", "Nube", "Wolke", "Nuvola"), SoundCue.POP),
        StickerSpec("stk_backpack", StoryWorldId.CLOUD_KINGDOM, PropVisualKind.BACKPACK, LearnBlue, LearnYellow, lt("Ghiozdan", "Backpack", "Cartable", "Mochila", "Rucksack", "Zainetto"), SoundCue.CHIME),

        // Star Galaxy
        StickerSpec("stk_rocket", StoryWorldId.STAR_GALAXY, PropVisualKind.ROCKET, LearnRed, LearnYellow, lt("Racheta", "Rocket", "Fusée", "Cohete", "Rakete", "Razzo"), SoundCue.ROCKET_WHOOSH),
        StickerSpec("stk_saturn", StoryWorldId.STAR_GALAXY, PropVisualKind.PLANET_SATURN, LearnOrange, LearnYellow, lt("Saturn", "Saturn", "Saturne", "Saturno", "Saturn", "Saturno"), SoundCue.CHIME),
        StickerSpec("stk_alien", StoryWorldId.STAR_GALAXY, PropVisualKind.ALIEN_FRIEND, LearnGreen, LearnYellow, lt("Extraterestru", "Alien", "Alien", "Alienígena", "Alien", "Alieno"), SoundCue.UFO_ZAP),
        StickerSpec("stk_ufo", StoryWorldId.STAR_GALAXY, PropVisualKind.UFO_SAUCER, LearnPurple, LearnTeal, lt("OZN", "UFO", "Soucoupe", "OVNI", "Ufo", "UFO"), SoundCue.UFO_ZAP),

        // Dino Valley
        StickerSpec("stk_trex", StoryWorldId.DINO_VALLEY, PropVisualKind.DINO_TREX, LearnGreen, LearnYellow, lt("T-Rex", "T-Rex", "T-Rex", "T-Rex", "T-Rex", "T-Rex"), SoundCue.DINO_ROAR),
        StickerSpec("stk_longneck", StoryWorldId.DINO_VALLEY, PropVisualKind.DINO_LONGNECK, LearnTeal, LearnGreen, lt("Diplodocus", "Longneck", "Diplodocus", "Cuello Largo", "Langhals", "Diplodoco"), SoundCue.CRUNCH_BITE),
        StickerSpec("stk_dinoegg", StoryWorldId.DINO_VALLEY, PropVisualKind.DINO_EGG, LearnYellow, LearnOrange, lt("Ou Dino", "Dino Egg", "Œuf Dino", "Huevo Dino", "Dino-Ei", "Uovo Dino"), SoundCue.POP),
        StickerSpec("stk_volcano", StoryWorldId.DINO_VALLEY, PropVisualKind.VOLCANO_HAPPY, LearnBrown, LearnOrange, lt("Vulcanul", "Volcano", "Volcan", "Volcán", "Vulkan", "Vulcano"), SoundCue.DRUM_BOOM),

        // Music Town
        StickerSpec("stk_xylo", StoryWorldId.MUSIC_TOWN, PropVisualKind.XYLOPHONE, LearnPurple, LearnPink, lt("Xilofon", "Xylophone", "Xylophone", "Xilófono", "Xylophon", "Xilofono"), SoundCue.XYLOPHONE_SCALE),
        StickerSpec("stk_drum", StoryWorldId.MUSIC_TOWN, PropVisualKind.DRUM, LearnRed, LearnYellow, lt("Toba", "Drum", "Tambour", "Tambor", "Trommel", "Tamburo"), SoundCue.DRUM_BOOM),
        StickerSpec("stk_guitar", StoryWorldId.MUSIC_TOWN, PropVisualKind.GUITAR, LearnOrange, LearnBrown, lt("Chitara", "Guitar", "Guitare", "Guitarra", "Gitarre", "Chitarra"), SoundCue.GUITAR_TWANG),
        StickerSpec("stk_train", StoryWorldId.MUSIC_TOWN, PropVisualKind.TRAIN_CHOO, LearnBlue, LearnRed, lt("Trenul", "Train", "Train", "Tren", "Zug", "Trenino"), SoundCue.TRAIN_CHOO),

        // Sweet Bakery
        StickerSpec("stk_cupcake", StoryWorldId.SWEET_BAKERY, PropVisualKind.CUPCAKE, LearnPink, LearnYellow, lt("Brioșa", "Cupcake", "Cupcake", "Magdalena", "Cupcake", "Cupcake"), SoundCue.CRUNCH_BITE),
        StickerSpec("stk_icecream", StoryWorldId.SWEET_BAKERY, PropVisualKind.ICE_CREAM, LearnTeal, LearnPink, lt("Înghețata", "Ice Cream", "Glace", "Helado", "Eis", "Gelato"), SoundCue.POP),
        StickerSpec("stk_donut", StoryWorldId.SWEET_BAKERY, PropVisualKind.DONUT, LearnPink, LearnYellow, lt("Gogoașa", "Donut", "Beignet", "Rosquilla", "Donut", "Ciambella"), SoundCue.CRUNCH_BITE),
        StickerSpec("stk_cookie", StoryWorldId.SWEET_BAKERY, PropVisualKind.COOKIE, LearnBrown, Color(0xFF4A2C1A), lt("Biscuitul", "Cookie", "Biscuit", "Galleta", "Keks", "Biscotto"), SoundCue.CRUNCH_BITE),

        // Sunny Farm
        StickerSpec("stk_barn", StoryWorldId.SUNNY_FARM, PropVisualKind.FARM_BARN, LearnRed, LearnBrown, lt("Hambarul", "Red Barn", "Grange", "Granero", "Scheune", "Fienile"), SoundCue.DRUM_BOOM),
        StickerSpec("stk_tractor", StoryWorldId.SUNNY_FARM, PropVisualKind.FARM_TRACTOR, LearnGreen, LearnYellow, lt("Tractorul", "Tractor", "Tracteur", "Tractor", "Traktor", "Trattore"), SoundCue.TRACTOR_CHUG),
        StickerSpec("stk_rooster", StoryWorldId.SUNNY_FARM, PropVisualKind.FARM_ROOSTER, LearnOrange, LearnRed, lt("Cocoșul", "Rooster", "Coq", "Gallo", "Hahn", "Gallo"), SoundCue.ANIMAL_ROOSTER),
        StickerSpec("stk_pig", StoryWorldId.SUNNY_FARM, PropVisualKind.FARM_PIG, LearnPink, LearnRed, lt("Purcelușul", "Piglet", "Cochon", "Cerdito", "Ferkel", "Maialino"), SoundCue.ANIMAL_PIG),

        // Arctic Ice
        StickerSpec("stk_penguin", StoryWorldId.ARCTIC_ICE, PropVisualKind.ARCTIC_PENGUIN, LearnBlue, LearnOrange, lt("Pinguinul", "Penguin", "Pingouin", "Pingüino", "Pinguin", "Pinguino"), SoundCue.PENGUIN_CHIRP),
        StickerSpec("stk_polar_bear", StoryWorldId.ARCTIC_ICE, PropVisualKind.ARCTIC_POLAR_BEAR, LearnTeal, LearnBlue, lt("Ursul Polar", "Polar Bear", "Ours Polaire", "Oso Polar", "Eisbär", "Orso Polare"), SoundCue.ANIMAL_BEAR),
        StickerSpec("stk_igloo", StoryWorldId.ARCTIC_ICE, PropVisualKind.ARCTIC_IGLOO, LearnBlue, LearnTeal, lt("Igloo-ul", "Igloo", "Igloo", "Iglú", "Iglu", "Igloo"), SoundCue.ICE_TINKLE),
        StickerSpec("stk_narwhal", StoryWorldId.ARCTIC_ICE, PropVisualKind.ARCTIC_NARWHAL, LearnPurple, LearnYellow, lt("Narvalul", "Narwhal", "Narval", "Narval", "Narwal", "Narvalo"), SoundCue.WHALE_SONG)
    )

    val starterStickerIds = listOf("stk_rainbow", "stk_rocket", "stk_cupcake")

    fun findById(id: String): StickerSpec? = all.firstOrNull { it.id == id }

    fun stickersForWorld(worldId: StoryWorldId): List<StickerSpec> = all.filter { it.worldId == worldId }
}
