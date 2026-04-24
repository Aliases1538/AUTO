package com.acadbei.beyauto.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager
import com.acadbei.beyauto.domain.TextToSpeechManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class CallReceiver : BroadcastReceiver() {

    @Inject
    lateinit var ttsManager: TextToSpeechManager

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == TelephonyManager.ACTION_PHONE_STATE_CHANGED) {
            val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE)
            val number = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER)

            when (state) {
                TelephonyManager.EXTRA_STATE_RINGING -> {
                    // Incoming call
                    val callerName = getCallerName(context, number)
                    ttsManager.speakIncomingCall(callerName)
                }
                TelephonyManager.EXTRA_STATE_IDLE -> {
                    // Call ended
                }
                TelephonyManager.EXTRA_STATE_OFFHOOK -> {
                    // Call answered
                }
            }
        }
    }

    private fun getCallerName(context: Context, phoneNumber: String?): String {
        if (phoneNumber == null) return "Noma'lum raqam"

        return try {
            val contentResolver = context.contentResolver
            val uri = android.provider.ContactsContract.PhoneLookup.CONTENT_FILTER_URI.buildUpon()
                .appendPath(phoneNumber)
                .build()

            val cursor = contentResolver.query(uri, arrayOf(android.provider.ContactsContract.PhoneLookup.DISPLAY_NAME), null, null, null)
            cursor?.use {
                if (it.moveToFirst()) {
                    val nameIndex = it.getColumnIndex(android.provider.ContactsContract.PhoneLookup.DISPLAY_NAME)
                    it.getString(nameIndex)
                } else {
                    phoneNumber
                }
            } ?: phoneNumber
        } catch (e: Exception) {
            phoneNumber
        }
    }
}
