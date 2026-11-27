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
    const val TODOS = "todos"
    const val EDIT_TODO = "edit_todo/{id}/{title}/{completed}"

    fun editTodoRoute(id: String, title: String, completed: Boolean): String {
        val encodedTitle = Uri.encode(title)
        return "edit_todo/$id/$encodedTitle/$completed"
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
                        navController.navigate(Routes.TODOS) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    }
                )
            }

            composable(Routes.TODOS) {
                TodoScreen(
                    onTodoClick = { selectedTodo ->
                        navController.navigate(
                            Routes.editTodoRoute(
                                id = selectedTodo.id,
                                title = selectedTodo.todo,
                                completed = selectedTodo.completed
                            )
                        )
                    }
                )
            }

            composable(
                route = Routes.EDIT_TODO,
                arguments = listOf(
                    navArgument("id") { type = NavType.StringType },
                    navArgument("title") { type = NavType.StringType },
                    navArgument("completed") { type = NavType.BoolType }
                )
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id") ?: ""
                val title = backStackEntry.arguments?.getString("title") ?: ""
                val completed = backStackEntry.arguments?.getBoolean("completed") ?: false

                ReviewScreen(
                    todoId = id,
                    initialTodoText = title,
                    initialCompleted = completed,
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}