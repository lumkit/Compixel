package io.github.lumkit.compixel.core.render

class RenderFrame {
    private val commands = mutableListOf<RenderCommand>()

    fun submit(command: RenderCommand) {
        commands.add(command)
    }

    fun clear() {
        commands.clear()
    }

    fun drain(): List<RenderCommand> {
        val snapshot = commands.toList()
        commands.clear()
        return snapshot
    }

    val size: Int get() = commands.size
}
