package com.acadbei.beyauto.ui.viewmodel

import android.content.Context
import android.media.AudioManager
import androidx.lifecycle.ViewModel
import com.acadbei.beyauto.data.BluetoothManager
import com.acadbei.beyauto.data.MediaManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val bluetoothManager: BluetoothManager,
    private val mediaManager: MediaManager
) : ViewModel() {

    private val _bluetoothState = MutableStateFlow("Uzilgan")
    val bluetoothState: StateFlow<String> = _bluetoothState

    private val _currentTrack = MutableStateFlow("Hech qanday qo'shiq yo'q")
    val currentTrack: StateFlow<String> = _currentTrack

    private val _currentVolume = MutableStateFlow(50)
    val currentVolume: StateFlow<Int> = _currentVolume

    private var audioManager: AudioManager? = null

    fun initializeBluetooth(context: Context) {
        bluetoothManager.initialize(context) { state ->
            _bluetoothState.value = state
        }
    }

    fun playMedia() {
        mediaManager.play()
        _currentTrack.value = "Qo'yilmoqda..."
    }

    fun pauseMedia() {
        mediaManager.pause()
        _currentTrack.value = "To'xtatildi"
    }

    fun nextTrack() {
        mediaManager.next()
    }

    fun previousTrack() {
        mediaManager.previous()
    }

    fun increaseVolume() {
        audioManager?.let {
            val current = it.getStreamVolume(AudioManager.STREAM_MUSIC)
            val max = it.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
            if (current < max) {
                it.setStreamVolume(AudioManager.STREAM_MUSIC, current + 1, AudioManager.FLAG_SHOW_UI)
                _currentVolume.value = ((current + 1) * 100) / max
            }
        }
    }

    fun decreaseVolume() {
        audioManager?.let {
            val current = it.getStreamVolume(AudioManager.STREAM_MUSIC)
            if (current > 0) {
                it.setStreamVolume(AudioManager.STREAM_MUSIC, current - 1, AudioManager.FLAG_SHOW_UI)
                _currentVolume.value = (current * 100) / it.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
            }
        }
    }

    fun toggleBluetooth() {
        bluetoothManager.toggle()
    }

    fun showDeviceSelection() {
        // TODO: Show device selection dialog
    }

    fun cleanup() {
        bluetoothManager.cleanup()
        mediaManager.cleanup()
    }

    override fun onCleared() {
        super.onCleared()
        cleanup()
    }
}
