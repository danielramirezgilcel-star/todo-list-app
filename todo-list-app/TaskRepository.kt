package com.example.todolistapp

import kotlinx.coroutines.flow.Flow

class TaskRepository(
    private val dao: TaskDao
) {

    fun getTasks(): Flow<List<Task>> {
        return dao.getAllTasks()
    }

    suspend fun insertTask(task: Task) {
        dao.insertTask(task)
    }
}