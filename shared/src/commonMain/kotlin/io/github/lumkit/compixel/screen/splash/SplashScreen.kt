package io.github.lumkit.compixel.screen.splash

import androidx.compose.animation.*
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import io.github.lumkit.compixel.common.Screen
import io.github.lumkit.compixel.navigation.LocalScreenNavBackStack
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
internal fun SplashScreen(
    viewModel: SplashViewModel = viewModel { SplashViewModel() }
) {
    val backStack = LocalScreenNavBackStack.current
    val loadingState by viewModel.loadingState
    val loadingProgress by viewModel.loadingProgress

    val bgColor by animateColorAsState(
        targetValue = if (!loadingState) Color.Black else Color.White,
        animationSpec = tween(durationMillis = 2500, easing = LinearOutSlowInEasing)
    )

    LaunchedEffect(Unit) {
        viewModel.load()
        delay(3000.milliseconds)
        backStack.add(Screen.Login)
        backStack.removeAll { it is Screen.Splash }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = bgColor
    ) {
        val bottomPadding = it.calculateBottomPadding()

        Box(
            modifier = Modifier.padding(bottom = bottomPadding)
                .padding(horizontal = 16.dp)
                .fillMaxSize()
        ) {

            AnimatedContent(
                targetState = loadingState,
                modifier = Modifier.fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 32.dp),
                transitionSpec = { fadeIn().togetherWith(fadeOut()) }
            ) {state ->
                if (!state) {
                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth(),
                        progress = {
                            loadingProgress
                        },
                        gapSize = 0.dp,
                    )
                }
            }

            AnimatedContent(
                targetState = loadingState,
                modifier = Modifier.align(Alignment.Center),
                transitionSpec = { fadeIn(tween(durationMillis = 2000)).togetherWith(fadeOut(tween(durationMillis = 2000))) }
            ) {state ->
                if (state) {
                    Text(
                        text = "原神",
                        style = MaterialTheme.typography.headlineLarge,
                        color = Color.Black
                    )
                }
            }
        }
    }
}