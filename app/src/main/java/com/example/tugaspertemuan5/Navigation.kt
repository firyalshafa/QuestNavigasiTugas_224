package com.example.tugaspertemuan5

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.Modifier
import androidx.navigation.NavType // Import baru untuk tipe argumen
import androidx.navigation.navArgument // Import baru untuk mendefinisikan argumen

@Composable
fun Navigation(modifier: Modifier = Modifier){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "beranda",
        modifier = modifier
    ){
        composable("beranda") { BerandaScreen(navController) }

        composable("formulir") { FormulirScreen(navController) }


        composable(
            route = "list/{nama}/{jk}/{status}/{alamat}",
            arguments = listOf(
                navArgument("nama") { type = NavType.StringType },
                navArgument("jk") { type = NavType.StringType },
                navArgument("status") { type = NavType.StringType },
                navArgument("alamat") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            ListScreen(
                navController = navController,
                nama = backStackEntry.arguments?.getString("nama") ?: "Data Kosong",
                jk = backStackEntry.arguments?.getString("jk") ?: "Data Kosong",
                status = backStackEntry.arguments?.getString("status") ?: "Data Kosong",
                alamat = backStackEntry.arguments?.getString("alamat") ?: "Data Kosong"
            )
        }
    }
}