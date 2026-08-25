package com.example.padron.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader

object CsvImporter {
    suspend fun importFromAssets(context: Context, database: AppDatabase, fileName: String) {
        withContext(Dispatchers.IO) {
            if (database.electorDao().getCount() > 0) return@withContext

            val electores = mutableListOf<Elector>()
            try {
                val inputStream = context.assets.open(fileName)
                val reader = BufferedReader(InputStreamReader(inputStream))
                var line: String? = reader.readLine() // Skip header if exists
                
                // Assuming CSV format: cedula,apellidos,nombres,distrito,localVotacion
                // Or similar. We'll adjust based on the file provided.
                
                while (reader.readLine().also { line = it } != null) {
                    val tokens = line?.split(",") ?: continue
                    if (tokens.size >= 10) {
                        electores.add(
                            Elector(
                                cedula = tokens[0].trim(),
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
                    if (electores.size >= 1000) {
                        database.electorDao().insertAll(electores)
                        electores.clear()
                    }
                }
                if (electores.isNotEmpty()) {
                    database.electorDao().insertAll(electores)
                }
                reader.close()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
