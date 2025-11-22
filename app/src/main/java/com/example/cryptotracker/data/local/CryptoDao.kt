package com.example.cryptotracker.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.cryptotracker.data.local.entity.CryptoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CryptoDao {

    @Query("SELECT * FROM crypto_table ORDER BY marketCap DESC")
    fun getAllCryptos(): Flow<List<CryptoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(cryptos: List<CryptoEntity>)

    @Query("DELETE FROM crypto_table")
    suspend fun deleteAll()

    @Query("SELECT COUNT(*) FROM crypto_table")
    suspend fun getCryptoCount(): Int
}