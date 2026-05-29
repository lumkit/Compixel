package io.github.lumkit.compixel.window

object CompixelConst {

    val platform: Platform
        get() = getPlatform()

    enum class Platform {
        Android,
        IOS,
        Desktop,
        Unsupported
    }
}

internal expect fun getPlatform(): CompixelConst.Platform