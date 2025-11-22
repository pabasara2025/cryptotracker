package com.example.cryptotracker.data.remote

import com.example.cryptotracker.data.remote.dto.CryptoDto
import retrofit2.http.GET
import retrofit2.http.Query

interface CryptoApiService {

    @GET("coins/markets")
    suspend fun getCryptos(
        @Query("vs_currency") currency: String = "usd",
        @Query("order") order: String = "market_cap_desc",
        @Query("per_page") perPage: Int = 50,
        @Query("page") page: Int = 1,
        @Query("sparkline") sparkline: Boolean = false
    ): List<CryptoDto>

    companion object {
        const val BASE_URL = "https://api.coingecko.com/api/v3/"
    }
}