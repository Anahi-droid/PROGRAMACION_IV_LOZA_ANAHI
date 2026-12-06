package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun CalcularPagoAcumulado() {

    var sueldoFinal by remember { mutableStateOf("") }
    var sueldoInicial by remember { mutableStateOf("") }
    var meses by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "Calculadora del pago acumulado del empleado",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = sueldoFinal,
            onValueChange = { sueldoFinal = it },
            label = { Text("Sueldo final") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = sueldoInicial,
            onValueChange = { sueldoInicial = it },
            label = { Text("Sueldo inicial") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = meses,
            onValueChange = { meses = it },
            label = { Text("Meses trabajados") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {

                val sFinal = sueldoFinal.toDoubleOrNull()
                val sInicial = sueldoInicial.toDoubleOrNull()
                val m = meses.toDoubleOrNull()

                if (sFinal != null && sInicial != null && m != null) {

                    val pagoAcumulado = ((sFinal + sInicial) * m) / 2

                    resultado = "El pago acumulado es: $%.2f".format(pagoAcumulado)

                } else {
                    resultado = "Ingrese valores válidos"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular pago acumulado")
        }

        Text(text = resultado)
    }
}