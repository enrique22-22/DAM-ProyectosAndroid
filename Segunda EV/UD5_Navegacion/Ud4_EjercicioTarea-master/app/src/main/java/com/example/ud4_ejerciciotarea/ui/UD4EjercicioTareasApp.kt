package com.example.ud4_ejerciciotarea.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import com.example.ud4_ejerciciotarea.R
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ud4_ejerciciotarea.modelo.TareaUIState
import com.example.ud4_ejerciciotarea.ui.theme.arrow_back

enum class Pantallas(@StringRes val titulo: Int) {
    PantallaMaterias(titulo = R.string.pantalla_materias),
    PantallaListas(titulo = R.string.pantalla_listas)
}

@Composable
fun UD4EjercicioTareasApp(
    viewModel: TareaViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val pilaRetroceso by navController.currentBackStackEntryAsState()

    val pantallaActual = Pantallas.valueOf(
        pilaRetroceso?.destination?.route ?: Pantallas.PantallaMaterias.name
    )

    Scaffold(
        topBar = {
            AppTopBar(
                pantallaActual = pantallaActual,
                puedeNavegarAtras = navController.previousBackStackEntry != null,
                onNavegarAtras = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->

        val uiState by viewModel.tareaUIState.collectAsState()

        NavHost(
            navController = navController,
            startDestination = Pantallas.PantallaMaterias.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = Pantallas.PantallaMaterias.name) {
                PantallaInicio(
                    uIState = uiState,
                    onValueChangeTitulo = { viewModel.actualizarTitulo(it) },
                    onValueChangeDescripcion = { viewModel.actualizarDescripcion(it) },
                    onClickModulo = { viewModel.actualizarModulo(it) },
                    onValueChangeUrgente = { viewModel.actualizarUrgente(it) },
                    onClickInsertarTarea = { viewModel.insertarTarea() },
                    onBotonSiguientePulsado = {
                        navController.navigate(Pantallas.PantallaListas.name)
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }

            composable(route = Pantallas.PantallaListas.name) {
                SegundaPantalla(
                    uIState = uiState,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    pantallaActual: Pantallas,
    puedeNavegarAtras: Boolean,
    onNavegarAtras: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(text = stringResource(id = pantallaActual.titulo)) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        navigationIcon = {
            if (puedeNavegarAtras) {
                IconButton(onClick = onNavegarAtras) {
                    Icon(
                        imageVector = arrow_back,
                        contentDescription = stringResource(id = R.string.atras)
                    )
                }
            }
        },
        modifier = modifier
    )
}