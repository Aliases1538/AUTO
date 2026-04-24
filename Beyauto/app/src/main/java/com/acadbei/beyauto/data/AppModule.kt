package com.acadbei.beyauto.data

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import android.content.Context
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideBluetoothManager(): BluetoothManager {
        return BluetoothManager()
    }

    @Provides
    @Singleton
    fun provideMediaManager(context: Context): MediaManager {
        return MediaManager(context)
    }
}
