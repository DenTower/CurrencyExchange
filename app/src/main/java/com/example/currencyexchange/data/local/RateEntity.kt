package com.example.currencyexchange.data.local

import androidx.room.Entity

@Entity(
    tableName = "rates",
    primaryKeys = ["base", "code"]
)
data class RateEntity(
    val base: String,
    val code: String,
    val rate: Double,
    val timestamp: Long
)


