package com.acadbei.beyauto.data

import android.content.Context
import android.media.AudioManager
import android.media.MediaPlayer
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MediaManager @Inject constructor(
    private val context: Context
) {

    private var mediaPlayer: MediaPlayer? = null
    private var audioManager: AudioManager? = null
    private var currentTrackIndex = 0
    private var tracks = mutableListOf<String>()

    init {
        audioManager = context.getSystemService(Context.AUDIO_SERVICE) as? AudioManager
    }

    fun play() {
        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer()
        }
        mediaPlayer?.start()
    }

    fun pause() {
        mediaPlayer?.pause()
    }

    fun stop() {
        mediaPlayer?.stop()
    }

    fun next() {
        if (tracks.isNotEmpty()) {
            currentTrackIndex = (currentTrackIndex + 1) % tracks.size
            loadTrack(tracks[currentTrackIndex])
            play()
        }
    }

    fun previous() {
        if (tracks.isNotEmpty()) {
            currentTrackIndex = if (currentTrackIndex > 0) currentTrackIndex - 1 else tracks.size - 1
            loadTrack(tracks[currentTrackIndex])
            play()
        }
    }

    private fun loadTrack(trackPath: String) {
        try {
            mediaPlayer?.reset()
            mediaPlayer?.setDataSource(trackPath)
            mediaPlayer?.prepare()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun setVolume(volume: Int) {
        val max = audioManager?.getStreamMaxVolume(AudioManager.STREAM_MUSIC) ?: 15
        audioManager?.setStreamVolume(AudioManager.STREAM_MUSIC, volume.coerceIn(0, max), 0)
    }

    fun getCurrentVolume(): Int {
        return audioManager?.getStreamVolume(AudioManager.STREAM_MUSIC) ?: 0
    }

    fun loadPlaylist(tracks: List<String>) {
        this.tracks = tracks.toMutableList()
        if (tracks.isNotEmpty()) {
            currentTrackIndex = 0
            loadTrack(tracks[0])
        }
    }

    fun cleanup() {
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
