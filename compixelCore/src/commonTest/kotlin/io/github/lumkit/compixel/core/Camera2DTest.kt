package io.github.lumkit.compixel.core

import io.github.lumkit.compixel.core.camera.Camera2D
import io.github.lumkit.compixel.core.math.Vec2
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class Camera2DTest {

    @Test
    fun worldToScreenAtOrigin() {
        val camera = Camera2D(position = Vec2.ZERO, zoom = 1f)
        val viewport = Vec2(800f, 600f)
        val screen = camera.worldToScreen(Vec2.ZERO, viewport)
        assertEquals(400f, screen.x)
        assertEquals(300f, screen.y)
    }

    @Test
    fun screenToWorldRoundTrip() {
        val camera = Camera2D(position = Vec2(100f, 50f), zoom = 2f)
        val viewport = Vec2(800f, 600f)
        val worldPoint = Vec2(200f, 150f)
        val screen = camera.worldToScreen(worldPoint, viewport)
        val backToWorld = camera.screenToWorld(screen, viewport)
        assertTrue(kotlin.math.abs(backToWorld.x - worldPoint.x) < 0.01f)
        assertTrue(kotlin.math.abs(backToWorld.y - worldPoint.y) < 0.01f)
    }

    @Test
    fun zoomAffectsViewBounds() {
        val camera = Camera2D(position = Vec2.ZERO, zoom = 2f)
        val viewport = Vec2(800f, 600f)
        val bounds = camera.getViewBounds(viewport)
        assertEquals(400f, bounds.width)
        assertEquals(300f, bounds.height)
    }

    @Test
    fun viewBoundsCenteredOnPosition() {
        val camera = Camera2D(position = Vec2(100f, 100f), zoom = 1f)
        val viewport = Vec2(400f, 300f)
        val bounds = camera.getViewBounds(viewport)
        assertEquals(-100f, bounds.x)
        assertEquals(-50f, bounds.y)
        assertEquals(400f, bounds.width)
        assertEquals(300f, bounds.height)
    }
}
