package com.tudu.android.mylist.features.dashboard.data

import com.tudu.android.mylist.model.ToDoTaskDiff
import com.tudu.android.mylist.model.User
import kotlinx.coroutines.flow.Flow

interface IDashboardEnvironment {
    fun getUser(): Flow<User>
    fun listenToDoTaskDiff(): Flow<ToDoTaskDiff>
}
