package io.github.lumkit.compixel

import io.github.lumkit.compixel.core.input.InputState
import io.github.lumkit.compixel.core.input.Key
import io.github.lumkit.compixel.event.VirtualGameButtonState
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class VirtualGameButtonStateTest {

    @Test
    fun multiplePointersKeepButtonPressedUntilLastRelease() {
        val inputState = InputState()
        val buttonState = VirtualGameButtonState(Key.A, inputState)

        buttonState.onPointerPressed(pointerId = 1L)
        inputState.endFrame()
        assertTrue(inputState.isKeyDown(Key.A))
        assertTrue(inputState.isKeyJustPressed(Key.A))

        buttonState.onPointerPressed(pointerId = 2L)
        inputState.endFrame()
        assertTrue(inputState.isKeyDown(Key.A))
        assertFalse(inputState.isKeyJustPressed(Key.A))

        buttonState.onPointerReleased(pointerId = 1L)
        inputState.endFrame()
        assertTrue(inputState.isKeyDown(Key.A))
        assertFalse(inputState.isKeyJustReleased(Key.A))

        buttonState.onPointerReleased(pointerId = 2L)
        inputState.endFrame()
        assertFalse(inputState.isKeyDown(Key.A))
        assertTrue(inputState.isKeyJustReleased(Key.A))
    }
}
