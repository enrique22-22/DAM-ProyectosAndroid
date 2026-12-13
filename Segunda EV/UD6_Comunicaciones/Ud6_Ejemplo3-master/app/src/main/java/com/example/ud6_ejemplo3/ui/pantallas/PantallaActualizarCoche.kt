package com.example.ud6_ejemplo3.ui.pantallas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.ud6_ejemplo3.R
import com.example.ud6_ejemplo3.modelo.Coche

@Composable
fun PantallaActualizarCoche(
    coche: Coche,
    onCocheActualizado: (Coche) -> Unit,
    modifier: Modifier = Modifier
) {
    var marca by remember { mutableStateOf(coche.marca) }
    var modelo by remember { mutableStateOf(coche.modelo) }
    var matricula by remember { mutableStateOf(coche.matricula) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Spacer(Modifier.height(16.dp))

        TextField(
            value = coche.id,
            label = { Text(text = "Id") },
            onValueChange = {},
            enabled = false
        )

        Spacer(Modifier.height(16.dp))

        TextField(
            value = marca,
            label = { Text(text = stringResource(R.string.marca)) },
            onValueChange = { marca = it }
        )

        Spacer(Modifier.height(16.dp))

        TextField(
            value = modelo,
            label = { Text(text = stringResource(R.string.modelo)) },
            onValueChange = { modelo = it }
        )

        Spacer(Modifier.height(16.dp))

        TextField(
            value = matricula,
            label = { Text(text = stringResource(R.string.matricula)) },
            onValueChange = { matricula = it }
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                val cocheActualizado = Coche(
                    id = coche.id,
                    marca = marca,
                    modelo = modelo,
                    matricula = matricula
                )
                onCocheActualizado(cocheActualizado)
            }
        ) {
            Text(text = stringResource(R.string.actualizar))
        }
    }
}