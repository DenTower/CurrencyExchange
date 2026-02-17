package com.example.currencyexchange.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class RatesDto(
    val result: String,
    val base_code: String,
    val conversion_rates: Map<String, Double>
)

