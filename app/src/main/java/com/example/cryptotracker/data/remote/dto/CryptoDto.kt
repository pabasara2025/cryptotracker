package com.example.cryptotracker.data.remote.dto

import com.example.cryptotracker.domain.model.Crypto
import com.google.gson.annotations.SerializedName

data class CryptoDto(
    @SerializedName("id")
    val id: String,

    @SerializedName("symbol")
    val symbol: String,

    @SerializedName("name")
    val name: String,

    @SerializedName("image")
    val image: String,

    @SerializedName("current_price")
    val currentPrice: Double,

    @SerializedName("price_change_percentage_24h")
    val priceChangePercentage24h: Double,

    @SerializedName("market_cap")
    val marketCap: Long
) {
    fun toDomain(): Crypto {
        return Crypto(
            id = id,
            symbol = symbol.uppercase(),
            name = name,
            image = image,
            currentPrice = currentPrice,
            priceChangePercentage24h = priceChangePercentage24h,
            marketCap = marketCap,
            lastUpdated = System.currentTimeMillis()
        )
    }
}