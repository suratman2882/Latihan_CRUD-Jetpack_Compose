package com.example.latihan_crud.ui.state

import com.example.latihan_crud.model.Task

data class TaskListUiState(
    val tasks: List<Task> = emptyList()
)
