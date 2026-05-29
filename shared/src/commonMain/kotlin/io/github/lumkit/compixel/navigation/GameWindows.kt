package io.github.lumkit.compixel.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.savedstate.serialization.SavedStateConfiguration
import io.github.lumkit.compixel.common.Screen
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

@OptIn(ExperimentalSerializationApi::class)
private val config = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclassesOfSealed<Screen>()
        }
    }
}

val LocalScreenNavBackStack = staticCompositionLocalOf<NavBackStack<NavKey>> { error("No screen nav back stack found.") }

@Composable
fun GameWindows(
    content: @Composable () -> Unit
) {
    val backStack = rememberNavBackStack(config, Screen.Splash)

    CompositionLocalProvider(
        LocalScreenNavBackStack provides backStack
    ) {
        content()
    }
}
