package com.nuvio.app.features.updater

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class StandaloneAndroidReleaseSourceTest {
    @Test
    fun fullDistributionUsesTheIndependentAndroidRepository() {
        val source = AppUpdaterPlatform.releaseSource
        assertEquals("starlit-tv", source.owner)
        assertEquals("starlit-android", source.repo)
        assertTrue(source.fallbackRepositories.isEmpty())
        assertTrue(AppUpdaterPlatform.installsUpdatesInApp)
    }
}
