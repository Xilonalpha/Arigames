package com.example

import com.example.content.AudioStoryCatalog
import com.example.content.InfiniteStoryGenerator
import com.example.content.MiniGameBuildersPack4
import com.example.content.StickerCatalog
import com.example.content.StoryCatalog
import com.example.content.StoryVocabulary
import com.example.model.AppLanguage
import com.example.model.DifficultyLevel
import com.example.model.PropVisualKind
import com.example.model.SceneMechanic
import com.example.model.StoryWorldId
import com.example.model.VisualClue
import com.example.model.WorldResidents
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class StoryVarietyTest {

    @Test
    fun allWorldsHaveDistinctResidentsInAllSixLanguages() {
        assertEquals(10, StoryWorldId.entries.size)
        for (lang in AppLanguage.entries) {
            val names = StoryWorldId.entries.map { WorldResidents.forWorld(it).name.get(lang) }
            assertEquals("Duplicate resident names for $lang", 10, names.toSet().size)
            assertTrue(names.all { it.isNotBlank() })
        }
    }

    @Test
    fun allWorldsHaveMutuallyDisjointPropVisualKinds() {
        val seenKinds = mutableMapOf<PropVisualKind, StoryWorldId>()
        for (world in StoryWorldId.entries) {
            val kinds = StoryVocabulary.allowedKindsForWorld(world)
            assertTrue("World $world must have exclusive props", kinds.size >= 6)
            for (kind in kinds) {
                val previousOwner = seenKinds.put(kind, world)
                assertTrue(
                    "PropVisualKind.$kind leaked across worlds: $previousOwner and $world",
                    previousOwner == null
                )
            }
        }
    }

    @Test
    fun allChaptersStrictlyRespectWorldIsolation() {
        for (world in StoryWorldId.entries) {
            val allowed = StoryVocabulary.allowedKindsForWorld(world)
            for (difficulty in DifficultyLevel.entries) {
                for (chapter in 1..8) {
                    val book = StoryCatalog.getStoryBook(world, difficulty, chapter)
                    for (scene in book.scenes) {
                        for (prop in scene.props) {
                            assertTrue(
                                "Cross-world leak in $world $difficulty ch$chapter scene ${scene.sceneId}: ${prop.visualKind}",
                                prop.visualKind in allowed
                            )
                        }
                        when (val m = scene.mechanic) {
                            is SceneMechanic.FloatingCatch -> assertTrue(
                                "Cross-world leak in FloatingCatch ($world ch$chapter): ${m.targetKind}",
                                m.targetKind in allowed
                            )
                            is SceneMechanic.MagicPotionMix -> assertTrue(
                                "Cross-world leak in MagicPotionMix ($world ch$chapter): ${m.resultProp.visualKind}",
                                m.resultProp.visualKind in allowed
                            )
                            is SceneMechanic.SpotAndPop -> assertTrue(
                                "Cross-world leak in SpotAndPop decoy ($world ch$chapter): ${m.decoyProp.visualKind}",
                                m.decoyProp.visualKind in allowed
                            )
                            is SceneMechanic.ShadowMatch -> assertTrue(
                                "Cross-world leak in ShadowMatch mystery ($world ch$chapter): ${m.mysteryProp.visualKind}",
                                m.mysteryProp.visualKind in allowed
                            )
                            is SceneMechanic.ColorPaintFill -> {
                                m.colorSteps.forEach { stepProp ->
                                    assertTrue(
                                        "Cross-world leak in ColorPaintFill ($world ch$chapter): ${stepProp.visualKind}",
                                        stepProp.visualKind in allowed
                                    )
                                }
                            }
                            is SceneMechanic.PatternComplete -> {
                                m.sequenceProps.forEach { seqProp ->
                                    assertTrue(
                                        "Cross-world leak in PatternComplete ($world ch$chapter): ${seqProp.visualKind}",
                                        seqProp.visualKind in allowed
                                    )
                                }
                            }
                            is SceneMechanic.PairConnect -> {
                                (m.leftProps + m.rightProps).forEach { pairProp ->
                                    assertTrue(
                                        "Cross-world leak in PairConnect ($world ch$chapter): ${pairProp.visualKind}",
                                        pairProp.visualKind in allowed
                                    )
                                }
                            }
                            is SceneMechanic.MazeStep -> {
                                assertTrue(
                                    "Cross-world leak in MazeStep goal ($world ch$chapter): ${m.goalProp.visualKind}",
                                    m.goalProp.visualKind in allowed
                                )
                                assertTrue(
                                    "Cross-world leak in MazeStep obstacle ($world ch$chapter): ${m.obstacleProp.visualKind}",
                                    m.obstacleProp.visualKind in allowed
                                )
                            }
                            else -> Unit
                        }
                        val clue = scene.visualClue
                        if (clue is VisualClue.TargetSwatch && clue.shapeKind != null) {
                            assertTrue(
                                "Cross-world leak in TargetSwatch shape ($world ch$chapter): ${clue.shapeKind}",
                                clue.shapeKind in allowed
                            )
                        }
                    }
                }
            }
        }
    }

    @Test
    fun magicCauldronAppearsStrictlyInOneSinglePlaceGlobally() {
        val cauldronLocations = mutableListOf<String>()
        for (world in StoryWorldId.entries) {
            for (difficulty in DifficultyLevel.entries) {
                for (chapter in 1..8) {
                    val book = StoryCatalog.getStoryBook(world, difficulty, chapter)
                    for (scene in book.scenes) {
                        if (scene.mechanic is SceneMechanic.MagicPotionMix) {
                            cauldronLocations += "${world.id}_${difficulty.name}_ch${chapter}_${scene.sceneId}"
                        }
                    }
                }
            }
        }
        assertEquals(
            "MagicPotionMix cauldron must appear in ONLY ONE world/level/chapter globally!",
            listOf("rainbow_meadow_DISCOVERY_ch1_rm_1_mix"),
            cauldronLocations
        )
    }

    @Test
    fun chaptersOneThroughSixHaveDistinctTitlesAndDiverseContent() {
        for (world in StoryWorldId.entries) {
            for (difficulty in DifficultyLevel.entries) {
                val books = (1..6).map { ch -> StoryCatalog.getStoryBook(world, difficulty, ch) }
                val roTitles = books.map { it.title.ro }
                val enTitles = books.map { it.title.en }
                assertEquals("Duplicate Romanian titles in $world $difficulty", 6, roTitles.toSet().size)
                assertEquals("Duplicate English titles in $world $difficulty", 6, enTitles.toSet().size)

                for (i in 0 until books.lastIndex) {
                    val currentScenes = books[i].scenes.map { it.chapterTitle.ro to it.mechanic::class.simpleName }
                    val nextScenes = books[i + 1].scenes.map { it.chapterTitle.ro to it.mechanic::class.simpleName }
                    assertNotEquals(
                        "Adjacent chapters ${i + 1} and ${i + 2} repeated scenes in $world $difficulty",
                        currentScenes,
                        nextScenes
                    )
                }
            }
        }
    }

    @Test
    fun allChaptersHaveSixVariedScenesAndStoryDescriptions() {
        for (world in StoryWorldId.entries) {
            for (difficulty in DifficultyLevel.entries) {
                for (chapter in 1..6) {
                    val book = StoryCatalog.getStoryBook(world, difficulty, chapter)
                    assertEquals(
                        "Expected 6 interactive scenes in $world $difficulty ch$chapter",
                        6,
                        book.scenes.size
                    )
                    val mechanicTypes = book.scenes.map { it.mechanic::class }.toSet()
                    assertTrue(
                        "Expected at least 4 distinct mechanics in $world $difficulty ch$chapter, got ${mechanicTypes.size}",
                        mechanicTypes.size >= 4
                    )
                    for (lang in AppLanguage.entries) {
                        assertTrue(
                            "StoryBook storyIntro must not be blank ($world $difficulty ch$chapter $lang)",
                            book.storyIntro.get(lang).isNotBlank()
                        )
                    }
                    book.scenes.forEach { scene ->
                        val desc = scene.storyDescription
                        assertNotNull("Missing storyDescription in $world $difficulty ch$chapter ${scene.sceneId}", desc)
                        for (lang in AppLanguage.entries) {
                            assertTrue(
                                "Blank storyDescription ($lang) in $world $difficulty ch$chapter ${scene.sceneId}",
                                desc!!.get(lang).isNotBlank()
                            )
                        }
                    }
                }
            }
        }
    }

    @Test
    fun storyCatalogUsesAllTwentyTwoMechanicsAcrossWorldsAndNoCauldronInInfiniteGenerator() {
        val observed = mutableSetOf<String>()
        for (world in StoryWorldId.entries) {
            for (difficulty in DifficultyLevel.entries) {
                for (chapter in 1..12) {
                    val book = StoryCatalog.getStoryBook(world, difficulty, chapter)
                    book.scenes.forEach { scene ->
                        observed += scene.mechanic::class.simpleName ?: "Unknown"
                    }
                    if (chapter >= 2) {
                        val genBook = InfiniteStoryGenerator.generateChapter(world, chapter, difficulty)
                        assertTrue(
                            "InfiniteStoryGenerator must never emit MagicPotionMix ($world $difficulty ch$chapter)",
                            genBook.scenes.none { it.mechanic is SceneMechanic.MagicPotionMix }
                        )
                    }
                }
            }
        }
        assertEquals(
            setOf(
                "ClassicChoice",
                "TapReveal",
                "FeedBuddy",
                "FloatingCatch",
                "MelodyEcho",
                "SequenceOrder",
                "PeekABoo",
                "MagicPotionMix",
                "MusicalJam",
                "MemoryMatch",
                "StackBuild",
                "TracePath",
                "SpotAndPop",
                "BrushReveal",
                "ShadowMatch",
                "ColorPaintFill",
                "SortBaskets",
                "HoldToGrow",
                "PatternComplete",
                "PairConnect",
                "BalanceScale",
                "MazeStep"
            ),
            observed
        )
    }

    @Test
    fun newLogicMiniGamesAreAlwaysSolvableAndValid() {
        for (world in StoryWorldId.entries) {
            for (difficulty in DifficultyLevel.entries) {
                for (chapter in 1..12) {
                    val book = StoryCatalog.getStoryBook(world, difficulty, chapter)
                    for (scene in book.scenes) {
                        when (val m = scene.mechanic) {
                            is SceneMechanic.MazeStep -> {
                                assertTrue(
                                    "MazeStep must be solvable ($world $difficulty ch$chapter ${scene.sceneId})",
                                    MiniGameBuildersPack4.isMazeSolvable(
                                        cols = m.gridCols,
                                        rows = m.gridRows,
                                        startCell = m.startCell,
                                        goalCell = m.goalCell,
                                        obstacles = m.obstacleCells
                                    )
                                )
                            }
                            is SceneMechanic.BalanceScale -> {
                                assertTrue("BalanceScale target must be positive", m.targetWeight > 0)
                                val weights = scene.props.map { m.itemWeights[it.id] ?: 0 }
                                assertTrue("All weights must be positive", weights.all { it > 0 })
                                val reachable = BooleanArray(m.targetWeight + 1)
                                reachable[0] = true
                                for (sum in 0..m.targetWeight) {
                                    if (!reachable[sum]) continue
                                    for (w in weights) {
                                        if (sum + w <= m.targetWeight) reachable[sum + w] = true
                                    }
                                }
                                assertTrue(
                                    "BalanceScale target ${m.targetWeight} unreachable from $weights ($world ch$chapter)",
                                    reachable[m.targetWeight]
                                )
                            }
                            is SceneMechanic.PairConnect -> {
                                assertEquals(
                                    "PairConnect left/right sizes must match ($world ch$chapter)",
                                    m.leftProps.size,
                                    m.rightProps.size
                                )
                                assertTrue("PairConnect must have at least 2 pairs", m.leftProps.size >= 2)
                                val rightIds = m.rightProps.map { it.id }.toSet()
                                val mappedRights = m.leftProps.mapNotNull { m.expectedRightIdByLeftId[it.id] }.toSet()
                                assertEquals(
                                    "PairConnect mapping must be a bijection ($world ch$chapter)",
                                    rightIds,
                                    mappedRights
                                )
                            }
                            is SceneMechanic.PatternComplete -> {
                                assertTrue("PatternComplete sequence must have >= 4 props", m.sequenceProps.size >= 4)
                                val targets = scene.props.count { it.isTarget }
                                assertEquals(
                                    "PatternComplete must have strictly 1 target choice ($world ch$chapter)",
                                    1,
                                    targets
                                )
                            }
                            else -> Unit
                        }
                    }
                }
            }
        }
    }

    @Test
    fun stickerCatalogHasFortyWorldThemedStickers() {
        assertTrue("Expected at least 40 stickers", StickerCatalog.all.size >= 40)
        assertEquals("Sticker IDs must be unique", StickerCatalog.all.size, StickerCatalog.all.map { it.id }.toSet().size)
        for (world in StoryWorldId.entries) {
            assertTrue(
                "World $world must have at least 4 stickers",
                StickerCatalog.all.count { it.worldId == world } >= 4
            )
        }
    }

    @Test
    fun audioStoriesCatalogIsCompleteMultilingualAndWorldThemed() {
        val stories = AudioStoryCatalog.stories
        assertTrue("Expected at least 12 listenable audio stories", stories.size >= 12)
        assertEquals("Audio story IDs must be unique", stories.size, stories.map { it.id }.toSet().size)

        stories.forEach { story ->
            assertTrue("Story ${story.id} must have at least 4 pages", story.pages.size >= 4)
            assertTrue("Story ${story.id} must have positive duration", story.durationMinutes >= 1)
            val allowed = StoryVocabulary.allowedKindsForWorld(story.worldId)
            assertTrue(
                "Cover prop ${story.coverProp.visualKind} must belong to ${story.worldId}",
                story.coverProp.visualKind in allowed
            )
            for (lang in AppLanguage.entries) {
                assertTrue("Title blank for ${story.id} ($lang)", story.title.get(lang).isNotBlank())
                assertTrue("Synopsis blank for ${story.id} ($lang)", story.synopsis.get(lang).isNotBlank())
                assertTrue("Moral blank for ${story.id} ($lang)", story.moralTag.get(lang).isNotBlank())
                story.pages.forEachIndexed { idx, page ->
                    assertTrue(
                        "Page $idx text blank for ${story.id} ($lang)",
                        page.text.get(lang).isNotBlank()
                    )
                }
            }
            story.pages.forEachIndexed { idx, page ->
                page.prop?.let { prop ->
                    assertTrue(
                        "Page $idx prop ${prop.visualKind} must belong to ${story.worldId}",
                        prop.visualKind in allowed
                    )
                }
            }
        }
    }
}
