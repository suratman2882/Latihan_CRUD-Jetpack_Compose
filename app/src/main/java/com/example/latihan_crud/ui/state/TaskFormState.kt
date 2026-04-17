package com.example.latihan_crud.ui.state

data class TaskFormState(
    val title: String = "",
    val description: String = "",
    val priority: String = "Low",
    val category: String = "Work",
    val isUrgent: Boolean = false,
    val progress: Float = 0f,
    val labels: List<String> = emptyList()
)