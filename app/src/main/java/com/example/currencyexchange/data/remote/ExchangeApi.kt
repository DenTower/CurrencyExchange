package com.example.currencyexchange.data.remote

import com.example.currencyexchange.domain.Currency
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import javax.inject.Inject

class ExchangeApi @Inject constructor(
    private val httpClient: HttpClient
) {
    private val tag = "ExchangeRepositoryImpl: "

    private val baseUrl = "https://v6.exchangerate-api.com/v6"
    private val apiKey = "6972ed7f55d74127f60e2000"

    suspend fun convert(
        fromCurrency: String, toCurrency: String, amount: Double
    ): Double {

        try {
            val result: ExchangeDto = httpClient.get(
                "$baseUrl/$apiKey/pair/$fromCurrency/$toCurrency/${amount.toBigDecimal().toPlainString()}"
            ).body()

            println(tag + result.conversion_result)

            return result.conversion_result
        } catch (e: Exception) {
            e.printStackTrace()
            return 404.0
        }

    }

    suspend fun getRates(base: String): Map<String, Double> {
        val result: RatesDto = httpClient.get(
            "https://v6.exchangerate-api.com/v6/$apiKey/latest/$base"
        ).body()

        return result.conversion_rates
    }
}