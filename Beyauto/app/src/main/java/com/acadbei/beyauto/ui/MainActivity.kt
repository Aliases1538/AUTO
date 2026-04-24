package com.acadbei.beyauto.ui

import android.Manifest
import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.lifecycle.lifecycleScope
import com.acadbei.beyauto.R
import com.acadbei.beyauto.databinding.ActivityMainBinding
import com.acadbei.beyauto.ui.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    private val requiredPermissions = arrayOf(
        Manifest.permission.BLUETOOTH,
        Manifest.permission.BLUETOOTH_ADMIN,
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.READ_PHONE_STATE,
        Manifest.permission.CALL_PHONE,
        Manifest.permission.READ_CONTACTS,
        Manifest.permission.RECORD_AUDIO,
        Manifest.permission.MODIFY_AUDIO_SETTINGS,
        Manifest.permission.READ_EXTERNAL_STORAGE,
        Manifest.permission.WAKE_LOCK,
        Manifest.permission.VIBRATE,
        Manifest.permission.INTERNET
    ).plus(
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            arrayOf(
                Manifest.permission.BLUETOOTH_CONNECT,
                Manifest.permission.BLUETOOTH_SCAN
            )
        } else {
            emptyArray()
        }
    ).plus(
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arrayOf(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            emptyArray()
        }
    ).plus(
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            arrayOf(Manifest.permission.ANSWER_PHONE_CALLS)
        } else {
            emptyArray()
        }
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Keep screen on
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        // Request permissions
        requestPermissions()

        // Setup UI
        setupUI()

        // Setup observers
        setupObservers()

        // Initialize Bluetooth
        viewModel.initializeBluetooth(this)
    }

    private fun requestPermissions() {
        val missingPermissions = requiredPermissions.filter {
            ActivityCompat.checkSelfPermission(this, it) != android.content.pm.PackageManager.PERMISSION_GRANTED
        }.toTypedArray()

        if (missingPermissions.isNotEmpty()) {
            ActivityCompat.requestPermissions(this, missingPermissions, 100)
        }
    }

    private fun setupUI() {
        binding.apply {
            // Media Player Buttons
            btnPlay.setOnClickListener { viewModel.playMedia() }
            btnPause.setOnClickListener { viewModel.pauseMedia() }
            btnNext.setOnClickListener { viewModel.nextTrack() }
            btnPrevious.setOnClickListener { viewModel.previousTrack() }
            btnVolumeUp.setOnClickListener { viewModel.increaseVolume() }
            btnVolumeDown.setOnClickListener { viewModel.decreaseVolume() }

            // Bluetooth
            btnBluetooth.setOnClickListener { viewModel.toggleBluetooth() }
            btnSelectDevice.setOnClickListener { viewModel.showDeviceSelection() }

            // Navigation
            btnSettings.setOnClickListener { /* TODO: Open settings */ }
        }
    }

    private fun setupObservers() {
        lifecycleScope.launch {
            viewModel.bluetoothState.collect { state ->
                binding.tvBluetoothStatus.text = state
            }
        }

        lifecycleScope.launch {
            viewModel.currentTrack.collect { track ->
                binding.tvNowPlaying.text = track
            }
        }

        lifecycleScope.launch {
            viewModel.currentVolume.collect { volume ->
                binding.volumeSeekBar.progress = volume
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 100) {
            // Handle permission result
            val allGranted = grantResults.all { it == android.content.pm.PackageManager.PERMISSION_GRANTED }
            if (!allGranted) {
                // Some permissions were denied
                binding.tvStatus.text = getString(R.string.permissions_required)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        viewModel.cleanup()
    }
}
