package com.example.padron

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.padron.ui.PadronViewModel
import com.example.padron.ui.ResultScreen
import com.example.padron.ui.SearchScreen
import com.example.padron.ui.SplashScreen
import com.example.padron.ui.theme.PadronItaugua2026Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PadronItaugua2026Theme {
                val navController = rememberNavController()
                val viewModel: PadronViewModel = viewModel()
                val searchResult by viewModel.searchResult.collectAsState()
                val lastCedula by viewModel.lastSearchedCedula.collectAsState()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(navController = navController, startDestination = "splash") {
                        composable("splash") {
                            SplashScreen(onTimeout = {
                                navController.navigate("search") {
                                    popUpTo("splash") { inclusive = true }
                                }
                            })
                        }
                        composable("search") {
                            SearchScreen(onSearch = { cedula ->
                                viewModel.search(cedula)
                                navController.navigate("result")
                            })
                        }
                        composable("result") {
                            ResultScreen(
                                elector = searchResult,
                                lastCedula = lastCedula,
                                onShare = {
                                    shareElectorInfo(searchResult)
                                },
                                onNewSearch = {
                                    viewModel.clearSearch()
                                    navController.navigate("search") {
                                        popUpTo("search") { inclusive = true }
                                    }
                                },
                                onOpenTsjePadron = {
                                    openTsjePadron()
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    private fun openTsjePadron() {
        val url = "https://padron.tsje.gov.py/"
        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = android.net.Uri.parse(url)
        }
        startActivity(intent)
    }

    private fun shareElectorInfo(elector: com.example.padron.data.Elector?) {
        if (elector == null) return
        val shareText = """
            Padrón Electoral Itauguá 2026
            
            Cédula: ${elector.cedula}
            Apellidos: ${elector.apellidos}
            Nombres: ${elector.nombres}
            Local de Votación: ${elector.localVotacion}
            Mesa: ${elector.mesa}
            Orden: ${elector.orden}
        """.trimIndent()

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        startActivity(Intent.createChooser(intent, "Compartir información del elector"))
    }
}
