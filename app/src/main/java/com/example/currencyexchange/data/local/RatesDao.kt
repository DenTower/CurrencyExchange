package com.example.currencyexchange.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface RatesDao {

    @Query("SELECT * FROM rates WHERE base = :base")
    suspend fun getRates(base: String): List<RateEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRates(rates: List<RateEntity>)

    @Query("DELETE FROM rates WHERE base = :base")
    suspend fun deleteByBase(base: String)
}
