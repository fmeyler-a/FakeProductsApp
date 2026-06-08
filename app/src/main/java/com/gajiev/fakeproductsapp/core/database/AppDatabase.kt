package com.gajiev.fakeproductsapp.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.gajiev.fakeproductsapp.core.network.ProductDao
import com.gajiev.fakeproductsapp.data.ProductEntity


@Database(
    entities = [ProductEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun productDao(): ProductDao
}