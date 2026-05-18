package io.github.lumkit.compixel

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import io.github.lumkit.compixel.core.camera.Camera2D
import io.github.lumkit.compixel.core.input.InputState
import io.github.lumkit.compixel.core.input.Key
import io.github.lumkit.compixel.core.loop.GameLoop
import io.github.lumkit.compixel.core.math.Vec2
import io.github.lumkit.compixel.core.render.RenderCommand
import io.github.lumkit.compixel.core.render.RenderFrame
import io.github.lumkit.compixel.core.scene.Component
import io.github.lumkit.compixel.core.scene.Entity
import io.github.lumkit.compixel.core.scene.Scene
import io.github.lumkit.compixel.engine.CompixelSurface

class PlayerControlComponent(
    private val speed: Float = 300f,
    private val input: InputState
) : Component {
    override fun update(entity: Entity, dt: Float) {
        var dx = 0f
        var dy = 0f
        if (input.isKeyDown(Key.W) || input.isKeyDown(Key.UP)) dy -= 1f
        if (input.isKeyDown(Key.S) || input.isKeyDown(Key.DOWN)) dy += 1f
        if (input.isKeyDown(Key.A) || input.isKeyDown(Key.LEFT)) dx -= 1f
        if (input.isKeyDown(Key.D) || input.isKeyDown(Key.RIGHT)) dx += 1f
        val dir = Vec2(dx, dy)
        val move = if (dir.length() > 0f) dir.normalized() * (speed * dt) else Vec2.ZERO
        entity.x += move.x
        entity.y += move.y
    }

    override fun render(entity: Entity, frame: RenderFrame) {
        frame.submit(RenderCommand.DrawRect(entity.x - 25f, entity.y - 25f, 50f, 50f, 0xFF_FFC107))
    }
}

class CameraFollowComponent(
    private val camera: Camera2D,
    private val smoothing: Float = 5f
) : Component {
    override fun update(entity: Entity, dt: Float) {
        val target = Vec2(entity.x, entity.y)
        val diff = target - camera.position
        camera.position = camera.position + diff * (smoothing * dt).coerceAtMost(1f)
    }
}

class BouncingRectComponent(
    private val width: Float = 80f,
    private val height: Float = 80f,
    private val color: Long = 0xFF_42A5F5,
    private val boundsWidth: Float = 2000f,
    private val boundsHeight: Float = 2000f
) : Component {
    private var vx = 200f
    private var vy = 150f

    override fun update(entity: Entity, dt: Float) {
        entity.x += vx * dt
        entity.y += vy * dt
        if (entity.x < -boundsWidth / 2) { entity.x = -boundsWidth / 2; vx = -vx }
        if (entity.y < -boundsHeight / 2) { entity.y = -boundsHeight / 2; vy = -vy }
        if (entity.x + width > boundsWidth / 2) { entity.x = boundsWidth / 2 - width; vx = -vx }
        if (entity.y + height > boundsHeight / 2) { entity.y = boundsHeight / 2 - height; vy = -vy }
    }

    override fun render(entity: Entity, frame: RenderFrame) {
        frame.submit(RenderCommand.DrawRect(entity.x, entity.y, width, height, color))
    }
}

class GridComponent(
    private val gridSize: Float = 100f,
    private val extent: Float = 1000f,
    private val color: Long = 0x40_FFFFFF
) : Component {
    override fun render(entity: Entity, frame: RenderFrame) {
        val start = -extent
        val end = extent
        var pos = start
        while (pos <= end) {
            frame.submit(RenderCommand.DrawLine(pos, start, pos, end, 1f, color))
            frame.submit(RenderCommand.DrawLine(start, pos, end, pos, 1f, color))
            pos += gridSize
        }
    }
}

class BackgroundComponent(private val color: Long = 0xFF_1A1A2E) : Component {
    override fun render(entity: Entity, frame: RenderFrame) {
        frame.submit(RenderCommand.Clear(color))
    }
}

@Composable
fun App() {
    val camera = remember { Camera2D() }
    val gameLoop = remember {
        val input = InputState()
        val scene = Scene()
        scene.addEntity(Entity().apply {
            addComponent(BackgroundComponent())
            addComponent(GridComponent())
        })
        scene.addEntity(Entity().apply {
            x = -200f; y = 100f
            addComponent(BouncingRectComponent(color = 0xFF_42A5F5))
        })
        scene.addEntity(Entity().apply {
            x = 300f; y = -200f
            addComponent(BouncingRectComponent(width = 50f, height = 50f, color = 0xFF_EF5350))
        })
        scene.addEntity(Entity().apply {
            x = 0f; y = 0f
            addComponent(PlayerControlComponent(input = input))
            addComponent(CameraFollowComponent(camera = camera))
        })
        GameLoop(scene, input)
    }

    CompixelSurface(
        gameLoop = gameLoop,
        camera = camera,
        modifier = Modifier.fillMaxSize()
    )
}
