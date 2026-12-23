package cicadas.mixtape.mediaplayer

data class MediaSession(
    val author: String,
    val track: String,
    val source: String,
    val thumbnail: ByteArray,
    val status: MediaStatus,
    val repeat: MediaRepeat,
    val endTime: Long, // В миллисекундах
    val currentTime: Long, // В миллисекундах
    val shuffle: Boolean,
) {
    val displayName get() = if (track.contains(" - ")) {
        track
    } else {
        "$author - $track"
    }

    external fun play()
    external fun next()
    external fun previous()
    external fun stop()
    external fun pause()
    external fun changeRepeat(repeat: MediaRepeat)
    external fun changeShuffle(shuffle: Boolean)
    external fun changeTime(seconds: Long)

    override fun toString() = "author=$author; track=$track; source=$source; status=$status; repeat=$repeat; endTime=$endTime; currentTime=$currentTime; shuffle=$shuffle"

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass || other !is MediaSession) return false
        if (author != other.author) return false
        if (track != other.track) return false
        if (source != other.source) return false
        if (!thumbnail.contentEquals(other.thumbnail)) return false
        if (status != other.status) return false
        if (repeat != other.repeat) return false
        if (endTime != other.endTime) return false
        if (currentTime != other.currentTime) return false
        if (shuffle != other.shuffle) return false
        return true
    }

    override fun hashCode(): Int {
        var result = author.hashCode()
        result = 31 * result + track.hashCode()
        result = 31 * result + source.hashCode()
        result = 31 * result + thumbnail.contentHashCode()
        result = 31 * result + status.hashCode()
        result = 31 * result + repeat.hashCode()
        result = 31 * result + endTime.hashCode()
        result = 31 * result + currentTime.hashCode()
        result = 31 * result + shuffle.hashCode()
        return result
    }
}