package com.example.styleme

import android.app.Application
import com.example.styleme.data.AppContainer

class StyleMeApplication : Application() {
    val container: AppContainer by lazy { AppContainer(this) }
}