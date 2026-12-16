package com.example.padron.data

import android.content.Context
import androidx.room.withTransaction
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader

object CsvImporter {
    suspend fun importFromAssets(context: Context, database: AppDatabase, fileName: String) {
        withContext(Dispatchers.IO) {
            try {
                if (database.electorDao().getCount() > 0) return@withContext

                val inputStream = context.assets.open(fileName)
                val reader = BufferedReader(InputStreamReader(inputStream, Charsets.UTF_8))
                
                // Read header
                reader.readLine()
                
                val electores = mutableListOf<Elector>()
                var line: String?
                
                while (reader.readLine().also { line = it } != null) {
                    val currentLine = line ?: continue
                    if (currentLine.isBlank()) continue
                    
                    val tokens = currentLine.split(",")
                    if (tokens.size >= 10) {
                        val cleanCedula = tokens[0].replace("\uFEFF", "").replace(".", "").trim()
                        if (cleanCedula.isNotEmpty()) {
                            electores.add(
                                Elector(
                                    cedula = cleanCedula,
                                    apellidos = tokens[1].trim(),
                                    nombres = tokens[2].trim(),
                                    sexo = tokens[3].trim(),
                                    fecNac = tokens[4].trim(),
                                    distrito = tokens[5].trim(),
                                    localVotacion = tokens[6].trim(),
                                    mesa = tokens[7].trim(),
                                    orden = tokens[8].trim(),
                                    desVoto = tokens[9].trim()
                                )
                            )
                        }
                    }
                    if (electores.size >= 1000) {
                        database.withTransaction {
                            database.electorDao().insertAll(electores)
                        }
                        electores.clear()
                    }
                }
                if (electores.isNotEmpty()) {
                    database.withTransaction {
                        database.electorDao().insertAll(electores)
                    }
                }
                reader.close()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
