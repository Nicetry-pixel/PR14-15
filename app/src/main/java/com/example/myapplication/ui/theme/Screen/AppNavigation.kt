package com.example.myapplication.ui.theme.Screen

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

object Routes {
    const val LOGIN = "login"
    const val PROFILE = "profile"
    const val TODOS = "todos"
    const val EDIT_TODO = "edit_todo/{id}"
}

    @Composable
    fun AppNavigation(
        modifier: Modifier = Modifier,
        navController: NavHostController = rememberNavController(),
        startDestination: String = Routes.LOGIN
    ) {
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = modifier
        ) {
            composable(Routes.LOGIN) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(Routes.PROFILE) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    }
                )
            }

            composable(Routes.PROFILE) {
                ProfileScreen(
                    onLogoutClick = {
                        navController.navigate(Routes.LOGIN) {
                            popUpTo(Routes.PROFILE) { inclusive = true }
                        }
                    }
                )
            }

            composable(Routes.TODOS) {
                TodoScreen(
                    onTodoClick = { todoId ->
                        if (todoId.isNotBlank()) {
                            navController.navigate("edit_todo/$todoId") {
                                launchSingleTop = true
                            }
                        }
                    }
                )
            }

            composable(
                route = Routes.EDIT_TODO,
                arguments = listOf(
                    navArgument("id") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id") ?: ""

                ReviewScreen(
                    todoId = id,
                    onNavigateBack = {
                        navController.popBackStack(route = Routes.TODOS, inclusive = false)
                    }
                )
            }
        }
    }