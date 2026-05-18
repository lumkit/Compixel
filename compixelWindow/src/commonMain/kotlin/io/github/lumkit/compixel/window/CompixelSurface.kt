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
import io.github.lumkit.compixel.core.math.Vec2
import io.github.lumkit.compixel.core.render.RenderCommand

private data class FrameSnapshot(
    val commands: List<RenderCommand>,
    val cameraPosition: Vec2,
    val cameraZoom: Float
)

@Composable
fun CompixelSurface(
    gameLoop: GameLoop,
    modifier: Modifier = Modifier,
    camera: Camera2D? = null,
    textureManager: TextureManager? = null
) {
    var frame by remember {
        mutableStateOf(FrameSnapshot(emptyList(), camera?.position ?: Vec2.ZERO, camera?.zoom ?: 1f))
    }
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(gameLoop) {
        while (true) {
            withFrameNanos { nanos ->
                val cmds = gameLoop.tick(nanos)
                frame = FrameSnapshot(
                    commands = cmds,
                    cameraPosition = camera?.position ?: Vec2.ZERO,
                    cameraZoom = camera?.zoom ?: 1f
                )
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
        val snapshot = frame
        if (camera != null) {
            val vpSize = size
            val offsetX = vpSize.width / 2f - snapshot.cameraPosition.x * snapshot.cameraZoom
            val offsetY = vpSize.height / 2f - snapshot.cameraPosition.y * snapshot.cameraZoom
            withTransform({
                translate(left = offsetX, top = offsetY)
                scale(scaleX = snapshot.cameraZoom, scaleY = snapshot.cameraZoom, pivot = Offset.Zero)
            }) {
                renderCommands(snapshot.commands, textureManager)
            }
        } else {
            renderCommands(snapshot.commands, textureManager)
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
