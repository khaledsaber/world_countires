package com.example.nativeapp

import android.app.Application
import com.example.nativeapp.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class NativeApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@NativeApplication)
            modules(appModule)
        }
    }
}
