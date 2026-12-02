package cicadas.mixtape.mediaplayer

import java.io.File

fun main() {
    while (true) {
        val session = MediaPlayer.getSession() ?: break
        println(session)

        val thumbnail = File("thumbnail.png")
        thumbnail.writeBytes(session.thumbnail)
    }
}