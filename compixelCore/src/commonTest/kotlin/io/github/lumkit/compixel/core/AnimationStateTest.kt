package io.github.lumkit.compixel.core

import io.github.lumkit.compixel.core.animation.Animation
import io.github.lumkit.compixel.core.animation.AnimationFrame
import io.github.lumkit.compixel.core.animation.AnimationState
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AnimationStateTest {

    private fun makeFrames(count: Int, duration: Float = 0.1f) =
        List(count) { AnimationFrame(it * 32, 0, 32, 32, duration) }

    @Test
    fun advancesToNextFrame() {
        val anim = Animation(makeFrames(3), loop = false)
        val state = AnimationState(anim)
        state.reset()

        assertEquals(0, state.currentFrameIndex)
        state.update(0.1f)
        assertEquals(1, state.currentFrameIndex)
    }

    @Test
    fun loopsBackToStart() {
        val anim = Animation(makeFrames(2, 0.1f), loop = true)
        val state = AnimationState(anim)
        state.reset()

        state.update(0.1f) // frame 1
        state.update(0.1f) // loops to frame 0
        assertEquals(0, state.currentFrameIndex)
        assertFalse(state.isFinished)
    }

    @Test
    fun nonLoopFinishes() {
        val anim = Animation(makeFrames(2, 0.1f), loop = false)
        val state = AnimationState(anim)
        state.reset()

        state.update(0.1f) // frame 1
        state.update(0.1f) // end
        assertTrue(state.isFinished)
        assertEquals(1, state.currentFrameIndex)
    }

    @Test
    fun resetClearsState() {
        val anim = Animation(makeFrames(3, 0.1f), loop = false)
        val state = AnimationState(anim)
        state.reset()
        state.update(0.2f)
        state.reset()
        assertEquals(0, state.currentFrameIndex)
        assertEquals(0f, state.elapsed)
        assertFalse(state.isFinished)
    }

    @Test
    fun partialFrameTime() {
        val anim = Animation(makeFrames(3, 0.1f), loop = false)
        val state = AnimationState(anim)
        state.reset()

        state.update(0.05f)
        assertEquals(0, state.currentFrameIndex)
        state.update(0.05f)
        assertEquals(1, state.currentFrameIndex)
    }
}
