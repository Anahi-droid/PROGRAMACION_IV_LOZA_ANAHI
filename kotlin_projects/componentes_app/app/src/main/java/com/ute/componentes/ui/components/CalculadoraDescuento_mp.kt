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

fun calcularPago(tarifaHora: Double, horas: Int, tipoContrato: Int): Double {

    val pagoBruto = tarifaHora * horas

    var bonificacion = 0.0

    if (tipoContrato == 1) {
        bonificacion = 0.0
    } else if (tipoContrato == 2) {
        bonificacion = 0.05
    } else if (tipoContrato == 3) {
        bonificacion = 0.15
    }

    if (pagoBruto > 200) {
        bonificacion = bonificacion + 0.05
    }

    val total = pagoBruto + (pagoBruto * bonificacion)

    return total
}

@Composable
fun CalcularBonificacion() {

    var tarifaHora by remember { mutableStateOf("") }
    var horasTrabajadas by remember { mutableStateOf("") }
    var tipoContrato by remember { mutableStateOf("") }

    var resultado by remember { mutableStateOf("") }
    var pagoBrutoTexto by remember { mutableStateOf("") }
    var bonificacionTexto by remember { mutableStateOf("") }
    var totalTexto by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "Calculadora de pago del empleado",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = tarifaHora,
            onValueChange = { tarifaHora = it },
            label = { Text("Tarifa por hora") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = horasTrabajadas,
            onValueChange = { horasTrabajadas = it },
            label = { Text("Horas trabajadas") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = tipoContrato,
            onValueChange = { tipoContrato = it },
            label = { Text("Tipo de contrato (1, 2 o 3)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {

                val bTarifa = tarifaHora.toDoubleOrNull()
                val bHoras = horasTrabajadas.toIntOrNull()
                val bContrato = tipoContrato.toIntOrNull()

                if (bTarifa != null && bHoras != null && bContrato != null
                    && bTarifa > 0 && bHoras > 0
                ) {

                    if (bContrato == 1 || bContrato == 2 || bContrato == 3) {

                        val pagoBruto = bTarifa * bHoras

                        var porcentajeBonificacion = 0.0

                        if (bContrato == 1) {
                            porcentajeBonificacion = 0.0
                        } else if (bContrato == 2) {
                            porcentajeBonificacion = 0.05
                        } else if (bContrato == 3) {
                            porcentajeBonificacion = 0.15
                        }

                        if (pagoBruto > 200) {
                            porcentajeBonificacion = porcentajeBonificacion + 0.05
                        }

                        val bonificacion = pagoBruto * porcentajeBonificacion

                        val total = calcularPago(
                            bTarifa,
                            bHoras,
                            bContrato
                        )

                        pagoBrutoTexto = "Pago bruto: $%.2f".format(pagoBruto)
                        bonificacionTexto = "Bonificación: $%.2f".format(bonificacion)
                        totalTexto = "Total a pagar: $%.2f".format(total)

                        resultado = "Pago calculado correctamente"

                    } else {
                        resultado = "Tipo de contrato inválido. Ingrese 1, 2 o 3"
                        pagoBrutoTexto = ""
                        bonificacionTexto = ""
                        totalTexto = ""
                    }

                } else {
                    resultado = "Ingrese valores válidos y positivos"
                    pagoBrutoTexto = ""
                    bonificacionTexto = ""
                    totalTexto = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular pago")
        }

        Text(text = resultado)

        Text(text = pagoBrutoTexto)

        Text(text = bonificacionTexto)

        Text(text