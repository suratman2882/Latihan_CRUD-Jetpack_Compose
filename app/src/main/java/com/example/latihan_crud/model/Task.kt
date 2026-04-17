package com.example.latihan_crud.model

import com.google.gson.annotations.SerializedName

data class Task(
    val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val priority: String = "Low", // Nilai: "Low", "Medium", "High"
    val category: String = "Work", // Nilai: "Work", "Personal", "Other"
    val isUrgent: Boolean = false,
    val progress: Float = 0f, //Nilai: 0.0f samap 1.0f
    val labels: List<String> = emptyList() //Contoh: ["Home", "Urgent"]
)