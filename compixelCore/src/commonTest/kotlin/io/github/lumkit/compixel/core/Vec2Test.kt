package io.github.lumkit.compixel.core

import io.github.lumkit.compixel.core.math.Vec2
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class Vec2Test {

    @Test
    fun addition() {
        val a = Vec2(1f, 2f)
        val b = Vec2(3f, 4f)
        assertEquals(Vec2(4f, 6f), a + b)
    }

    @Test
    fun subtraction() {
        val a = Vec2(5f, 7f)
        val b = Vec2(2f, 3f)
        assertEquals(Vec2(3f, 4f), a - b)
    }

    @Test
    fun scalarMultiplication() {
        val v = Vec2(3f, 4f)
        assertEquals(Vec2(6f, 8f), v * 2f)
    }

    @Test
    fun scalarDivision() {
        val v = Vec2(6f, 8f)
        assertEquals(Vec2(3f, 4f), v / 2f)
    }

    @Test
    fun length() {
        val v = Vec2(3f, 4f)
        assertEquals(5f, v.length())
    }

    @Test
    fun normalized() {
        val v = Vec2(3f, 4f).normalized()
        val len = v.length()
        assertTrue(len > 0.999f && len < 1.001f)
    }

    @Test
    fun dot() {
        val a = Vec2(1f, 0f)
        val b = Vec2(0f, 1f)
        assertEquals(0f, a.dot(b))
    }

    @Test
    fun zeroNormalized() {
        assertEquals(Vec2.ZERO, Vec2.ZERO.normalized())
    }
}
