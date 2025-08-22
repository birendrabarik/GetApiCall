package com.example.getapicall.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.getapicall.presentation.login.LoginScreen
import com.example.getapicall.presentation.register.RegiSterscreen

@Composable
fun MainNavGraph(navController: NavHostController = rememberNavController()) {

    NavHost(navController , startDestination = "login") {

        composable("login") {
            LoginScreen(
                onLoginClick = { userName ->
                    navController.navigate("register/$userName")
                }
            )
        }


        composable(
            "register/{username}",
            arguments = listOf(navArgument("username") { type = NavType.StringType })
        ) { backStackEntry ->
            val username = backStackEntry.arguments?.getString("username") ?: ""
            RegiSterscreen(
                username = username,
                onBackClick = { navController.popBackStack() }
            )
        }

    }

}