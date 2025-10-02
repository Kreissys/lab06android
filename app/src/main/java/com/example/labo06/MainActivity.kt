package com.example.labo06

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.labo06.ui.theme.AppTheme

// Screens simples para el lab (sin Navigation-Compose)
enum class Screen { HOME, PROFILE, SEARCH, BUILD, MENU, FAVORITE, DELETE }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                // Llama al Scaffold que pide el lab
                CustomScaffold()
            }
        }
    }
}

/* ============================
   PARTE 1 – PLANTILLA BÁSICA
   ============================ */

// Función Composable que crea un Scaffold personalizado (según el enunciado)
@Composable
fun CustomScaffold() {
    // Estado “de la pantalla” para simular navegación básica
    var currentScreen by rememberSaveable { mutableStateOf(Screen.HOME) }
    // Estado del contador que modifica el FAB
    var fabCount by rememberSaveable { mutableStateOf(0) }

    Scaffold(
        // Barra superior
        topBar = {
            CustomTopBar(
                onClickMenu = { /* opcional: podrías abrir drawer si lo agregas */ },
                onClickSearch = { currentScreen = Screen.SEARCH },
                onClickProfile = { currentScreen = Screen.PROFILE }
            )
        },

        // Barra inferior distribuida uniformemente
        bottomBar = {
            CustomBottomBar(
                onHome = { currentScreen = Screen.HOME },
                onBuild = { currentScreen = Screen.BUILD },
                onFavorite = { currentScreen = Screen.FAVORITE },
                onDelete = { currentScreen = Screen.DELETE },
                onMenu = { currentScreen = Screen.MENU }
            )
        },

        // Botón flotante personalizado
        floatingActionButton = {
            CustomFAB(onClick = { fabCount++ })
        },

        // Contenido principal
        content = { padding ->
            CustomContent(
                padding = padding,
                screen = currentScreen,
                fabCount = fabCount
            )
        }
    )
}

/* ----------------------
   Top App Bar (M3)
   ---------------------- */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(
    onClickMenu: () -> Unit,
    onClickSearch: () -> Unit,
    onClickProfile: () -> Unit
) {
    TopAppBar(
        navigationIcon = {
            IconButton(onClick = onClickMenu) {
                Icon(imageVector = Icons.Filled.Menu, contentDescription = "Menú")
            }
        },
        title = { Text(text = "Sample Title") },
        actions = {
            IconButton(onClick = onClickSearch) {
                Icon(imageVector = Icons.Rounded.Search, contentDescription = "Buscar")
            }
            IconButton(onClick = onClickProfile) {
                Icon(imageVector = Icons.Outlined.AccountCircle, contentDescription = "Perfil")
            }
        }
    )
}

/* ----------------------
   Bottom Bar (M3)
   ---------------------- */
@Composable
fun CustomBottomBar(
    onHome: () -> Unit,
    onBuild: () -> Unit,
    onFavorite: () -> Unit,
    onDelete: () -> Unit,
    onMenu: () -> Unit
) {
    BottomAppBar {
        // Distribución uniforme a lo largo de la barra (requisito del lab)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            IconButton(onClick = onHome) {
                Icon(Icons.Filled.Home, contentDescription = "Inicio")
            }
            IconButton(onClick = onBuild) {
                Icon(Icons.Filled.Build, contentDescription = "Build")
            }
            IconButton(onClick = onFavorite) {
                Icon(Icons.Filled.Favorite, contentDescription = "Favoritos")
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Filled.Delete, contentDescription = "Eliminar")
            }
            IconButton(onClick = onMenu) {
                Icon(Icons.Filled.Menu, contentDescription = "Menú")
            }
        }
    }
}

/* ----------------------
   Floating Action Button
   ---------------------- */
@Composable
fun CustomFAB(onClick: () -> Unit) {
    FloatingActionButton(onClick = onClick) {
        Text(text = "+", fontSize = 24.sp)
    }
}

/* ----------------------
   Contenido principal
   ---------------------- */
@Composable
fun CustomContent(
    padding: PaddingValues,
    screen: Screen,
    fabCount: Int
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (screen) {
            Screen.HOME -> {
                Text("My app content", fontSize = 20.sp)
                Spacer(Modifier.height(16.dp))
                Text(
                    "FAB presionado: $fabCount vez/veces",
                    fontWeight = FontWeight.Bold
                )
            }
            Screen.PROFILE -> SimpleScreen("Perfil de usuario")
            Screen.SEARCH -> SimpleScreen("Búsqueda")
            Screen.BUILD -> SimpleScreen("Build")
            Screen.MENU -> SimpleScreen("Menú")
            Screen.FAVORITE -> SimpleScreen("Favorite")
            Screen.DELETE -> SimpleScreen("Delete")
        }
    }
}

/* ----------------------
   Vista simple reutilizable
   ---------------------- */
@Composable
fun SimpleScreen(title: String) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = title, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
    }
}
