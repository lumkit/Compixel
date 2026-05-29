package io.github.lumkit.compixel.event

import io.github.lumkit.compixel.core.input.InputState
import io.github.lumkit.compixel.core.input.Key

internal class VirtualGameButtonState(
    private val key: Key,
    private val inputState: InputState
) {
    private val activePointers = mutableSetOf<Long>()

    fun onPointerPressed(pointerId: Long) {
        val wasIdle = activePointers.isEmpty()
        activePointers.add(pointerId)
        if (wasIdle && activePointers.size == 1) {
            inputState.onKeyDown(key)
        }
    }

    fun onPointerReleased(pointerId: Long) {
        if (!activePointers.remove(pointerId)) {
            return
        }
        if (activePointers.isEmpty()) {
            inputState.onKeyUp(key)
        }
    }

    fun releaseAll() {
        if (activePointers.isEmpty()) {
            return
        }
        activePointers.clear()
        inputState.onKeyUp(key)
    }
}