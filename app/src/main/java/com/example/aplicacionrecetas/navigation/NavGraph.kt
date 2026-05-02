package com.example.aplicacionrecetas.navigation

import androidx.compose.foundation.gestures.ScrollableState
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.aplicacionrecetas.view.HomeScreenView
import com.example.aplicacionrecetas.view.DetalleScreenView
import com.example.aplicacionrecetas.viewmodel.RecetasViewModel


@Composable
fun NavGraph(viewModel: RecetasViewModel){

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ){
        composable(route = Screen.Home.route){
            HomeScreenView(
                viewModel = viewModel,
                alPulsarReceta = { recetaId ->
                    navController.navigate(Screen.Detalle.crearRuta(recetaId))
                }
            )
        }

        composable (
            route = Screen.Detalle.route,
            arguments = listOf(
                navArgument("recetaId"){ type = NavType.IntType}
            )
        ){
            backStackEntry ->
            val recetaId = backStackEntry.arguments?.getInt("recetaId") ?: 0
            DetalleScreenView(
                viewModel = viewModel,
                recetaId = recetaId,
                alVolver = { navController.popBackStack() }
            )
        }




    }

}