package io.github.lumkit.compixel.core

import io.github.lumkit.compixel.core.input.InputState
import io.github.lumkit.compixel.core.input.Key
import io.github.lumkit.compixel.core.math.Vec2
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class InputStateTest {

    @Test
    fun keyDownAndUp() {
        val state = InputState()
        assertFalse(state.isKeyDown(Key.W))
        state.onKeyDown(Key.W)
        assertTrue(state.isKeyDown(Key.W))
        state.onKeyUp(Key.W)
        assertFalse(state.isKeyDown(Key.W))
    }

    @Test
    fun justPressedClearsAfterEndFrame() {
        val state = InputState()
        state.onKeyDown(Key.A)
        assertTrue(state.isKeyJustPressed(Key.A))
        state.endFrame()
        assertFalse(state.isKeyJustPressed(Key.A))
        assertTrue(state.isKeyDown(Key.A))
    }

    @Test
    fun justReleasedClearsAfterEndFrame() {
        val state = InputState()
        state.onKeyDown(Key.S)
        state.endFrame()
        state.onKeyUp(Key.S)
        assertTrue(state.isKeyJustReleased(Key.S))
        state.endFrame()
        assertFalse(state.isKeyJustReleased(Key.S))
    }

    @Test
    fun duplicateKeyDownDoesNotRetriggerJustPressed() {
        val state = InputState()
        state.onKeyDown(Key.D)
        state.endFrame()
        state.onKeyDown(Key.D)
        assertFalse(state.isKeyJustPressed(Key.D))
    }

    @Test
    fun pointerDownAndUp() {
        val state = InputState()
        assertFalse(state.isPointerDown)
        state.onPointerDown(Vec2(10f, 20f))
        assertTrue(state.isPointerDown)
        assertTrue(state.isPointerJustPressed())
        state.endFrame()
        assertFalse(state.isPointerJustPressed())
        state.onPointerUp(Vec2(10f, 20f))
        assertFalse(state.isPointerDown)
        assertTrue(state.isPointerJustReleased())
        state.endFrame()
        assertFalse(state.isPointerJustReleased())
    }

    @Test
    fun pointerPosition() {
        val state = InputState()
        state.onPointerMove(Vec2(100f, 200f))
        assertEquals(Vec2(100f, 200f), state.pointerPosition)
    }
}
