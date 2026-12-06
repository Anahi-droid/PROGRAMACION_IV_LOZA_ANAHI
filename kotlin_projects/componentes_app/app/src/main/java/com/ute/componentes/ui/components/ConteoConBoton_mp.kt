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

fun contarEmpleadosPorTurno(totalEmpleados: Int): Pair<Int, Int> {

    var matutino = 0
    var vespertino = 0

    for (numeroEmpleado in 1..totalEmpleados) {
        if (numeroEmpleado % 2 == 0) {
            matutino++
        } else {
            vespertino++
        }
    }

    return Pair(matutino, vespertino)
}

@Composable
fun ConteoEmpleadosConBoton() {

    var totalTexto by remember { mutableStateOf("") }

    var resultado by remember { mutableStateOf("") }

    var mensajeError by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            "Contar empleados por turno",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = totalTexto,
            onValueChange = { totalTexto = it },
            label = { Text("Total de empleados") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {

                val total = totalTexto.toIntOrNull()

                if (total != null && total > 0) {

                    val (matutino, vespertino) = contarEmpleadosPorTurno(total)

                    resultado = "Entre $total empleados hay: $matutino en el turno matutino y $vespertino en el vespertino"

                    mensajeError = ""

                } else {

                    mensajeError = "Escribe un número entero mayor a 0"
                    resultado = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Contar empleados")
        }

        if (mensajeError.isNotEmpty()) {
            Text(
                text = mensajeError,
                color = MaterialTheme.colorScheme.error
            )
        }

        if (resultado.isNotEmpty()) {
            Text(
                text = resultado,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}