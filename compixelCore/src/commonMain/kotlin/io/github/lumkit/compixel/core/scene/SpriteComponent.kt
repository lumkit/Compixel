package io.github.lumkit.compixel.core.scene

import io.github.lumkit.compixel.core.render.RenderCommand
import io.github.lumkit.compixel.core.render.RenderFrame
import io.github.lumkit.compixel.core.resource.TextureHandle

class SpriteComponent(
    val textureHandle: TextureHandle,
    var width: Float,
    var height: Float,
    var srcX: Int = 0,
    var srcY: Int = 0,
    var srcWidth: Int = -1,
    var srcHeight: Int = -1
) : Component {
    override fun render(entity: Entity, frame: RenderFrame) {
        frame.submit(
            RenderCommand.DrawImage(
                textureHandle = textureHandle,
                x = entity.x,
                y = entity.y,
                width = width,
                height = height,
                srcX = srcX,
                srcY = srcY,
                srcWidth = srcWidth,
                srcHeight = srcHeight
            )
        )
    }
}
