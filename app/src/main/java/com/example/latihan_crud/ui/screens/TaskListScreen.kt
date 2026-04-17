package com.example.latihan_crud.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.latihan_crud.viewmodel.TaskViewModel

@Composable
fun TaskListScreen(navController: NavController, viewModel: TaskViewModel) {
    val state by viewModel.listUiState.collectAsState()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {
                viewModel.clearForm()
                navController.navigate("form")
            }) {
                Text("+")
            }
        }
    ) { padding ->

        LazyColumn(modifier = Modifier.padding(padding)) {
            items(state.tasks) { task ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Column(Modifier.padding(8.dp)) {
                        Text(task.title)
                        Text(task.description)

                        Row {
                            Button(onClick = {
                                viewModel.loadTaskForEdit(task)
                                navController.navigate("form")
                            }) {
                                Text("Edit")
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            Button(onClick = {
                                viewModel.deleteTask(task.id)
                            }) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}