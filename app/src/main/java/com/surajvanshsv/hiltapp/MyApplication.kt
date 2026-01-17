package com.surajvanshsv.hiltapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp



// entry point for dependency injection.
@HiltAndroidApp
class MyApplication : Application() {
    // @hiiltandroidapp tell hilt to generate a DI parent container that will serve dependecies to each class when asked


}