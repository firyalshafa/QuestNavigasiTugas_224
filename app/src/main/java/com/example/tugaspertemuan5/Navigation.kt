package com.example.tugaspertemuan5

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun Navigation(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "beranda"){
        composable("beranda") { BerandaScreen(navController) }
        composable("formulir") { FormulirScreen(navController) }
        composable("list") { ListScreen(navController) }

    }

}