package io.github.lumkit.compixel.screen.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class SplashViewModel: ViewModel() {

    private val _loadingState = mutableStateOf(false)
    val loadingState: State<Boolean> = _loadingState

    private val _loadingProgress = mutableStateOf(0f)
    val loadingProgress: State<Float> = _loadingProgress

    private val loadAnimatable = Animatable(0f)

    suspend fun load() {
        if (_loadingState.value) {
            return
        }
        _loadingState.value = false
        loadAnimatable.animateTo(
            .3f,
            animationSpec = tween(2000, easing = FastOutSlowInEasing)
        ) {
            _loadingProgress.value = value
        }
        delay(1000.milliseconds)
        loadAnimatable.animateTo(
            .8f,
            animationSpec = tween(3000, easing = LinearOutSlowInEasing)
        ) {
            _loadingProgress.value = value
        }
        delay(1000.milliseconds)
        loadAnimatable.animateTo(
            1f,
            animationSpec = tween(1000, easing = FastOutSlowInEasing)
        ) {
            _loadingProgress.value = value
        }
        _loadingState.value = true
    }
}