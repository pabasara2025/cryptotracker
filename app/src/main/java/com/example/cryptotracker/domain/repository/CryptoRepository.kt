package com.example.cryptotracker.domain.repository

import com.example.cryptotracker.domain.model.Crypto
import kotlinx.coroutines.flow.Flow

interface CryptoRepository {
    fun getCryptos(): Flow<List<Crypto>>
    suspend fun refreshCryptos(): Result<Unit>
}