package com.example.ternakrafli.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ternakrafli.ui.screens.HewanFormScreen
import com.example.ternakrafli.ui.screens.HomeScreen
import com.example.ternakrafli.ui.screens.LoginScreen
import com.example.ternakrafli.ui.screens.RegisterScreen
import com.example.ternakrafli.viewmodel.TernakViewModel

@Composable
fun TernakNavHost(vm: TernakViewModel) {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = Routes.LOGIN) {
        composable(Routes.LOGIN) {
            LoginScreen(
                vm,
                onSuccess = {
                    nav.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onRegister = { nav.navigate(Routes.REGISTER) }
            )
        }
        composable(Routes.REGISTER) {
            RegisterScreen(
                vm,
                onRegistered = { nav.popBackStack() },
                onBack = { nav.popBackStack() }
            )
        }
        composable(Routes.HOME) {
            HomeScreen(
                vm,
                onLogout = {
                    nav.navigate(Routes.LOGIN) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                },
                onAdd = { nav.navigate(Routes.FORM) },
                onEdit = { nav.navigate("${Routes.FORM}/${it.id}") }
            )
        }
        composable(
            route = Routes.EDIT_FORM,
            arguments = listOf(navArgument(Routes.ITEM_ID) { type = NavType.IntType })
        ) { entry ->
            val itemId = entry.arguments?.getInt(Routes.ITEM_ID)
            val item = vm.state.collectAsState().value.items.firstOrNull { it.id == itemId }
            HewanFormScreen(
                vm,
                item,
                onSaved = { nav.popBackStack() },
                onBack = { nav.popBackStack() }
            )
        }
        composable(Routes.FORM) {
            HewanFormScreen(
                vm,
                null,
                onSaved = { nav.popBackStack() },
                onBack = { nav.popBackStack() }
            )
        }
    }
}
