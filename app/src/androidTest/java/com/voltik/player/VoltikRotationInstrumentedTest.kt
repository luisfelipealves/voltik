package com.voltik.player

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class VoltikRotationInstrumentedTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    @Test fun rotatingSettingsKeepsCurrentScreenAndExposesWideOptions() {
        val device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        try {
            compose.onNodeWithTag("settings-button").performClick()
            device.setOrientationLeft()
            compose.waitUntil(10_000) {
                compose.onAllNodesWithTag("landscape-settings-options").fetchSemanticsNodes().isNotEmpty()
            }
            compose.onNodeWithTag("landscape-settings-folders").assertIsDisplayed()
            compose.onNodeWithTag("landscape-settings-options").assertIsDisplayed()
        } finally {
            device.setOrientationNatural()
            device.unfreezeRotation()
        }
    }
}
