package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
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
fun SeguimientoEmpleadosTextField() {
    var limiteTexto by remember { mutableStateOf("") }
    val limite = (limiteTexto.toIntOrNull() ?: 0).coerceIn(0, 50)

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Seguimiento de empleados", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = limiteTexto,
            onValueChange = { limiteTexto = it },
            label = { Text("Total de empleados (máx. 50)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        for (numero in 1..limite) {
            val texto = when {
                numero % 15 == 0 -> "Empleado $numero: evaluación y capacitación"
                numero % 3 == 0 -> "Empleado $numero: evaluación"
                numero % 5 == 0 -> "Empleado $numero: capacitación"
                else -> "Empleado $numero: sin novedad"
            }
            Text(texto)
        }
    }
}