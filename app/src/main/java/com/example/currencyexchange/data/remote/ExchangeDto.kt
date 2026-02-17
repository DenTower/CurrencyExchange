package com.example.currencyexchange.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class ExchangeDto(
    val conversion_result: Double
)