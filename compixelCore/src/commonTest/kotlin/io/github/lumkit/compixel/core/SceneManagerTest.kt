package io.github.lumkit.compixel.core

import io.github.lumkit.compixel.core.scene.Scene
import io.github.lumkit.compixel.core.scene.SceneManager
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class SceneManagerTest {

    private class TrackingScene : Scene() {
        var entered = false
        var exited = false
        var paused = false
        var resumed = false

        override fun onEnter() { entered = true }
        override fun onExit() { exited = true }
        override fun onPause() { paused = true }
        override fun onResume() { resumed = true }
    }

    @Test
    fun pushCallsOnEnter() {
        val mgr = SceneManager()
        val scene = TrackingScene()
        mgr.push(scene)
        assertTrue(scene.entered)
        assertEquals(scene, mgr.currentScene)
    }

    @Test
    fun pushPausesPrevious() {
        val mgr = SceneManager()
        val first = TrackingScene()
        val second = TrackingScene()
        mgr.push(first)
        mgr.push(second)
        assertTrue(first.paused)
        assertTrue(second.entered)
        assertEquals(second, mgr.currentScene)
    }

    @Test
    fun popCallsOnExitAndResumes() {
        val mgr = SceneManager()
        val first = TrackingScene()
        val second = TrackingScene()
        mgr.push(first)
        mgr.push(second)
        val popped = mgr.pop()
        assertEquals(second, popped)
        assertTrue(second.exited)
        assertTrue(first.resumed)
        assertEquals(first, mgr.currentScene)
    }

    @Test
    fun popEmptyReturnsNull() {
        val mgr = SceneManager()
        assertNull(mgr.pop())
    }

    @Test
    fun replaceExitsOldEntersNew() {
        val mgr = SceneManager()
        val first = TrackingScene()
        val second = TrackingScene()
        mgr.push(first)
        mgr.replace(second)
        assertTrue(first.exited)
        assertTrue(second.entered)
        assertEquals(second, mgr.currentScene)
        assertEquals(1, mgr.size)
    }

    @Test
    fun currentSceneNullWhenEmpty() {
        val mgr = SceneManager()
        assertNull(mgr.currentScene)
    }
}
