package com.example.simplesubscribeapp

import android.app.Application
import com.onesignal.OneSignal
import com.onesignal.debug.LogLevel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ApplicationClass : Application() {
    override fun onCreate() {
        super.onCreate()

        // Enable verbose logging for debugging (remove or set NONE in production)
        OneSignal.Debug.logLevel = LogLevel.VERBOSE

        // Initialize OneSignal with your App ID
        OneSignal.initWithContext(this, "062653ba-a024-4307-895f-e3b65bba57ac")

        // Launch a coroutine to request notification permission
        CoroutineScope(Dispatchers.Main).launch {
            OneSignal.Notifications.requestPermission(true)
        }

        // Trigger In-App Message (IAM) on app open
        OneSignal.InAppMessages.addTrigger("app_open", "true")
    }
}
