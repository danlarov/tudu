package com.tudu.android.mylist.features.todo.grouplist.ui

import androidx.compose.runtime.Immutable
import com.tudu.android.mylist.model.GroupIdWithList

@Immutable
data class UpdateGroupListState(
    val initialItems: List<GroupIdWithList> = listOf(),
    val items: List<GroupIdWithList> = listOf()
) {
    val isChanges = initialItems != items
}
