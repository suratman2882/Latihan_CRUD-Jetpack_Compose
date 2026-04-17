package com.example.latihan_crud.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.latihan_crud.viewmodel.TaskViewModel

@Composable
fun TaskFormScreen(navController: NavController, viewModel: TaskViewModel) {

    val form by viewModel.formState.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {

        OutlinedTextField(
            value = form.title,
            onValueChange = { viewModel.updateTitle(it) },
            label = { Text("Title") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = form.description,
            onValueChange = { viewModel.updateDescription(it) },
            label = { Text("Description") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = form.priority,
            onValueChange = { viewModel.updatePriority(it) },
            label = { Text("Priority") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            viewModel.saveTask()
            navController.popBackStack()
        }) {
            Text("Save")
        }
    }
}