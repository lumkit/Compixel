package io.github.lumkit.compixel.core

import io.github.lumkit.compixel.core.physics.Collider
import io.github.lumkit.compixel.core.physics.CollisionUtil
import io.github.lumkit.compixel.core.scene.Entity
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class CollisionUtilTest {

    @Test
    fun boxVsBoxOverlapping() {
        val a = Entity().apply { x = 0f; y = 0f }
        val b = Entity().apply { x = 5f; y = 5f }
        val ca = Collider.Box(width = 10f, height = 10f)
        val cb = Collider.Box(width = 10f, height = 10f)
        assertTrue(CollisionUtil.check(a, ca, b, cb))
    }

    @Test
    fun boxVsBoxSeparated() {
        val a = Entity().apply { x = 0f; y = 0f }
        val b = Entity().apply { x = 20f; y = 0f }
        val ca = Collider.Box(width = 10f, height = 10f)
        val cb = Collider.Box(width = 10f, height = 10f)
        assertFalse(CollisionUtil.check(a, ca, b, cb))
    }

    @Test
    fun circleVsCircleOverlapping() {
        val a = Entity().apply { x = 0f; y = 0f }
        val b = Entity().apply { x = 5f; y = 0f }
        val ca = Collider.Circle(radius = 5f)
        val cb = Collider.Circle(radius = 5f)
        assertTrue(CollisionUtil.check(a, ca, b, cb))
    }

    @Test
    fun circleVsCircleSeparated() {
        val a = Entity().apply { x = 0f; y = 0f }
        val b = Entity().apply { x = 20f; y = 0f }
        val ca = Collider.Circle(radius = 5f)
        val cb = Collider.Circle(radius = 5f)
        assertFalse(CollisionUtil.check(a, ca, b, cb))
    }

    @Test
    fun boxVsCircleOverlapping() {
        val a = Entity().apply { x = 0f; y = 0f }
        val b = Entity().apply { x = 8f; y = 5f }
        val ca = Collider.Box(width = 10f, height = 10f)
        val cb = Collider.Circle(radius = 5f)
        assertTrue(CollisionUtil.check(a, ca, b, cb))
    }

    @Test
    fun boxVsCircleSeparated() {
        val a = Entity().apply { x = 0f; y = 0f }
        val b = Entity().apply { x = 20f; y = 20f }
        val ca = Collider.Box(width = 10f, height = 10f)
        val cb = Collider.Circle(radius = 3f)
        assertFalse(CollisionUtil.check(a, ca, b, cb))
    }

    @Test
    fun boxWithOffset() {
        val a = Entity().apply { x = 0f; y = 0f }
        val b = Entity().apply { x = 0f; y = 0f }
        val ca = Collider.Box(offsetX = 100f, offsetY = 100f, width = 10f, height = 10f)
        val cb = Collider.Box(offsetX = 0f, offsetY = 0f, width = 10f, height = 10f)
        assertFalse(CollisionUtil.check(a, ca, b, cb))
    }
}
