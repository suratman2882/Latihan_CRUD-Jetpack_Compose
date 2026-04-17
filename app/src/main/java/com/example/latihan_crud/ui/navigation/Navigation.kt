package com.example.latihan_crud.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.latihan_crud.viewmodel.TaskViewModel
import com.example.latihan_crud.ui.screens.*

@Composable
fun AppNavigation(viewModel: TaskViewModel) {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "list") {

        composable("list") {
            TaskListScreen(navController, viewModel)
        }

        composable("form") {
            TaskFormScreen(navController, viewModel)
        }
    }
}