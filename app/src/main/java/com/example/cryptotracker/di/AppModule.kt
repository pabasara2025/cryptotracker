package com.example.cryptotracker.di

import com.example.cryptotracker.data.local.CryptoDao
import com.example.cryptotracker.data.remote.CryptoApiService
import com.example.cryptotracker.data.repository.CryptoRepositoryImpl
import com.example.cryptotracker.domain.repository.CryptoRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideCryptoRepository(
        apiService: CryptoApiService,
        dao: CryptoDao
    ): CryptoRepository {
        return CryptoRepositoryImpl(apiService, dao)
    }
}