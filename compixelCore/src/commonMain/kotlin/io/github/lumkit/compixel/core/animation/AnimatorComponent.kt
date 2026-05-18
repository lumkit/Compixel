package io.github.lumkit.compixel.core.animation

import io.github.lumkit.compixel.core.render.RenderCommand
import io.github.lumkit.compixel.core.render.RenderFrame
import io.github.lumkit.compixel.core.resource.TextureHandle
import io.github.lumkit.compixel.core.scene.Component
import io.github.lumkit.compixel.core.scene.Entity

class AnimatorComponent(
    private val textureHandle: TextureHandle,
    var width: Float,
    var height: Float,
    private val animations: Map<String, Animation>
) : Component {
    private var state: AnimationState? = null
    var currentName: String = ""
        private set

    fun play(name: String) {
        if (name == currentName && state != null) return
        val anim = animations[name] ?: return
        currentName = name
        state = AnimationState(anim).also { it.reset() }
    }

    override fun update(entity: Entity, dt: Float) {
        state?.update(dt)
    }

    override fun render(entity: Entity, frame: RenderFrame) {
        val s = state ?: return
        val f = s.currentFrame()
        frame.submit(
            RenderCommand.DrawImage(
                textureHandle = textureHandle,
                x = entity.x,
                y = entity.y,
                width = width,
                height = height,
                srcX = f.srcX,
                srcY = f.srcY,
                srcWidth = f.srcWidth,
                srcHeight = f.srcHeight
            )
        )
    }
}
