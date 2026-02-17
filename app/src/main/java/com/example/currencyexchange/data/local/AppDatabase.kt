package com.example.currencyexchange.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [RateEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract val ratesDao: RatesDao
}
