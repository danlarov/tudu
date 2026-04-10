package com.tudu.android.mylist.features.todo.main.data

import com.tudu.android.mylist.foundation.wrapper.DateTimeProvider
import com.tudu.android.mylist.model.ToDoGroup
import com.tudu.android.mylist.model.ToDoList
import com.tudu.android.mylist.model.ToDoTaskOverallCount
import kotlinx.coroutines.flow.Flow

interface IToDoMainEnvironment {
    val dateTimeProvider: DateTimeProvider
    fun getGroup(): Flow<List<ToDoGroup>>
    fun getOverallCount(): Flow<ToDoTaskOverallCount>
    suspend fun deleteList(list: ToDoList)
}
