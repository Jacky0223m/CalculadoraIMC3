package com.example.calculadoraimc.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions // la solucion era esta linea🤣🤣🤣 que masacre 2 horas aqui jajajaja
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType  // estaba teniendo un problema con las importaciones de codigo
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.calculadoraimc.viewmodel.ImcViewModel

@Composable
fun ImcScreen(viewModel: ImcViewModel = viewModel()) {

    // Aca observamos los estados del  como nos enseño
    val peso by viewModel.peso
    val altura by viewModel.altura
    val resultado by viewModel.resultado
    val error by viewModel.mensajeError

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Calculadora de IMC",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = peso,
            onValueChange = { viewModel.peso.value = it },
            label = { Text("Peso (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(15.dp))

        OutlinedTextField(
            value = altura,
            onValueChange = { viewModel.altura.value = it },
            label = { Text("Altura (cm)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(25.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { viewModel.calcularImc() }) {
                Text("Calcular")
            }

            Button(onClick = { viewModel.limpiarCampos() }) {
                Text("Limpiar")
            }
        }

        if (error.isNotEmpty()) {
            Spacer(Modifier.height(10.dp))
            Text(error, color = Color.Red)
        }

        if (resultado.imc > 0) {
            Spacer(Modifier.height(25.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(resultado.color))
                    .padding(15.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Tu IMC es: %.2f".format(resultado.imc))
                Text("Tu resultado es: ${resultado.clasificacion}")
            }
        }
    }
}

