package com.example.ud6_ejemplo1.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.ud6_ejemplo1.PantallaCargando
import com.example.ud6_ejemplo1.PantallaError
import com.example.ud6_ejemplo1.R
import com.example.ud6_ejemplo1.modelo.Personaje

@Composable
fun PantallaPersonajes(
    personajesUIState: PersonajesUIState,
    onVerNavesPulsado: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (personajesUIState) {
            is PersonajesUIState.Cargando -> PantallaCargando(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )
            is PersonajesUIState.Exito -> ListaPersonajes(
                personajes = personajesUIState.personajes,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )
            is PersonajesUIState.Error -> PantallaError(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )
        }

        Button(
            onClick = onVerNavesPulsado,
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = stringResource(R.string.ver_naves))
        }
    }
}

@Composable
fun ListaPersonajes(
    personajes: List<Personaje>,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(personajes) { personaje ->
            Box(modifier = Modifier.padding(8.dp)) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(text = personaje.nombre)
                    Text(text = personaje.genero)
                    HorizontalDivider()
                }
            }
        }
    }
}