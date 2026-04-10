package com.tudu.android.mylist.features.todo.group.data

import com.tudu.android.mylist.foundation.wrapper.DateTimeProvider
import com.tudu.android.mylist.foundation.wrapper.IdProvider
import com.tudu.android.mylist.model.ToDoGroup
import kotlinx.coroutines.flow.Flow

interface ICreateGroupEnvironment {
    val idProvider: IdProvider
    val dateTimeProvider: DateTimeProvider
    suspend fun getGroup(groupId: String): Flow<ToDoGroup>
    suspend fun createGroup(name: String): Flow<String>
    suspend fun renameGroup(groupId: String, name: String): Flow<Any>
}
