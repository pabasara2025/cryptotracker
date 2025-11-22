package com.example.cryptotracker.data.repository

import com.example.cryptotracker.data.local.CryptoDao
import com.example.cryptotracker.data.local.entity.toEntity
import com.example.cryptotracker.data.remote.CryptoApiService
import com.example.cryptotracker.domain.model.Crypto
import com.example.cryptotracker.domain.repository.CryptoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CryptoRepositoryImpl @Inject constructor(
    private val apiService: CryptoApiService,
    private val dao: CryptoDao
) : CryptoRepository {

    override fun getCryptos(): Flow<List<Crypto>> {
        return dao.getAllCryptos().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun refreshCryptos(): Result<Unit> {
        return try {
            val cryptoDtos = apiService.getCryptos()
            val cryptos = cryptoDtos.map { it.toDomain() }
            val entities = cryptos.map { it.toEntity() }
            dao.insertAll(entities)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}