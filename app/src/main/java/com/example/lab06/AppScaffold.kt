package com.example.lab06

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScaffold(navController: NavHostController) {
    val counter = remember { mutableStateOf(0) }

    Scaffold(
        topBar = { CustomTopBar(navController) },
        bottomBar = { CustomBottomBar(navController) },
        floatingActionButton = { CustomFAB(counter) },
        content = { padding ->
            NavigationHost(navController, padding, counter.value)
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(navController: NavHostController) {
    TopAppBar(
        title = { Text(text = "Lab06") },
        navigationIcon = {
            IconButton(onClick = { /* Drawer opcional */ }) {
                Icon(Icons.Rounded.Menu, contentDescription = "Menu")
            }
        },
        actions = {
            IconButton(onClick = { /* acción buscar */ }) {
                Icon(Icons.Rounded.Search, contentDescription = "Buscar")
            }
            IconButton(onClick = { navController.navigate("perfil") }) {
                Icon(Icons.Outlined.AccountCircle, contentDescription = "Perfil")
            }
        }
    )
}

@Composable
fun CustomBottomBar(navController: NavHostController) {
    BottomAppBar {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            IconButton(onClick = { navController.navigate("build") }) {
                Icon(Icons.Filled.Build, contentDescription = "Build")
            }
            IconButton(onClick = { navController.navigate("menu") }) {
                Icon(Icons.Filled.Menu, contentDescription = "Menu")
            }
            IconButton(onClick = { navController.navigate("favorite") }) {
                Icon(Icons.Filled.Favorite, contentDescription = "Favorite")
            }
            IconButton(onClick = { navController.navigate("delete") }) {
                Icon(Icons.Filled.Delete, contentDescription = "Delete")
            }
        }
    }
}

@Composable
fun CustomFAB(counter: MutableState<Int>) {
    FloatingActionButton(onClick = { counter.value++ }) {
        Text("${counter.value}", fontSize = 24.sp)
    }
}

@Composable
fun NavigationHost(navController: NavHostController, padding: PaddingValues, counter: Int) {
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = Modifier.padding(padding)
    ) {
        composable("home") { CustomContent(counter) }
        composable("perfil") { PerfilScreen() }
        composable("build") { BuildScreen() }
        composable("menu") { MenuScreen() }
        composable("favorite") { FavoriteScreen() }
        composable("delete") { DeleteScreen() }
    }
}

@Composable
fun CustomContent(counter: Int) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Pantalla principal (Home)", fontSize = 22.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Has presionado el FAB $counter veces")
    }
}

@Composable
fun PerfilScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("👤 Perfil de Usuario", fontSize = 22.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Nombre: Leonel Portillo")
        Text("Correo: Leonel.Portillo@example.com")
    }
}

@Composable
fun BuildScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Pantalla de Herramientas (Build)", fontSize = 22.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Aquí podrías configurar opciones avanzadas.")
    }
}

@Composable
fun MenuScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Pantalla de Menú", fontSize = 22.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Aquí se mostraría un listado de opciones o categorías.")
    }
}

@Composable
fun FavoriteScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Pantalla de Favoritos", fontSize = 22.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Aquí aparecerán tus elementos guardados.")
    }
}

@Composable
fun DeleteScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Pantalla de Eliminar", fontSize = 22.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Aquí podrías borrar registros o elementos.")
    }
}

