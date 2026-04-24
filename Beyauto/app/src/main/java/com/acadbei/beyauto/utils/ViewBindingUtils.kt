package com.acadbei.beyauto.utils

import android.view.LayoutInflater
import android.view.ViewGroup
import com.acadbei.beyauto.databinding.ActivityMainBinding

object ViewBindingUtils {
    fun inflate(inflater: LayoutInflater, parent: ViewGroup? = null): ActivityMainBinding {
        return ActivityMainBinding.inflate(inflater, parent, false)
    }
}
