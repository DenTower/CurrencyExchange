package com.example.currencyexchange.di

import android.app.Application
import androidx.room.Room
import com.example.currencyexchange.data.ExchangeRepositoryImpl
import com.example.currencyexchange.data.local.AppDatabase
import com.example.currencyexchange.data.remote.ExchangeApi
import com.example.currencyexchange.domain.ExchangeRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.engine.cio.endpoint
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import jakarta.inject.Singleton
import kotlinx.serialization.json.Json

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    // ---------- Repository bind ----------
    @Binds
    abstract fun bindExchangeRepository(
        impl: ExchangeRepositoryImpl
    ): ExchangeRepository

    companion object {

        // ---------- HttpClient ----------
        @Provides
        @Singleton
        fun provideHttpClient(): HttpClient {
            return HttpClient(CIO) {
                expectSuccess = true

                engine {
                    endpoint {
                        keepAliveTime = 5000
                        connectTimeout = 5000
                        connectAttempts = 3
                    }
                }

                install(ContentNegotiation) {
                    json(
                        Json {
                            prettyPrint = true
                            isLenient = true
                            ignoreUnknownKeys = true
                        }
                    )
                }

                install(DefaultRequest) {
                    header(HttpHeaders.ContentType, ContentType.Application.Json)
                }

                install(Logging) {
                    logger = object : Logger {
                        override fun log(message: String) {
                            println(message)
                        }
                    }
                    level = LogLevel.ALL
                }
            }
        }

        @Provides
        @Singleton
        fun provideExchangeApi(client: HttpClient): ExchangeApi {
            return ExchangeApi(client)
        }

        @Provides
        @Singleton
        fun provideDb(app: Application): AppDatabase =
            Room.databaseBuilder(
                app,
                AppDatabase::class.java,
                "rates.db"
            ).build()

        @Provides
        fun provideDao(db: AppDatabase) = db.ratesDao

    }
}

