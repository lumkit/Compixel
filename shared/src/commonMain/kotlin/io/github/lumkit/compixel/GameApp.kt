package io.github.lumkit.compixel

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import io.github.lumkit.compixel.common.Screen
import io.github.lumkit.compixel.core.input.InputState
import io.github.lumkit.compixel.core.input.Key
import io.github.lumkit.compixel.event.VirtualGameButtonState
import io.github.lumkit.compixel.navigation.GameWindows
import io.github.lumkit.compixel.navigation.LocalScreenNavBackStack
import io.github.lumkit.compixel.screen.splash.SplashScreen
import io.github.lumkit.compixel.window.CompixelConst

@Composable
fun GameApp() {

    GameWindows {
        val backStack = LocalScreenNavBackStack.current
        val inputState = remember { InputState() }

        NavDisplay(
            modifier = Modifier.fillMaxSize(),
            backStack = backStack,
            transitionSpec = { fadeIn(tween(1000)).togetherWith(fadeOut(tween(1000))) },
            entryProvider = entryProvider {
                entry<Screen.Splash> {
                    SplashScreen()
                }

                entry<Screen.Login> {
                    Box(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        // 游戏窗口
                        App(inputState)

                        if (CompixelConst.platform in listOf(CompixelConst.Platform.Android, CompixelConst.Platform.IOS)) {
                            // 游戏控制UI
                            GameControl(inputState)
                        }
                    }
                }
            }
        )
    }
}

@Composable
private fun BoxScope.GameControl(inputState: InputState) {
    Row(
        modifier = Modifier.align(Alignment.BottomStart)
            .padding(56.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        GameButton("左", Key.A, inputState)
        GameButton("右", Key.D, inputState)
    }

    Box(
        modifier = Modifier.align(Alignment.BottomEnd)
            .padding(56.dp)
    ) {
        GameButton("跳", Key.SPACE, inputState)
    }
}

@Composable
private fun GameButton(
    label: String,
    key: Key,
    inputState: InputState,
) {
    val buttonState = remember(key, inputState) {
        VirtualGameButtonState(key, inputState)
    }

    DisposableEffect(buttonState) {
        onDispose {
            buttonState.releaseAll()
        }
    }

    Box(
        modifier = Modifier.size(56.dp)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = .8f))
            .pointerInput(buttonState) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent()
                        for (change in event.changes) {
                            val pointerId = change.id.value
                            if (!change.previousPressed && change.pressed) {
                                buttonState.onPointerPressed(pointerId)
                            } else if (change.previousPressed && !change.pressed) {
                                buttonState.onPointerReleased(pointerId)
                            }
                        }
                    }
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Text(label)
    }
}
