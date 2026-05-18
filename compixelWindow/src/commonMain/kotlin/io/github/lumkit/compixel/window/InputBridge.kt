package io.github.lumkit.compixel.window

import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import io.github.lumkit.compixel.core.input.InputState
import io.github.lumkit.compixel.core.input.Key
import io.github.lumkit.compixel.core.math.Vec2
import androidx.compose.ui.input.key.Key as ComposeKey

fun Modifier.compixelInput(inputState: InputState): Modifier =
    this
        .onKeyEvent { event ->
            val mapped = mapComposeKey(event.key)
            if (mapped != Key.UNKNOWN) {
                when (event.type) {
                    KeyEventType.KeyDown -> inputState.onKeyDown(mapped)
                    KeyEventType.KeyUp -> inputState.onKeyUp(mapped)
                }
                true
            } else {
                false
            }
        }
        .pointerInput(Unit) {
            awaitPointerEventScope {
                while (true) {
                    val event = awaitPointerEvent()
                    val pos = event.changes.firstOrNull()?.position
                        ?: continue
                    val vec = Vec2(pos.x, pos.y)
                    when (event.type) {
                        PointerEventType.Press -> inputState.onPointerDown(vec)
                        PointerEventType.Release -> inputState.onPointerUp(vec)
                        PointerEventType.Move -> inputState.onPointerMove(vec)
                    }
                }
            }
        }

private fun mapComposeKey(composeKey: ComposeKey): Key = when (composeKey) {
    ComposeKey.W -> Key.W
    ComposeKey.A -> Key.A
    ComposeKey.S -> Key.S
    ComposeKey.D -> Key.D
    ComposeKey.Q -> Key.Q
    ComposeKey.E -> Key.E
    ComposeKey.R -> Key.R
    ComposeKey.F -> Key.F
    ComposeKey.Z -> Key.Z
    ComposeKey.X -> Key.X
    ComposeKey.C -> Key.C
    ComposeKey.V -> Key.V
    ComposeKey.DirectionUp -> Key.UP
    ComposeKey.DirectionDown -> Key.DOWN
    ComposeKey.DirectionLeft -> Key.LEFT
    ComposeKey.DirectionRight -> Key.RIGHT
    ComposeKey.Spacebar -> Key.SPACE
    ComposeKey.Enter -> Key.ENTER
    ComposeKey.Escape -> Key.ESCAPE
    ComposeKey.Tab -> Key.TAB
    ComposeKey.ShiftLeft -> Key.SHIFT_LEFT
    ComposeKey.ShiftRight -> Key.SHIFT_RIGHT
    ComposeKey.CtrlLeft -> Key.CTRL_LEFT
    ComposeKey.CtrlRight -> Key.CTRL_RIGHT
    ComposeKey.AltLeft -> Key.ALT_LEFT
    ComposeKey.AltRight -> Key.ALT_RIGHT
    ComposeKey.Zero -> Key.NUM_0
    ComposeKey.One -> Key.NUM_1
    ComposeKey.Two -> Key.NUM_2
    ComposeKey.Three -> Key.NUM_3
    ComposeKey.Four -> Key.NUM_4
    ComposeKey.Five -> Key.NUM_5
    ComposeKey.Six -> Key.NUM_6
    ComposeKey.Seven -> Key.NUM_7
    ComposeKey.Eight -> Key.NUM_8
    ComposeKey.Nine -> Key.NUM_9
    else -> Key.UNKNOWN
}
