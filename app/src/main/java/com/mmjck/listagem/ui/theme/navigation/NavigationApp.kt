package com.mmjck.listagem.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mmjck.listagem.ui.screens.AddItem.AddItemScreen
import com.mmjck.listagem.ui.screens.Details.ItemDetailsScreen
import com.mmjck.listagem.ui.screens.Details.ItemDetailsViewModel
import com.mmjck.listagem.ui.screens.Home.homeScreen
import com.mmjck.listagem.ui.screens.Login.LoginScreen


@Composable
fun NavigationApp (){
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination =  Route.Login.path) {
        composable(route = Route.Login.path){
            LoginScreen(navController = nav)
        }

        composable(route = Route.Home.path) {
            homeScreen(navController = nav)
        }

        composable(route = Route.AddItem.path) {
            AddItemScreen(navController = nav)
        }

        composable(route = Route.Details.path,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) {backStackEntry ->
//            ItemDetailsScreen(navController = nav)
            val vm: ItemDetailsViewModel = viewModel(backStackEntry)
            ItemDetailsScreen(navController = nav, vm = vm)
        }
    }
}

sealed class Route(val path: String) {
    object Login : Route("login")
    object Home : Route("home")
    object AddItem : Route("addItem")
    object Details : Route("details/{id}") {
        fun build(id: Int) = "details/$id"
    }
}