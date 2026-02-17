package com.example.currencyexchange.domain

import javax.inject.Inject

class RatesUseCase @Inject constructor(
    private val exchangeRepository: ExchangeRepository
) {

    private val majorCurrencies = setOf(
        "USD", "EUR", "GBP", "JPY", "CNY", "RUB", "CHF", "CAD", "AUD"
    )

    suspend operator fun invoke(base: String): Map<String, Double> {
        val rates = exchangeRepository.getRates(base)

        return rates.filterKeys { it in majorCurrencies }
    }
}
