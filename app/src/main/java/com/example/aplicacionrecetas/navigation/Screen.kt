package com.example.aplicacionrecetas.navigation

sealed class Screen(val route: String){

    object Home : Screen("home")

    object Detalle : Screen("detalle/{recetaId}"){
        fun crearRuta(recetaId : Int) : String= "detalle/$recetaId"
    }
}