package com.example.padron.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.padron.data.Elector

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Padrón Electoral al 31/12/2025\nItauguá",
                color = Color(0xFFD32F2F),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(2000)
        onTimeout()
    }
}

@Composable
fun SearchScreen(onSearch: (String) -> Unit) {
    var cedula by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        // Todo el contenido centralizado
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Título movido a la posición solicitada
            Text(
                text = "PADRÓN ELECTORAL 2026",
                color = Color(0xFFD32F2F),
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            
            // Espacio proporcional al cuadro amarillo de la imagen
            Spacer(modifier = Modifier.height(60.dp))

            Text(
                text = "Introduzca el nro de Cédula del elector",
                color = Color.Black,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = cedula,
                onValueChange = { if (it.all { char -> char.isDigit() }) cedula = it },
                label = { Text("Nro de Cédula") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Search
                ),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        if (cedula.isNotEmpty()) onSearch(cedula)
                    }
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFD32F2F),
                    focusedLabelColor = Color(0xFFD32F2F)
                )
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = { if (cedula.isNotEmpty()) onSearch(cedula) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
            ) {
                Text("Buscar", color = Color.White)
            }
        }

        // Footer abajo
        Text(
            text = "Desarrollado por eamarilla",
            color = Color.Gray,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp)
        )
    }
}

@Composable
fun ResultScreen(
    elector: Elector?,
    lastCedula: String,
    onShare: () -> Unit,
    onNewSearch: () -> Unit,
    onVerifyOnWhatsApp: (String) -> Unit
) {
    val scrollState = rememberScrollState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(48.dp))
        Text(
            text = "Resultado de Búsqueda",
            color = Color(0xFFD32F2F),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(32.dp))

        if (elector != null) {
            ResultItem("Cédula", elector.cedula)
            ResultItem("Apellidos", elector.apellidos)
            ResultItem("Nombres", elector.nombres)
            ResultItem("Sexo", elector.sexo)
            ResultItem("Fecha de Nacimiento", elector.fecNac)
            ResultItem("Distrito", elector.distrito)
            ResultItem("Local de Votación", elector.localVotacion)
            ResultItem("Mesa", elector.mesa)
            ResultItem("Orden", elector.orden)
            ResultItem("Tipo de Voto", elector.desVoto)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = onShare,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
            ) {
                Text("Compartir", color = Color.White)
            }

            Spacer(modifier = Modifier.height(16.dp))
            
            OutlinedButton(
                onClick = onNewSearch,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFD32F2F))
            ) {
                Text("Nueva Búsqueda")
            }
        } else {
            Text(
                text = "El elector no vota en Itauguá, o no está registrado. ¿Desea que se verifique cuál es el estado del mismo?",
                color = Color.Black,
                fontSize = 18.sp,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Medium
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = { onVerifyOnWhatsApp(lastCedula) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
                ) {
                    Text("Sí", color = Color.White)
                }
                
                OutlinedButton(
                    onClick = onNewSearch,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFD32F2F))
                ) {
                    Text("No")
                }
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun ResultItem(label: String, value: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text(text = label, color = Color.Gray, fontSize = 12.sp)
        Text(text = value, color = Color.Black, fontSize = 18.sp, fontWeight = FontWeight.Medium)
        HorizontalDivider(color = Color(0xFFEEEEEE), thickness = 1.dp)
    }
}
