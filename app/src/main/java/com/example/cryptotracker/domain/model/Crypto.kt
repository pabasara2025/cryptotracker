package com.example.cryptotracker.domain.model

data class Crypto(
    val id: String,
    val symbol: String,
    val name: String,
    val image: String,
    val currentPrice: Double,
    val priceChangePercentage24h: Double,
    val marketCap: Long,
    val lastUpdated: Long = System.currentTimeMillis()
)