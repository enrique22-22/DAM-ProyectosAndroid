package com.example.ud6_ejemplo3.ui.pantallas

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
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
import com.example.ud6_ejemplo3.modelo.Coche
import com.example.ud6_ejemplo3.ui.CocheUIState

@Composable
fun PantallaCoches(
    appUIState: CocheUIState,
    onCochesObtenidos: () -> Unit,
    onCochePulsado: (Coche) -> Unit,
    onCocheEliminado: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    when (appUIState) {
        is CocheUIState.Cargando -> PantallaCargando(modifier = modifier.fillMaxSize())
        is CocheUIState.Error -> PantallaError(modifier = modifier.fillMaxWidth())
        is CocheUIState.ObtenerExito -> PantallaListaCoches(
            lista = appUIState.coches,
            onCochePulsado = onCochePulsado,
            onCocheEliminado = onCocheEliminado,
            modifier = modifier.fillMaxWidth()
        )
        is CocheUIState.CrearExito -> onCochesObtenidos()
        is CocheUIState.ActualizarExito -> onCochesObtenidos()
        is CocheUIState.EliminarExito -> onCochesObtenidos()
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PantallaListaCoches(
    lista: List<Coche>,
    onCochePulsado: (Coche) -> Unit,
    onCocheEliminado: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(lista) { coche ->
            Box(
                modifier = Modifier
                    .padding(8.dp)
                    .combinedClickable(
                        onClick = { onCochePulsado(coche) },
                        onLongClick = { onCocheEliminado(coche.id) }
                    )
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = coche.marca)
                    Text(text = coche.modelo)
                    Text(text = coche.matricula)
                    HorizontalDivider()
                }
            }
        }
    }
}