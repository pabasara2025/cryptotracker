package com.example.cryptotracker.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.cryptotracker.data.local.entity.CryptoEntity

@Database(
    entities = [CryptoEntity::class],
    version = 2,
    exportSchema = false
)
abstract class CryptoDatabase : RoomDatabase() {
    abstract fun cryptoDao(): CryptoDao
}