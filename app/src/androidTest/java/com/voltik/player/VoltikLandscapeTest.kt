package com.voltik.player

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.voltik.player.ui.UiActions
import com.voltik.player.ui.UiAlbum
import com.voltik.player.ui.UiFolder
import com.voltik.player.ui.UiPlayer
import com.voltik.player.ui.UiSong
import com.voltik.player.ui.VoltikApp
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class VoltikLandscapeTest {
    @get:Rule val compose = createComposeRule()
    private val album = UiAlbum("one", "Wide album", "Artist", listOf(UiSong("content://one", "Track", "Artist")), false)
    private val actions = UiActions({}, {}, {}, { _, _ -> }, { _, _ -> }, {}, {}, {}, {}, {}, {}, {})

    @Test fun wideAlbumKeepsCoverBesideTrackListAndPlayerBesideVisual() {
        compose.setContent {
            LandscapeViewport {
                VoltikApp(listOf(album), listOf(UiFolder("folder", "Music")), UiPlayer(title = "Track", artist = "Artist"), false, false, null, actions)
            }
        }
        compose.onNodeWithTag("album-one").performClick()
        val art = compose.onNodeWithTag("landscape-album-art").fetchSemanticsNode().boundsInRoot
        val tracks = compose.onNodeWithTag("landscape-album-tracks").fetchSemanticsNode().boundsInRoot
        assertTrue("tracks should be beside artwork", tracks.left >= art.right)
        compose.onNodeWithTag("album-play").performClick()
        val visual = compose.onNodeWithTag("visual-surface").fetchSemanticsNode().boundsInRoot
        val controls = compose.onNodeWithTag("landscape-player-panel").fetchSemanticsNode().boundsInRoot
        assertTrue("controls should be beside visual", controls.left >= visual.center.x)
        compose.onNodeWithTag("player-screen").assertIsDisplayed()
    }

    @Test fun wideSettingsKeepsFoldersAndScreenOptionVisible() {
        compose.setContent {
            LandscapeViewport {
                VoltikApp(listOf(album), listOf(UiFolder("folder", "Music")), UiPlayer(), false, false, null, actions)
            }
        }
        compose.onNodeWithTag("settings-button").performScrollTo().performClick()
        compose.onNodeWithTag("landscape-settings-folders").assertIsDisplayed()
        compose.onNodeWithTag("landscape-settings-options").assertIsDisplayed()
    }
}

@Composable
private fun LandscapeViewport(content: @Composable () -> Unit) {
    BoxWithConstraints {
        val deviceDensity = LocalDensity.current
        val scale = minOf(maxWidth / 800.dp, maxHeight / 400.dp)
        CompositionLocalProvider(LocalDensity provides Density(deviceDensity.density * scale, deviceDensity.fontScale)) {
            Box(Modifier.size(800.dp, 400.dp)) { content() }
        }
    }
}
