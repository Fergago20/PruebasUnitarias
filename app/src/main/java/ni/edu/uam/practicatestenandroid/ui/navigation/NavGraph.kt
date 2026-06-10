package ni.edu.uam.practicatestenandroid.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import ni.edu.uam.practicatestenandroid.services.ServicioTarea
import ni.edu.uam.practicatestenandroid.ui.screens.AgregarTareaScreen
import ni.edu.uam.practicatestenandroid.ui.screens.ListaTareasScreen

sealed class Screen(val route: String) {
    object Lista : Screen("lista")
    object Agregar : Screen("agregar")
    object Editar : Screen("editar/{tareaId}") {
        fun createRoute(tareaId: Long) = "editar/$tareaId"
    }
}

@Composable
fun SetupNavGraph(
    navController: NavHostController,
    servicioTarea: ServicioTarea
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Lista.route
    ) {
        composable(Screen.Lista.route) {
            ListaTareasScreen(
                servicioTarea = servicioTarea,
                onAgregarTarea = {
                    navController.navigate(Screen.Agregar.route)
                },
                onEditarTarea = { id ->
                    navController.navigate(Screen.Editar.createRoute(id))
                }
            )
        }
        composable(Screen.Agregar.route) {
            AgregarTareaScreen(
                servicioTarea = servicioTarea,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(
            route = Screen.Editar.route,
            arguments = listOf(navArgument("tareaId") { type = NavType.LongType })
        ) { backStackEntry ->
            val tareaId = backStackEntry.arguments?.getLong("tareaId") ?: -1L
            AgregarTareaScreen(
                servicioTarea = servicioTarea,
                tareaId = tareaId,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
