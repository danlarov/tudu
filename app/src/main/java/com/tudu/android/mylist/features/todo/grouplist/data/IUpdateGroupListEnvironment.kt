package com.tudu.android.mylist.features.todo.grouplist.data

import com.tudu.android.mylist.foundation.wrapper.DateTimeProvider
import com.tudu.android.mylist.model.GroupIdWithList
import kotlinx.coroutines.flow.Flow

interface IUpdateGroupListEnvironment {
    val dateTimeProvider: DateTimeProvider
    fun getListWithUnGroupList(groupId: String): Flow<List<GroupIdWithList>>
    suspend fun updateList(data: List<GroupIdWithList>)
}
