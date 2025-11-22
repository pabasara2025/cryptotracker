package com.example.cryptotracker.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.cryptotracker.domain.model.Crypto

@Entity(tableName = "crypto_table")
data class CryptoEntity(
    @PrimaryKey
    val id: String,
    val symbol: String,
    val name: String,
    val image: String,
    val currentPrice: Double,
    val priceChangePercentage24h: Double,
    val marketCap: Long,
    val lastUpdated: Long
) {
    fun toDomain(): Crypto {
        return Crypto(
            id = id,
            symbol = symbol,
            name = name,
            image = image,
            currentPrice = currentPrice,
            priceChangePercentage24h = priceChangePercentage24h,
            marketCap = marketCap,
            lastUpdated = lastUpdated
        )
    }
}

fun Crypto.toEntity(): CryptoEntity {
    return CryptoEntity(
        id = id,
        symbol = symbol,
        name = name,
        image = image,
        currentPrice = currentPrice,
        priceChangePercentage24h = priceChangePercentage24h,
        marketCap = marketCap,
        lastUpdated = lastUpdated
    )
}