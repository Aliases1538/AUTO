package com.acadbei.beyauto.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BluetoothReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            android.bluetooth.BluetoothAdapter.ACTION_STATE_CHANGED -> {
                val state = intent.getIntExtra(android.bluetooth.BluetoothAdapter.EXTRA_STATE, -1)
                // Handle Bluetooth state changes
            }
            android.bluetooth.BluetoothDevice.ACTION_ACL_CONNECTED -> {
                // Device connected
            }
            android.bluetooth.BluetoothDevice.ACTION_ACL_DISCONNECTED -> {
                // Device disconnected
            }
        }
    }
}
