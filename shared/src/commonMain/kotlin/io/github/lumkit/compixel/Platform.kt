package io.github.lumkit.compixel

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform