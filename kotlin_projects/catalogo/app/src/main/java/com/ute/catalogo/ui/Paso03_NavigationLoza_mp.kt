package com.ute.catalogo.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.*
import androidx.navigation.compose.*
import com.ute.catalogo.viewmodel.ProductosViewModelLozaPaso2

sealed class Ruta(val path: String) {
    object Lista : Ruta("empleados")
    object Detalle : Ruta("empleados/{id}") {
        fun conId(id: Int) = "empleados/$id"
    }
    object Perfil : Ruta("perfil")
}

data class ItemNav(
    val ruta: Ruta,
    val etiqueta: String,
    val iconoActivo: ImageVector,
    val iconoInactivo: ImageVector
)

@Composable
fun Paso03_NavigationLoza_mp() {
    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = backStackEntry?.destination?.route

    val itemsNav = listOf(
        ItemNav(Ruta.Lista, "Empleados", Icons.Filled.People, Icons.Outlined.People),
        ItemNav(Ruta.Perfil, "Perfil", Icons.Filled.AccountCircle, Icons.Outlined.AccountCircle),
    )

    val rutasConBar = listOf(Ruta.Lista.path, Ruta.Perfil.path)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        when (rutaActual) {
                            Ruta.Lista.path -> "Recursos Humanos"
                            Ruta.Perfil.path -> "Perfil"
                            else -> "Detalle del empleado"
                        },
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    if (rutaActual !in rutasConBar) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.Default.ArrowBack, "Volver")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            if (rutaActual in rutasConBar) {
                NavigationBar {
                    itemsNav.forEach { item ->
                        val sel = rutaActual == item.ruta.path
                        NavigationBarItem(
                            selected = sel,
                            onClick = {
                                navController.navigate(item.ruta.path) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    if (sel) item.iconoActivo else item.iconoInactivo,
                                    item.etiqueta
                                )
                            },
                            label = { Text(item.etiqueta) }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Ruta.Lista.path,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Ruta.Lista.path) {
                val vm: ProductosViewModelLozaPaso2 = viewModel()
                val uiState by vm.uiState.collectAsStateWithLifecycle()
                val busqueda by vm.busqueda.collectAsStateWithLifecycle()

                ListaProductosContent_mp(
                    uiState = uiState,
                    busqueda = busqueda,
                    onBusqueda = { vm.actualizarBusqueda(it) },
                    onRecargar = { vm.recargar() },
                    onVerDetalle = { id ->
                        navController.navigate(Ruta.Detalle.conId(id))
                    }
                )
            }

            composable(
                route = Ruta.Detalle.path,
                arguments = listOf(
                    navArgument("id") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("id") ?: return@composable
                DetalleProductoSimple_mp(
                    productoId = id,
                    onVolver = { navController.popBackStack() }
                )
            }

            composable(Ruta.Perfil.path) {
                PantallaPerfilSimple_mp()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Paso03_Preview() {
    MaterialTheme { Paso03_NavigationLoza_mp() }
}