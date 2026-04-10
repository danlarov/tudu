package com.tudu.android.mylist.features.todo.grouplist.ui

import com.tudu.android.mylist.model.GroupIdWithList

sealed class UpdateGroupListAction {

    data class Change(val item: GroupIdWithList) : UpdateGroupListAction()
    object Submit : UpdateGroupListAction()

}
