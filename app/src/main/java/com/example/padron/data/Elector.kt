package com.example.padron.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "electores")
data class Elector(
    @PrimaryKey val cedula: String,
    val apellidos: String,
    val nombres: String,
    val sexo: String,
    val fecNac: String,
    val distrito: String,
    val localVotacion: String,
    val mesa: String,
    val orden: String,
    val desVoto: String
)
