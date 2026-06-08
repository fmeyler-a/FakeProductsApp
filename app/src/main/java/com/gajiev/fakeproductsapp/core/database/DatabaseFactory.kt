package com.gajiev.fakeproductsapp.core.database

import android.content.Context
import androidx.room.Room

object DatabaseFactory {

    fun create(
        context: Context
    ): AppDatabase {

        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "products.db"
        ).build()
    }
}