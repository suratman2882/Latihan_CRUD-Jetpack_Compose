package com.example.latihan_crud.viewmodel

import androidx.lifecycle.ViewModel
import com.example.latihan_crud.model.Task
import com.example.latihan_crud.ui.state.TaskFormState
import com.example.latihan_crud.ui.state.TaskListUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TaskViewModel : ViewModel(){

    private val _listUiState = MutableStateFlow(TaskListUiState())
    val listUiState = _listUiState.asStateFlow()

    private val _formState = MutableStateFlow(TaskFormState())
    val formState = _formState.asStateFlow()

    private var idCounter = 1

    fun updateTitle(newTitle: String){
        _formState.update { it.copy(title = newTitle) }
    }

    fun updateDescription(desc: String){
        _formState.update { it.copy(description = desc) }
    }

    fun updatePriority(priority: String){
        _formState.update { it.copy(priority = priority) }
    }

    fun toggleLabel(label: String){
        _formState.update { state ->
            val newLabels =
                if (state.labels.contains(label)) {
                    state.labels - label
                } else {
                    state.labels + label
                }

            state.copy(labels = newLabels)
        }
    }

    fun saveTask() {
        val form = _formState.value

        if (form.title.isBlank()) return

        val newTask = Task(
            id = idCounter++,
            title = form.title,
            description = form.description,
            priority = form.priority,
            labels = form.labels
        )

        _listUiState.update { state ->
            state.copy(tasks = state.tasks + newTask)
        }

        clearForm()
    }

    fun deleteTask(id: Int) {
        _listUiState.update { state ->
            state.copy(tasks = state.tasks.filter { it.id != id })
        }
    }

    fun clearForm() {
        _formState.value = TaskFormState()
    }

    fun loadTaskForEdit(task: Task){
        _formState.value = TaskFormState(
            title = task.title,
            description = task.description,
            priority = task.priority,
            labels = task.labels
        )
    }
}