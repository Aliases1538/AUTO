package com.acadbei.beyauto.data

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BluetoothManager @Inject constructor() {

    private var bluetoothAdapter: BluetoothAdapter? = null
    private var bluetoothManager: BluetoothManager? = null
    private var context: Context? = null
    private var stateCallback: ((String) -> Unit)? = null
    private var broadcastReceiver: BroadcastReceiver? = null

    fun initialize(context: Context, callback: (String) -> Unit) {
        this.context = context
        this.stateCallback = callback

        bluetoothManager = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            context.getSystemService(Context.BLUETOOTH_SERVICE) as? BluetoothManager
        } else {
            null
        }

        bluetoothAdapter = bluetoothManager?.adapter ?: BluetoothAdapter.getDefaultAdapter()

        if (bluetoothAdapter == null) {
            callback("Bluetooth qo'llab-quvvatlanmadi")
            return
        }

        if (!bluetoothAdapter!!.isEnabled) {
            callback("Bluetooth o'chiq")
            requestEnableBluetooth()
        } else {
            callback("Ulangan")
            startAutoConnect()
        }

        registerBluetoothReceiver()
    }

    private fun requestEnableBluetooth() {
        context?.let {
            val enableBtIntent = Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE)
            it.startActivity(enableBtIntent)
        }
    }

    private fun registerBluetoothReceiver() {
        broadcastReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                when (intent?.action) {
                    BluetoothAdapter.ACTION_STATE_CHANGED -> {
                        val state = intent.getIntExtra(BluetoothAdapter.EXTRA_STATE, -1)
                        when (state) {
                            BluetoothAdapter.STATE_ON -> stateCallback?.invoke("Ulangan")
                            BluetoothAdapter.STATE_OFF -> stateCallback?.invoke("Uzilgan")
                            BluetoothAdapter.STATE_TURNING_ON -> stateCallback?.invoke("Yoqilmoqda...")
                            BluetoothAdapter.STATE_TURNING_OFF -> stateCallback?.invoke("O'chmoqda...")
                        }
                    }
                    BluetoothDevice.ACTION_ACL_CONNECTED -> {
                        stateCallback?.invoke("Ulangan")
                    }
                    BluetoothDevice.ACTION_ACL_DISCONNECTED -> {
                        stateCallback?.invoke("Uzilgan")
                    }
                }
            }
        }

        val filter = IntentFilter().apply {
            addAction(BluetoothAdapter.ACTION_STATE_CHANGED)
            addAction(BluetoothDevice.ACTION_ACL_CONNECTED)
            addAction(BluetoothDevice.ACTION_ACL_DISCONNECTED)
        }

        context?.registerReceiver(broadcastReceiver, filter, Context.RECEIVER_EXPORTED)
    }

    private fun startAutoConnect() {
        // Get paired devices and try to connect to preferred device
        val pairedDevices = bluetoothAdapter?.bondedDevices
        pairedDevices?.forEach { device ->
            // Try to connect to car multimedia system
            if (device.name?.contains("car", ignoreCase = true) == true ||
                device.name?.contains("audio", ignoreCase = true) == true
            ) {
                // Attempt connection
            }
        }
    }

    fun toggle() {
        bluetoothAdapter?.let {
            if (it.isEnabled) {
                it.disable()
            } else {
                it.enable()
            }
        }
    }

    fun getPairedDevices(): List<BluetoothDevice> {
        return bluetoothAdapter?.bondedDevices?.toList() ?: emptyList()
    }

    fun connectDevice(device: BluetoothDevice) {
        // Connect to specific device
    }

    fun cleanup() {
        broadcastReceiver?.let {
            context?.unregisterReceiver(it)
        }
    }
}
