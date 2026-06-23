package com.joao.sorvetapp

import android.app.Application
import com.joao.sorvetapp.data.AppDatabase

class SorvetApp : Application() {
    val database: AppDatabase by lazy {
        AppDatabase.getDatabase(this)
    }
}
