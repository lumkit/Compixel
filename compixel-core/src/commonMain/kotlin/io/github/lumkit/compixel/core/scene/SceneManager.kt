package io.github.lumkit.compixel.core.scene

import io.github.lumkit.compixel.core.render.RenderFrame

class SceneManager {
    private val stack = mutableListOf<Scene>()

    val currentScene: Scene? get() = stack.lastOrNull()

    fun push(scene: Scene) {
        stack.lastOrNull()?.onPause()
        stack.add(scene)
        scene.onEnter()
    }

    fun pop(): Scene? {
        if (stack.isEmpty()) return null
        val removed = stack.removeLast()
        removed.onExit()
        stack.lastOrNull()?.onResume()
        return removed
    }

    fun replace(scene: Scene) {
        if (stack.isNotEmpty()) {
            stack.removeLast().onExit()
        }
        stack.add(scene)
        scene.onEnter()
    }

    fun update(dt: Float) {
        currentScene?.update(dt)
    }

    fun render(frame: RenderFrame) {
        currentScene?.render(frame)
    }

    val size: Int get() = stack.size
}
