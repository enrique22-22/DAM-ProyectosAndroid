package com.example.ud6_ejemplo1.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ud6_ejemplo1.PantallaCargando
import com.example.ud6_ejemplo1.PantallaError
import com.example.ud6_ejemplo1.modelo.Naves

@Composable
fun PantallaNaves(
    navesUIState: NavesUIState,
    modifier: Modifier = Modifier
) {
    when (navesUIState) {
        is NavesUIState.Cargando -> PantallaCargando(modifier = modifier.fillMaxSize())
        is NavesUIState.Exito -> ListaNaves(
            naves = navesUIState.naves,
            modifier = modifier.fillMaxWidth()
        )
        is NavesUIState.Error -> PantallaError(modifier = modifier.fillMaxWidth())
    }
}

@Composable
fun ListaNaves(
    naves: List<Naves>,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(naves) { nave ->
            Box(modifier = Modifier.padding(8.dp)) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(text = nave.nombre)
                    Text(text = nave.tamanyo)
                    HorizontalDivider()
                }
            }
        }
    }
}