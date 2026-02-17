package com.example.currencyexchange.presentation

import com.example.currencyexchange.domain.Currency

data class ExchangeState(
    val from: Currency = Currency("Chinese Renminbi", "CNY"),
    val to: Currency = Currency("Russian Ruble", "RUB"),
    val amount: String = "1",
    val result: String = "",
    val allCurrencies: List<Currency> = emptyList(),
    val mainRates: Map<String, Double> = emptyMap()
)
