package com.idianfuture.argorithm

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

import com.idianfuture.argorithm.data.sync.SyncManager
import javax.inject.Inject

@HiltAndroidApp
class ARgorithmApp : Application() {

    @Inject
    lateinit var syncManager: SyncManager

    override fun onCreate() {
        super.onCreate()
        syncManager.schedulePeriodicSync()
    }
}
