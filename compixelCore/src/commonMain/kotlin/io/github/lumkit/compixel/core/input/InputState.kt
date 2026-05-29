package io.github.lumkit.compixel.core.input

import io.github.lumkit.compixel.core.math.Vec2

class InputState {
    private val keysDown = mutableSetOf<Key>()

    private val pendingPressed = mutableSetOf<Key>()
    private val pendingReleased = mutableSetOf<Key>()
    private val activePressed = mutableSetOf<Key>()
    private val activeReleased = mutableSetOf<Key>()

    var pointerPosition: Vec2 = Vec2.ZERO
        private set
    var isPointerDown: Boolean = false
        private set
    private var pendingPointerPressed = false
    private var pendingPointerReleased = false
    private var activePointerPressed = false
    private var activePointerReleased = false

    fun isKeyDown(key: Key): Boolean = key in keysDown
    fun isKeyJustPressed(key: Key): Boolean = key in activePressed
    fun isKeyJustReleased(key: Key): Boolean = key in activeReleased
    fun isPointerJustPressed(): Boolean = activePointerPressed
    fun isPointerJustReleased(): Boolean = activePointerReleased

    fun onKeyDown(key: Key) {
        if (key !in keysDown) {
            pendingPressed.add(key)
        }
        keysDown.add(key)
    }

    fun onKeyUp(key: Key) {
        if (key in keysDown) {
            pendingReleased.add(key)
        }
        keysDown.remove(key)
    }

    fun onPointerMove(position: Vec2) {
        pointerPosition = position
    }

    fun onPointerDown(position: Vec2) {
        pointerPosition = position
        if (!isPointerDown) {
            pendingPointerPressed = true
        }
        isPointerDown = true
    }

    fun onPointerUp(position: Vec2) {
        pointerPosition = position
        if (isPointerDown) {
            pendingPointerReleased = true
        }
        isPointerDown = false
    }

    fun beginUpdate() {
        activePressed.clear()
        activePressed.addAll(pendingPressed)
        activeReleased.clear()
        activeReleased.addAll(pendingReleased)
        pendingPressed.clear()
        pendingReleased.clear()

        activePointerPressed = pendingPointerPressed
        activePointerReleased = pendingPointerReleased
        pendingPointerPressed = false
        pendingPointerReleased = false
    }

    fun endUpdate() {
        activePressed.clear()
        activeReleased.clear()
        activePointerPressed = false
        activePointerReleased = false
    }

    fun endFrame() {
        beginUpdate()
    }
}
