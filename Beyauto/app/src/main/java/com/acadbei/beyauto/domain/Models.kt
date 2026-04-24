package com.acadbei.beyauto.domain

data class Track(
    val id: String,
    val title: String,
    val artist: String,
    val album: String,
    val duration: Long,
    val filePath: String = ""
)

data class Contact(
    val id: String,
    val name: String,
    val phoneNumber: String
)

data class BluetoothDeviceInfo(
    val address: String,
    val name: String,
    val isConnected: Boolean = false
)
