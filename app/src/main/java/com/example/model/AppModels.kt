package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnRed
import com.example.ui.theme.LearnYellow
import com.example.ui.theme.MagicPlum
import com.example.ui.theme.MeadowMint
import com.example.ui.theme.SkyLagoon
import com.example.ui.theme.SunburstGold
import java.util.Locale

enum class AppLanguage(
    val code: String,
    val nativeName: String,
    val badge: String,
    val locale: Locale
) {
    RO("ro", "Română", "RO", Locale("ro", "RO")),
    EN("en", "English", "EN", Locale.US),
    FR("fr", "Français", "FR", Locale.FRANCE),
    ES("es", "Español", "ES", Locale("es", "ES")),
    DE("de", "Deutsch", "DE", Locale.GERMANY),
    IT("it", "Italiano", "IT", Locale.ITALIAN);

    companion object {
        fun fromCode(code: String): AppLanguage =
            entries.firstOrNull { it.code == code } ?: RO
    }
}

enum class DifficultyLevel(val levelNumber: Int, val ageRange: String, val starsReward: Int) {
    DISCOVERY(1, "1-2", 12),
    ADVENTURE(2, "2-3", 18),
    KINDERGARTEN(3, "4-5", 25);

    companion object {
        fun fromNumber(num: Int): DifficultyLevel =
            entries.firstOrNull { it.levelNumber == num } ?: DISCOVERY
    }
}

enum class SkillDomain(val id: String, val accentColor: Color) {
    COLORS("colors", BerryCoral),
    NUMBERS_SHAPES("numbers_shapes", SkyLagoon),
    ANIMALS_NATURE("animals_nature", MeadowMint),
    LOGIC_ROUTINES("logic_routines", SunburstGold),
    LANGUAGES("languages", MagicPlum);

    companion object {
        fun fromId(id: String): SkillDomain =
            entries.firstOrNull { it.id == id } ?: COLORS
    }
}

enum class CompanionSpecies(val id: String) {
    STAR_FOX("star_fox"),
    RAINBOW_DRAGON("rainbow_dragon"),
    MAGIC_OWL("magic_owl"),
    CLOUD_BEAR("cloud_bear");

    companion object {
        fun fromId(id: String): CompanionSpecies =
            entries.firstOrNull { it.id == id } ?: STAR_FOX
    }
}

enum class CompanionColor(val id: String, val primary: Color, val belly: Color, val unlockXp: Int) {
    SOLAR_GOLD("solar_gold", Color(0xFFFFB240), Color(0xFFFFECC8), 0),
    CORAL_BERRY("coral_berry", Color(0xFFFF6B8B), Color(0xFFFFDFE6), 0),
    MEADOW_MINT("meadow_mint", Color(0xFF39C695), Color(0xFFD4F9EB), 0),
    SKY_CLOUD("sky_cloud", Color(0xFF4BA8FF), Color(0xFFD9EEFF), 40),
    MAGIC_LAVENDER("magic_lavender", Color(0xFF9B72FF), Color(0xFFEBE2FF), 90),
    PEACH_STAR("peach_star", Color(0xFFFF926B), Color(0xFFFFE5DA), 150);

    companion object {
        fun fromId(id: String): CompanionColor =
            entries.firstOrNull { it.id == id } ?: SOLAR_GOLD
    }
}

enum class CompanionAccessory(val id: String, val unlockXp: Int) {
    NONE("none", 0),
    LEAF_CROWN("leaf_crown", 0),
    FLOWER_GARLAND("flower_garland", 30),
    EXPLORER_CAP("explorer_cap", 70),
    WIZARD_HAT("wizard_hat", 120),
    STAR_HALO("star_halo", 200);

    companion object {
        fun fromId(id: String): CompanionAccessory =
            entries.firstOrNull { it.id == id } ?: LEAF_CROWN
    }
}

enum class CompanionAura(val id: String, val unlockXp: Int) {
    GOLDEN_SPARKLES("golden_sparkles", 0),
    RAINBOW_BUBBLES("rainbow_bubbles", 35),
    FOREST_FIREFLIES("forest_fireflies", 80),
    HEART_PETALS("heart_petals", 140),
    STARLIGHT_RINGS("starlight_rings", 220);

    companion object {
        fun fromId(id: String): CompanionAura =
            entries.firstOrNull { it.id == id } ?: GOLDEN_SPARKLES
    }
}

enum class EvolutionStage(val stageIndex: Int, val requiredXp: Int, val nextXp: Int?) {
    SPROUT(1, 0, 50),
    EXPLORER(2, 50, 140),
    COLOR_MAGE(3, 140, 280),
    STORY_GUARDIAN(4, 280, null);

    companion object {
        fun forXp(xp: Int): EvolutionStage = when {
            xp >= STORY_GUARDIAN.requiredXp -> STORY_GUARDIAN
            xp >= COLOR_MAGE.requiredXp -> COLOR_MAGE
            xp >= EXPLORER.requiredXp -> EXPLORER
            else -> SPROUT
        }
    }
}

enum class CompanionMood {
    IDLE,
    EXCITED,
    GENTLE_RETRY,
    CELEBRATING
}

enum class StoryWorldId(
    val id: String,
    val primaryDomain: SkillDomain,
    @DrawableRes val backdropRes: Int?,
    val themeColor: Color,
    val gradientStart: Color,
    val gradientEnd: Color
) {
    RAINBOW_MEADOW(
        id = "rainbow_meadow",
        primaryDomain = SkillDomain.COLORS,
        backdropRes = R.drawable.img_world_meadow_1795849166334,
        themeColor = BerryCoral,
        gradientStart = Color(0xFF4CD98B),
        gradientEnd = Color(0xFF289C6D)
    ),
    CORAL_LAGOON(
        id = "coral_lagoon",
        primaryDomain = SkillDomain.NUMBERS_SHAPES,
        backdropRes = R.drawable.img_world_ocean_1795849166949,
        themeColor = SkyLagoon,
        gradientStart = Color(0xFF2CB7E8),
        gradientEnd = Color(0xFF1A6BB8)
    ),
    ENCHANTED_FOREST(
        id = "enchanted_forest",
        primaryDomain = SkillDomain.ANIMALS_NATURE,
        backdropRes = R.drawable.img_world_forest_1795849169686,
        themeColor = MeadowMint,
        gradientStart = Color(0xFF39B97E),
        gradientEnd = Color(0xFF1D6E52)
    ),
    CLOUD_KINGDOM(
        id = "cloud_kingdom",
        primaryDomain = SkillDomain.LOGIC_ROUTINES,
        backdropRes = R.drawable.img_world_sky_1795849168762,
        themeColor = MagicPlum,
        gradientStart = Color(0xFF9C7AFF),
        gradientEnd = Color(0xFF5A3DA6)
    ),
    STAR_GALAXY(
        id = "star_galaxy",
        primaryDomain = SkillDomain.NUMBERS_SHAPES,
        backdropRes = null,
        themeColor = Color(0xFF6B4EFF),
        gradientStart = Color(0xFF1B1344),
        gradientEnd = Color(0xFF4B288A)
    ),
    DINO_VALLEY(
        id = "dino_valley",
        primaryDomain = SkillDomain.ANIMALS_NATURE,
        backdropRes = null,
        themeColor = Color(0xFFFF7D26),
        gradientStart = Color(0xFFFFB04F),
        gradientEnd = Color(0xFF2D9C6F)
    ),
    MUSIC_TOWN(
        id = "music_town",
        primaryDomain = SkillDomain.LANGUAGES,
        backdropRes = null,
        themeColor = Color(0xFFFF4F8B),
        gradientStart = Color(0xFF68B6FF),
        gradientEnd = Color(0xFF9E5DFF)
    ),
    SWEET_BAKERY(
        id = "sweet_bakery",
        primaryDomain = SkillDomain.COLORS,
        backdropRes = null,
        themeColor = Color(0xFFE94D7C),
        gradientStart = Color(0xFFFFB2C8),
        gradientEnd = Color(0xFFFF7B9C)
    ),
    SUNNY_FARM(
        id = "sunny_farm",
        primaryDomain = SkillDomain.ANIMALS_NATURE,
        backdropRes = null,
        themeColor = Color(0xFF4CAF50),
        gradientStart = Color(0xFFFFD166),
        gradientEnd = Color(0xFF3E9C58)
    ),
    ARCTIC_ICE(
        id = "arctic_ice",
        primaryDomain = SkillDomain.LOGIC_ROUTINES,
        backdropRes = null,
        themeColor = Color(0xFF2F80ED),
        gradientStart = Color(0xFF6AE0FF),
        gradientEnd = Color(0xFF2D6BDF)
    );

    companion object {
        fun fromId(id: String): StoryWorldId =
            entries.firstOrNull { it.id == id } ?: RAINBOW_MEADOW
    }
}

enum class PropVisualKind {
    // Meadow & Colors
    FLOWER,
    BUTTERFLY,
    PAINT_SPLASH,
    BALLOON,
    RAINBOW_ARC,
    RAINDROP,
    SNOWFLAKE,
    UMBRELLA,
    MEADOW_LADYBUG,
    MEADOW_SUNFLOWER,
    MEADOW_WINDMILL,

    // Numbers & Shapes & Lagoon
    BUBBLE_GROUP,
    SHAPE_CIRCLE,
    SHAPE_TRIANGLE,
    SHAPE_SQUARE,
    SHAPE_STAR,
    SHAPE_HEART,
    SHAPE_DIAMOND,
    SHAPE_HEXAGON,

    // Animals & Forest & Sea
    ANIMAL_CAT,
    ANIMAL_DOG,
    ANIMAL_FROG,
    ANIMAL_DUCK,
    ANIMAL_OWL,
    ANIMAL_BEE,
    ANIMAL_BEAR,
    ANIMAL_COW,
    ANIMAL_SHEEP,
    ANIMAL_LION,
    ANIMAL_ELEPHANT,
    ANIMAL_OCTOPUS,
    ANIMAL_WHALE,
    SEA_FISH,
    SEA_SHELL,
    CORAL_BRANCH,
    SEA_SEAHORSE,
    SEA_STARFISH,

    // Fruits & Bakery
    FRUIT_APPLE,
    FRUIT_BANANA,
    FRUIT_BERRY,
    CUPCAKE,
    ICE_CREAM,
    DONUT,
    COOKIE,
    PIZZA_SLICE,
    BIRTHDAY_CAKE,
    LOLLIPOP,
    BAKERY_PRETZEL,
    BAKERY_CROISSANT,
    BAKERY_WAFFLE,

    // Forest Botanical & Critters
    FOREST_MUSHROOM,
    FOREST_ACORN,
    FOREST_FOX,
    FOREST_SQUIRREL,
    FOREST_PINECONE,
    FOREST_HEDGEHOG,

    // Sky & Routines
    CLOUD_BIG,
    CLOUD_SMALL,
    SUN_DAY,
    MOON_NIGHT,
    MOOD_HAPPY,
    MOOD_SLEEPY,
    ROUTINE_TOOTHBRUSH,
    ROUTINE_SOAP,
    ROUTINE_BOOK,
    BACKPACK,
    CRAYON,
    SKY_HOT_AIR_BALLOON,
    SKY_LIGHTNING_SMILE,
    SKY_KITE,

    // Space & Galaxy
    ROCKET,
    PLANET_SATURN,
    ALIEN_FRIEND,
    UFO_SAUCER,
    COMET,
    ASTRONAUT_HELMET,
    SPACE_TELESCOPE,
    SPACE_MOON_ROVER,
    SPACE_SATELLITE,
    SPACE_CONSTELLATION,

    // Dino Valley
    DINO_TREX,
    DINO_LONGNECK,
    DINO_EGG,
    VOLCANO_HAPPY,
    PALM_TREE,
    DINO_FOOTPRINT,
    DINO_AMBER,
    DINO_TRICERATOPS,
    DINO_PTERODACTYL,
    DINO_FERN,

    // Vehicles & Music Town
    TRAIN_CHOO,
    BOAT_SAIL,
    CAR_BEEP,
    DRUM,
    GUITAR,
    XYLOPHONE,
    TRUMPET,
    MUSIC_NOTE,
    MUSIC_PIANO,
    MUSIC_MARACAS,
    MUSIC_BELL,

    // Sunny Farm
    FARM_BARN,
    FARM_TRACTOR,
    FARM_ROOSTER,
    FARM_PIG,
    FARM_CARROT,
    FARM_CORN,
    FARM_MILK_JUG,
    FARM_HAY,
    FARM_CHICK,

    // Arctic Wonderland
    ARCTIC_PENGUIN,
    ARCTIC_POLAR_BEAR,
    ARCTIC_IGLOO,
    ARCTIC_NARWHAL,
    ARCTIC_SLED,
    ARCTIC_SEAL,
    ARCTIC_AURORA,
    ARCTIC_PINE_SNOWY,
    ARCTIC_ICICLE
}

enum class SoundCue {
    BOING,
    POP,
    CHIME,
    ANIMAL_CAT,
    ANIMAL_DOG,
    ANIMAL_FROG,
    ANIMAL_DUCK,
    ANIMAL_OWL,
    ANIMAL_BEE,
    ANIMAL_BEAR,
    ANIMAL_COW,
    ANIMAL_SHEEP,
    ANIMAL_LION,
    ANIMAL_ELEPHANT,
    ROCKET_WHOOSH,
    UFO_ZAP,
    DINO_ROAR,
    TRAIN_CHOO,
    CAR_HORN,
    DRUM_BOOM,
    XYLOPHONE_SCALE,
    GUITAR_TWANG,
    CRUNCH_BITE,
    ANIMAL_ROOSTER,
    ANIMAL_PIG,
    TRACTOR_CHUG,
    WATER_SPLASH,
    ICE_TINKLE,
    WIND_WHOOSH,
    WHALE_SONG,
    PENGUIN_CHIRP,
    WOLF_HOWL,
    BIRD_CHIRP
}

sealed interface VisualClue {
    data class ColorMix(val first: Color, val second: Color) : VisualClue
    data class VisualMath(val leftCount: Int, val rightCount: Int, val isAddition: Boolean, val emoji: String) : VisualClue
    data class SoundMystery(val cue: SoundCue) : VisualClue
    data class TargetSwatch(val color: Color, val shapeKind: PropVisualKind? = null) : VisualClue
}

data class LocalizedText(
    val ro: String,
    val en: String,
    val fr: String,
    val es: String,
    val de: String,
    val it: String
) {
    fun get(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> ro
        AppLanguage.EN -> en
        AppLanguage.FR -> fr
        AppLanguage.ES -> es
        AppLanguage.DE -> de
        AppLanguage.IT -> it
    }
}

data class StoryProp(
    val id: String,
    val visualKind: PropVisualKind,
    val tintColor: Color,
    val secondaryColor: Color = Color.White,
    val label: LocalizedText,
    val spokenPhrase: LocalizedText,
    val countBadge: Int? = null,
    val soundCue: SoundCue = SoundCue.BOING,
    val isTarget: Boolean = false
)

enum class CoverStyle {
    BUSH,
    SHELL,
    CLOUD,
    GIFT_BOX
}

sealed interface SceneMechanic {
    data object ClassicChoice : SceneMechanic

    data class TapReveal(
        val requiredTaps: Int = 3,
        val tapCue: SoundCue = SoundCue.POP,
        val revealCue: SoundCue = SoundCue.CHIME,
        val stagePrompts: List<LocalizedText> = emptyList()
    ) : SceneMechanic

    data class FeedBuddy(
        val requiredFeeds: Int = 2
    ) : SceneMechanic

    data class FloatingCatch(
        val targetCount: Int = 4,
        val targetKind: PropVisualKind,
        val targetColor: Color,
        val secondaryColor: Color = Color.White,
        val targetLabel: LocalizedText
    ) : SceneMechanic

    data class MelodyEcho(
        val patternIndices: List<Int>,
        val padColors: List<Color>,
        val padLabels: List<String>
    ) : SceneMechanic

    data class SequenceOrder(
        val expectedIds: List<String>
    ) : SceneMechanic

    data class PeekABoo(
        val coverStyle: CoverStyle = CoverStyle.BUSH
    ) : SceneMechanic

    data class MagicPotionMix(
        val resultProp: StoryProp,
        val cauldronColor: Color
    ) : SceneMechanic

    data class MusicalJam(
        val requiredNotes: Int = 4
    ) : SceneMechanic

    data class MemoryMatch(
        val pairsCount: Int = 2
    ) : SceneMechanic

    data class StackBuild(
        val themeLabel: LocalizedText
    ) : SceneMechanic

    data class TracePath(
        val lineColor: Color,
        val stepLabels: List<LocalizedText>
    ) : SceneMechanic

    data class SpotAndPop(
        val targetCount: Int,
        val decoyProp: StoryProp
    ) : SceneMechanic

    data class BrushReveal(
        val coverColor: Color,
        val coverLabel: LocalizedText,
        val patchCount: Int = 4
    ) : SceneMechanic

    data class ShadowMatch(
        val mysteryProp: StoryProp
    ) : SceneMechanic

    data class ColorPaintFill(
        val requiredStrokes: Int = 4,
        val colorSteps: List<StoryProp>
    ) : SceneMechanic

    data class SortBaskets(
        val leftLabel: LocalizedText,
        val rightLabel: LocalizedText,
        val leftColor: Color,
        val rightColor: Color
    ) : SceneMechanic

    data class HoldToGrow(
        val requiredChargeSteps: Int = 4,
        val growthPrompt: LocalizedText
    ) : SceneMechanic

    data class PatternComplete(
        val sequenceProps: List<StoryProp>
    ) : SceneMechanic

    data class PairConnect(
        val leftProps: List<StoryProp>,
        val rightProps: List<StoryProp>,
        val expectedRightIdByLeftId: Map<String, String>
    ) : SceneMechanic

    data class BalanceScale(
        val targetWeight: Int,
        val itemWeights: Map<String, Int>
    ) : SceneMechanic

    data class MazeStep(
        val gridCols: Int,
        val gridRows: Int,
        val startCell: Int,
        val goalCell: Int,
        val obstacleCells: Set<Int>,
        val goalProp: StoryProp,
        val obstacleProp: StoryProp
    ) : SceneMechanic
}

data class StoryScene(
    val sceneId: String,
    val chapterTitle: LocalizedText,
    val narration: LocalizedText,
    val celebrationText: LocalizedText,
    val storyDescription: LocalizedText? = null,
    val visualClue: VisualClue? = null,
    val props: List<StoryProp>,
    val mechanic: SceneMechanic = SceneMechanic.ClassicChoice
)

data class StoryBook(
    val worldId: StoryWorldId,
    val chapterNumber: Int,
    val difficulty: DifficultyLevel,
    val title: LocalizedText,
    val subtitle: LocalizedText,
    val storyIntro: LocalizedText = LocalizedText("", "", "", "", "", ""),
    val scenes: List<StoryScene>
)

data class AudioStoryPage(
    val text: LocalizedText,
    val prop: StoryProp? = null
)

data class AudioStorySpec(
    val id: String,
    val worldId: StoryWorldId,
    val title: LocalizedText,
    val synopsis: LocalizedText,
    val moralTag: LocalizedText,
    val durationMinutes: Int,
    val coverProp: StoryProp,
    val pages: List<AudioStoryPage>
)

val LearnColorPalette = mapOf(
    "red" to LearnRed,
    "blue" to LearnBlue,
    "yellow" to LearnYellow,
    "green" to LearnGreen,
    "orange" to LearnOrange,
    "purple" to LearnPurple,
    "pink" to LearnPink
)
