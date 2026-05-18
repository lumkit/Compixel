package io.github.lumkit.compixel.window

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.focusable
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import io.github.lumkit.compixel.core.camera.Camera2D
import io.github.lumkit.compixel.core.loop.GameLoop
import io.github.lumkit.compixel.core.render.RenderCommand

@Composable
fun CompixelSurface(
    gameLoop: GameLoop,
    modifier: Modifier = Modifier,
    camera: Camera2D? = null,
    textureManager: TextureManager? = null
) {
    var commands by remember { mutableStateOf(emptyList<RenderCommand>()) }
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(gameLoop) {
        while (true) {
            withFrameNanos { nanos ->
                commands = gameLoop.tick(nanos)
            }
        }
    }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Canvas(
        modifier = modifier
            .focusRequester(focusRequester)
            .focusable()
            .compixelInput(gameLoop.input)
    ) {
        if (camera != null) {
            val vpSize = size
            val offsetX = vpSize.width / 2f - camera.position.x * camera.zoom
            val offsetY = vpSize.height / 2f - camera.position.y * camera.zoom
            withTransform({
                translate(left = offsetX, top = offsetY)
                scale(scaleX = camera.zoom, scaleY = camera.zoom, pivot = Offset.Zero)
            }) {
                renderCommands(commands, textureManager)
            }
        } else {
            renderCommands(commands, textureManager)
        }
    }
}

private fun DrawScope.renderCommands(
    commands: List<RenderCommand>,
    textureManager: TextureManager?
) {
    for (cmd in commands) {
        when (cmd) {
            is RenderCommand.Clear -> {
                drawRect(
                    color = Color(cmd.color),
                    topLeft = Offset(-10000f, -10000f),
                    size = Size(20000f, 20000f)
                )
            }
            is RenderCommand.DrawRect -> {
                drawRect(
                    color = Color(cmd.color),
                    topLeft = Offset(cmd.x, cmd.y),
                    size = Size(cmd.width, cmd.height)
                )
            }
            is RenderCommand.DrawCircle -> {
                drawCircle(
                    color = Color(cmd.color),
                    radius = cmd.radius,
                    center = Offset(cmd.cx, cmd.cy)
                )
            }
            is RenderCommand.DrawLine -> {
                drawLine(
                    color = Color(cmd.color),
                    start = Offset(cmd.x1, cmd.y1),
                    end = Offset(cmd.x2, cmd.y2),
                    strokeWidth = cmd.strokeWidth
                )
            }
            is RenderCommand.DrawImage -> {
                val bitmap = textureManager?.get(cmd.textureHandle) ?: continue
                val srcW = if (cmd.srcWidth < 0) bitmap.width else cmd.srcWidth
                val srcH = if (cmd.srcHeight < 0) bitmap.height else cmd.srcHeight
                drawImage(
                    image = bitmap,
                    srcOffset = IntOffset(cmd.srcX, cmd.srcY),
                    srcSize = IntSize(srcW, srcH),
                    dstOffset = IntOffset(cmd.x.toInt(), cmd.y.toInt()),
                    dstSize = IntSize(cmd.width.toInt(), cmd.height.toInt())
                )
            }
        }
    }
}
