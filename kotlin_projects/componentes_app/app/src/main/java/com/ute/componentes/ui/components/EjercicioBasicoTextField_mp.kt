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
fun EvaluacionDesempenoTextField() {

    var evaluacion1 by remember { mutableStateOf("") }
    var evaluacion2 by remember { mutableStateOf("") }

    val e1 = evaluacion1.toDoubleOrNull() ?: 0.0
    val e2 = evaluacion2.toDoubleOrNull() ?: 0.0

    val promedio = (e1 + e2) / 2

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            "Evaluación de desempeño del empleado",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = evaluacion1,
            onValueChange = { evaluacion1 = it },
            label = { Text("Evaluación 1") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = evaluacion2,
            onValueChange = { evaluacion2 = it },
            label = { Text("Evaluación 2") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Promedio: %.2f".format(promedio))

        Text(
            text = if (promedio >= 7.0) "Aprobado ✓" else "No aprobado ✗",
            color = if (promedio >= 7.0)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.error
        )
    }
}