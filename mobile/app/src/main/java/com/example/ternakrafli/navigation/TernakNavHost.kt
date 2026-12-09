package com.example.ternakrafli.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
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
