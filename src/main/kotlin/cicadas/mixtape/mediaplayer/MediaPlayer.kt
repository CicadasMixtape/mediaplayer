package cicadas.mixtape.mediaplayer

import java.io.File

object MediaPlayer {
    init {
        val test = System.getenv("TEST").toBooleanStrict()

        if (test) {
            System.load("D:\\projects\\mediaplayer-native\\cmake-build-release\\mediaplayer_native.dll")
        } else {
            javaClass.classLoader.getResourceAsStream("mediaplayer-native.dll")?.use {
                val bytes = it.readAllBytes()
                val file = File.createTempFile("mediaplayer-native", ".dll")
                file.writeBytes(bytes)
                System.load(file.absolutePath)
            }
        }
    }

    @JvmStatic
    external fun getSession(): MediaSession?
}