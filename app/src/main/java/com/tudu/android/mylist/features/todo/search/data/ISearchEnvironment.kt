package com.tudu.android.mylist.features.todo.search.data

import com.tudu.android.mylist.model.ToDoList
import com.tudu.android.mylist.model.ToDoTask
import kotlinx.coroutines.flow.Flow

interface ISearchEnvironment {
    fun searchList(query: String): Flow<List<ToDoList>>
    suspend fun toggleTaskStatus(toDoTask: ToDoTask)
    suspend fun deleteTask(task: ToDoTask)
}
