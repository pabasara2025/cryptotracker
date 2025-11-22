package com.example.cryptotracker.domain.usecase

import com.example.cryptotracker.domain.model.Crypto
import com.example.cryptotracker.domain.repository.CryptoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCryptosUseCase @Inject constructor(
    private val repository: CryptoRepository
) {
    operator fun invoke(): Flow<List<Crypto>> {
        return repository.getCryptos()
    }

    suspend fun refresh(): Result<Unit> {
        return repository.refreshCryptos()
    }
}