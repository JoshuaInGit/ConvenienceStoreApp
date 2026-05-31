package com.example.conveniencestoreapp

import android.app.Application

class StoreApplication : Application() {
    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }
}
