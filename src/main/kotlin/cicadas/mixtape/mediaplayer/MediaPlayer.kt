package cicadas.mixtape.mediaplayer

import java.io.File

object MediaPlayer {
    init {
         javaClass.classLoader.getResourceAsStream("mediaplayer-native.dll").use {
             val bytes = it.readAllBytes()
             val file = File.createTempFile("mediaplayer-native", ".dll")
             file.writeBytes(bytes)
             System.load(file.absolutePath)
         }

//        System.load("D:\\projects\\mediaplayer-native\\cmake-build-release\\mediaplayer_native.dll")
    }

    @JvmStatic
    external fun getSession(): MediaSession?
}