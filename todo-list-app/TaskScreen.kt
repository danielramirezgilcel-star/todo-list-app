package com.example.todolistapp

import androidx.compose.runtime.*

@Composable
fun TaskScreen() {

    var taskText by remember {
        mutableStateOf("")
    }

    val sampleTasks = listOf(
        "Comprar leche",
        "Hacer tarea",
        "Leer un libro"
    )

    TaskUI(
        taskText = taskText,
        onTaskChange = {
            taskText = it
        },
        onAddTask = {
            taskText = ""
        },
        tasks = sampleTasks
    )
}