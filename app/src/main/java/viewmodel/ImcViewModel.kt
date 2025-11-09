package com.example.calculadoraimc.viewmodel
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.calculadoraimc.model.ImcResultado

class ImcViewModel: ViewModel() {
    // Este es el ViewModel que se encarga de toda la lógica del cálculo y los estados observables

        var peso = mutableStateOf("")      // peso en kg
        var altura = mutableStateOf("")    // altura en cm
        var resultado = mutableStateOf(ImcResultado())
        var mensajeError = mutableStateOf("")

    // Aqui tengo la función para calcular el IMC y su clasificación
        fun calcularImc() {
            val pesoNum = peso.value.toDoubleOrNull()
            val alturaNum = altura.value.toDoubleOrNull()

            // Aqui tengo lo que serian las validaciones basicas para que aja esto funsione decentemenete
            if (pesoNum == null || alturaNum == null || pesoNum <= 0 || alturaNum <= 0) {
                mensajeError.value = "Por favor ingrese datos válidos."
                resultado.value = ImcResultado()
                return
            }

            // Aca vamos a convertir la altura a metros y sale breve
            val alturaM = alturaNum / 100
            val imc = pesoNum / (alturaM * alturaM)

            // En esta parte hice una clasificasion segun el valor como se pidio
            val (clasificacion, color) = when {
                imc < 18.5 -> "Bajo peso" to 0xFFBBDEFB
                imc < 25.0 -> "Peso normal" to 0xFFC8E6C9
                imc < 30.0 -> "Sobrepeso" to 0xFFFFF9C4
                else -> "Obesidad" to 0xFFFFCDD2
            }

            // actualizo el resultado
            resultado.value = ImcResultado(imc, clasificacion, color)
            mensajeError.value = ""
        }

        // esta seria la funsion de limpiar los campos sque seria como un reiniciar y ya

        fun limpiarCampos() {
            peso.value = ""
            altura.value = ""
            resultado.value = ImcResultado()
            mensajeError.value = ""
        }
    }
