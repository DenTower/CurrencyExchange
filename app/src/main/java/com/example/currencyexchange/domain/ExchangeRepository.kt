package com.example.currencyexchange.domain

import com.example.currencyexchange.data.remote.RatesDto

interface ExchangeRepository {

    suspend fun convert(
        fromCurrency: String,
        toCurrency: String,
        amount: Double
    ): Double

    suspend fun getRates(base: String): Map<String, Double>

    suspend fun getAllCurrencies(): List<Currency>

}