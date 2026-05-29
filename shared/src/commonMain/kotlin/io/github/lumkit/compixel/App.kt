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
import io.github.lumkit.compixel.core.physics.Collider
import io.github.lumkit.compixel.core.physics.ColliderComponent
import io.github.lumkit.compixel.core.physics.PhysicsWorld
import io.github.lumkit.compixel.core.physics.RigidBodyComponent
import io.github.lumkit.compixel.core.render.RenderCommand
import io.github.lumkit.compixel.core.render.RenderFrame
import io.github.lumkit.compixel.core.scene.Component
import io.github.lumkit.compixel.core.scene.Entity
import io.github.lumkit.compixel.core.scene.Scene
import io.github.lumkit.compixel.core.scene.SceneManager
import io.github.lumkit.compixel.window.CompixelSurface

class PlayerControlComponent(
    private val speed: Float = 300f,
    private val input: InputState
) : Component {
    private val rb get() = _entity?.getComponent<RigidBodyComponent>()
    private var _entity: Entity? = null
    private var onGround = false

    override fun update(entity: Entity, dt: Float) {

        _entity = entity

        val body = rb ?: return

        // 先做落地检测
        if (entity.y >= 400f && body.velocity.y >= 0f) {

            entity.y = 400f

            body.velocity = Vec2(
                body.velocity.x,
                0f
            )

            onGround = true
        } else {
            onGround = false
        }

        // 左右移动
        var dx = 0f

        if (input.isKeyDown(Key.A) || input.isKeyDown(Key.LEFT)) {
            dx -= 1f
        }

        if (input.isKeyDown(Key.D) || input.isKeyDown(Key.RIGHT)) {
            dx += 1f
        }

        body.velocity = Vec2(
            dx * speed,
            body.velocity.y
        )

        // 跳跃
        val jumpPressed =
            input.isKeyJustPressed(Key.W) ||
                    input.isKeyJustPressed(Key.UP) ||
                    input.isKeyJustPressed(Key.SPACE)

        if (jumpPressed && onGround) {

            body.velocity = Vec2(
                body.velocity.x,
                -500f
            )

            onGround = false
        }
    }

    override fun render(entity: Entity, frame: RenderFrame) {
        frame.submit(RenderCommand.DrawRect(entity.x - 25f, entity.y - 50f, 50f, 50f, 0xFF_FFC107))
    }
}

class CameraFollowComponent(
    private val camera: Camera2D,
    private val smoothing: Float = 5f
) : Component {
    override fun update(entity: Entity, dt: Float) {
        val target = Vec2(entity.x, entity.y)
        val diff = target - camera.position
        camera.position += diff * (smoothing * dt).coerceAtMost(1f)
    }
}

class ColorFlashComponent(
    private val normalColor: Long = 0xFF_42A5F5,
    private val flashColor: Long = 0xFF_FF5722,
    private val width: Float = 80f,
    private val height: Float = 80f
) : Component {
    private var flashTimer = 0f

    fun flash() { flashTimer = 0.3f }

    override fun update(entity: Entity, dt: Float) {
        if (flashTimer > 0f) flashTimer -= dt
    }

    override fun render(entity: Entity, frame: RenderFrame) {
        val color = if (flashTimer > 0f) flashColor else normalColor
        frame.submit(RenderCommand.DrawRect(entity.x, entity.y, width, height, color))
    }
}

class PauseOverlayComponent(
    private val sceneManager: SceneManager,
    private val input: InputState
) : Component {
    override fun update(entity: Entity, dt: Float) {
        if (input.isKeyJustPressed(Key.ESCAPE)) {
            sceneManager.pop()
        }
    }

    override fun render(entity: Entity, frame: RenderFrame) {
        frame.submit(RenderCommand.Clear(0xCC_000000))
        frame.submit(RenderCommand.DrawRect(300f, 250f, 200f, 100f, 0xFF_333333))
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

class PauseKeyComponent(
    private val input: InputState,
    private val sceneManager: SceneManager
) : Component {
    override fun update(entity: Entity, dt: Float) {
        if (input.isKeyJustPressed(Key.ESCAPE)) {
            val pauseScene = Scene()
            pauseScene.addEntity(Entity().apply {
                addComponent(PauseOverlayComponent(sceneManager, input))
            })
            sceneManager.push(pauseScene)
        }
    }
}

@Composable
fun App(
    inputState: InputState? = null
) {
    val camera = remember { Camera2D() }
    val gameLoop = remember {
        val input = inputState ?: InputState()
        val physicsWorld = PhysicsWorld()
        val sceneManager = SceneManager()

        val gameScene = Scene()
        gameScene.addEntity(Entity().apply {
            addComponent(BackgroundComponent())
            addComponent(GridComponent())
        })

        val obstacle1 = Entity().apply {
            x = -200f; y = 350f
            val flash = ColorFlashComponent(width = 80f, height = 80f)
            addComponent(flash)
            addComponent(ColliderComponent(
                collider = Collider.Box(width = 80f, height = 80f),
                onCollision = { _, _ -> flash.flash() }
            ))
        }
        gameScene.addEntity(obstacle1)

        val obstacle2 = Entity().apply {
            x = 200f; y = 300f
            val flash = ColorFlashComponent(
                width = 60f, height = 60f,
                normalColor = 0xFF_66BB6A, flashColor = 0xFF_FFEB3B
            )
            addComponent(flash)
            addComponent(ColliderComponent(
                collider = Collider.Box(width = 60f, height = 60f),
                onCollision = { _, _ -> flash.flash() }
            ))
        }
        gameScene.addEntity(obstacle2)

        gameScene.addEntity(Entity().apply {
            x = 0f; y = 300f
            addComponent(PlayerControlComponent(input = input))
            addComponent(CameraFollowComponent(camera = camera))
            addComponent(RigidBodyComponent(gravityScale = 1f))
            addComponent(ColliderComponent(
                collider = Collider.Box(offsetX = -25f, offsetY = -50f, width = 50f, height = 50f)
            ))
        })

        gameScene.addEntity(Entity().apply {
            addComponent(PauseKeyComponent(input, sceneManager))
        })

        sceneManager.push(gameScene)

        GameLoop(
            input = input,
            physicsWorld = physicsWorld,
            sceneManager = sceneManager
        )
    }

    CompixelSurface(
        gameLoop = gameLoop,
        camera = camera,
        modifier = Modifier.fillMaxSize()
    )
}
