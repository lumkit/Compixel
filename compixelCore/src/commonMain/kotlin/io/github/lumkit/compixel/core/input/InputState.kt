package io.github.lumkit.compixel.core.input

import io.github.lumkit.compixel.core.math.Vec2

class InputState {
    private val keysDown = mutableSetOf<Key>()
    private val keysJustPressed = mutableSetOf<Key>()
    private val keysJustReleased = mutableSetOf<Key>()

    var pointerPosition: Vec2 = Vec2.ZERO
        private set
    var isPointerDown: Boolean = false
        private set
    private var pointerJustPressed = false
    private var pointerJustReleased = false

    fun isKeyDown(key: Key): Boolean = key in keysDown
    fun isKeyJustPressed(key: Key): Boolean = key in keysJustPressed
    fun isKeyJustReleased(key: Key): Boolean = key in keysJustReleased
    fun isPointerJustPressed(): Boolean = pointerJustPressed
    fun isPointerJustReleased(): Boolean = pointerJustReleased

    fun onKeyDown(key: Key) {
        if (key !in keysDown) {
            keysJustPressed.add(key)
        }
        keysDown.add(key)
    }

    fun onKeyUp(key: Key) {
        if (key in keysDown) {
            keysJustReleased.add(key)
        }
        keysDown.remove(key)
    }

    fun onPointerMove(position: Vec2) {
        pointerPosition = position
    }

    fun onPointerDown(position: Vec2) {
        pointerPosition = position
        if (!isPointerDown) {
            pointerJustPressed = true
        }
        isPointerDown = true
    }

    fun onPointerUp(position: Vec2) {
        pointerPosition = position
        if (isPointerDown) {
            pointerJustReleased = true
        }
        isPointerDown = false
    }

    fun endFrame() {
        keysJustPressed.clear()
        keysJustReleased.clear()
        pointerJustPressed = false
        pointerJustReleased = false
    }
}
