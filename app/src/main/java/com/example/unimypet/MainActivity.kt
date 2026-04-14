package com.example.unimypet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.unimypet.navigation.Screen
import com.example.unimypet.navigation.bottomNavItems
import com.example.unimypet.screens.AudioCareScreen
import com.example.unimypet.screens.CatalogScreen
import com.example.unimypet.screens.GalleryScreen
import com.example.unimypet.screens.PetDetailScreen
import com.example.unimypet.screens.ProductDetailScreen
import com.example.unimypet.ui.theme.UnimyPetTheme

/**
 * Activity principal de la aplicación UnimyPet.
 * Configura el tema, la navegación y el layout base con
 * barra de navegación inferior.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnimyPetTheme {
                UnimyPetApp()
            }
        }
    }
}

/**
 * Composable raíz de la aplicación.
 * Configura el Scaffold principal con la barra de navegación inferior
 * y el NavHost para la navegación entre pantallas.
 */
@Composable
fun UnimyPetApp() {
    val navController = rememberNavController()

    // Observar la ruta actual para resaltar el item correcto
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Determinar si se debe mostrar la barra de navegación inferior
    // (ocultar en pantallas de detalle)
    val showBottomBar = currentRoute in listOf(
        Screen.Catalog.route,
        Screen.Gallery.route,
        Screen.AudioCare.route
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (showBottomBar) {
                UnimyPetBottomBar(
                    navController = navController,
                    currentRoute = currentRoute
                )
            }
        }
    ) { innerPadding ->
        UnimyPetNavHost(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

/**
 * Barra de navegación inferior con las 3 secciones principales.
 * Resalta el item activo y navega sin duplicar la pila.
 */
@Composable
private fun UnimyPetBottomBar(
    navController: NavHostController,
    currentRoute: String?
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.primary
    ) {
        bottomNavItems.forEach { screen ->
            val isSelected = currentRoute == screen.route
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = screen.icon,
                        contentDescription = screen.title
                    )
                },
                label = {
                    Text(
                        text = screen.title,
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                selected = isSelected,
                onClick = {
                    if (currentRoute != screen.route) {
                        navController.navigate(screen.route) {
                            // Evitar acumular múltiples copias en la pila
                            popUpTo(Screen.Catalog.route) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    }
}

/**
 * NavHost principal que define todas las rutas de la aplicación.
 * Incluye animaciones de transición entre pantallas.
 */
@Composable
private fun UnimyPetNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Catalog.route,
        modifier = modifier,
        enterTransition = {
            fadeIn(animationSpec = tween(300))
        },
        exitTransition = {
            fadeOut(animationSpec = tween(300))
        }
    ) {
        // Pantalla de catálogo de productos
        composable(route = Screen.Catalog.route) {
            CatalogScreen(navController = navController)
        }

        // Pantalla de galería de mascotas
        composable(route = Screen.Gallery.route) {
            GalleryScreen(navController = navController)
        }

        // Pantalla de cuidados con audio
        composable(route = Screen.AudioCare.route) {
            AudioCareScreen()
        }

        // Detalle de producto (con ID como argumento)
        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(
                navArgument("productId") {
                    type = NavType.IntType
                }
            ),
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Start,
                    animationSpec = tween(300)
                )
            },
            exitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.End,
                    animationSpec = tween(300)
                )
            }
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: 0
            ProductDetailScreen(
                productId = productId,
                navController = navController
            )
        }

        // Detalle de mascota (con ID como argumento)
        composable(
            route = Screen.PetDetail.route,
            arguments = listOf(
                navArgument("petId") {
                    type = NavType.IntType
                }
            ),
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Start,
                    animationSpec = tween(300)
                )
            },
            exitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.End,
                    animationSpec = tween(300)
                )
            }
        ) { backStackEntry ->
            val petId = backStackEntry.arguments?.getInt("petId") ?: 0
            PetDetailScreen(
                petId = petId,
                navController = navController
            )
        }
    }
}