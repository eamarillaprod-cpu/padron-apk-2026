package com.example.padron.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface ElectorDao {
    @Query("SELECT * FROM electores WHERE cedula = :cedula LIMIT 1")
    suspend fun getByCedula(cedula: String): Elector?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(electores: List<Elector>)

    @Query("SELECT COUNT(*) FROM electores")
    suspend fun getCount(): Int
}
