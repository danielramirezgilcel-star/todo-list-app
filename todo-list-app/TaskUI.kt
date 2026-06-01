package com.example.todolistapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TaskUI(
    taskText: String,
    onTaskChange: (String) -> Unit,
    onAddTask: () -> Unit,
    tasks: List<String>
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Lista de Tareas",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = taskText,
            onValueChange = onTaskChange,
            label = {
                Text("Nueva tarea")
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onAddTask
        ) {
            Text("Guardar tarea")
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            items(tasks) { task ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {

                    Text(
                        text = task,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}