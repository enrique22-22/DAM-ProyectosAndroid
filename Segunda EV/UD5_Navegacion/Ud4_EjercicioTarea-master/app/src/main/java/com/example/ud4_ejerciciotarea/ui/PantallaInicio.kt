package com.example.ud4_ejerciciotarea.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ud4_ejerciciotarea.R
import com.example.ud4_ejerciciotarea.datos.listaModulos
import com.example.ud4_ejerciciotarea.modelo.TareaUIState

@Composable
fun PantallaInicio(
    onBotonSiguientePulsado: () -> Unit,
    onValueChangeTitulo: (String) -> Unit,
    onValueChangeDescripcion: (String) -> Unit,
    onCliclModulo: (String) -> Unit,
    onValueChangeUrgente: (Boolean) -> Unit,
    onValueChangeInsertarTarea: () -> Unit,
    onValueChangeListarTarea: () -> Unit,

    modifier: Modifier = Modifier,
) {
    var uIState by remember { mutableStateOf() }

    var eleccModulo by remember { mutableStateOf(listaModulos[0]) }
    val focusRequester = remember { FocusRequester() }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = stringResource(R.string.app_tareas),
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(bottom = 5.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = stringResource(R.string.inserta_nueva_tarea),
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 10.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = uIState.tarea.titulo,
            label = { Text(text = stringResource(R.string.titulo)) },
            onValueChange = { onValueChangeTitulo },
            singleLine = true,
            modifier = Modifier.focusRequester(focusRequester)
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = uIState.tarea.descripcion,
            label = { Text(text = stringResource(R.string.descripcion)) },
            onValueChange = { onValueChangeDescripcion }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = stringResource(R.string.modulo_asociado),
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 10.dp)
        )

        Row(
            modifier = Modifier
                .selectableGroup()
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            listaModulos.forEach { modulo ->
                Row(
                    modifier = Modifier.selectable(
                        selected = (modulo == eleccModulo),
                        onClick = {
                            eleccModulo = modulo
                            onCliclModulo
                        }
                    ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = (modulo == eleccModulo),
                        onClick = {
                            eleccModulo = modulo
                            onCliclModulo
                        }
                    )
                    Text(text = modulo)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = stringResource(R.string.urgente),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(10.dp)
            )
            Switch(
                checked = uIState.tarea.urgente,
                onCheckedChange = { onValueChangeUrgente}
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    onValueChangeInsertarTarea
                    focusRequester.requestFocus()
                }
            ) {
                Text(
                    text = stringResource(R.string.insertar),
                    fontWeight = FontWeight.Bold
                )
            }

            BotonSiguiente(onClick = onBotonSiguientePulsado)
        }

        HorizontalDivider(modifier = Modifier.padding(5.dp))
    }
}

@Composable
fun BotonSiguiente(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(onClick = onClick, modifier = modifier) {
        Text(text = stringResource(R.string.siguiente))
    }
}