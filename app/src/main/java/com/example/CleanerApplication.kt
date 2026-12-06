package com.example

import android.app.Application
import com.example.data.support.LocalErrorReport

class CleanerApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        val store = LocalErrorReport(this)
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, failure ->
            try {
                store.record(LocalErrorReport.Operation.CRASH, failure)
            } finally {
                // Preserve normal Android crash handling. Never restart/send from a dying process.
                if (previous != null) previous.uncaughtException(thread, failure)
                else {
                    android.os.Process.killProcess(android.os.Process.myPid())
                    kotlin.system.exitProcess(10)
                }
            }
        }
    }
}
