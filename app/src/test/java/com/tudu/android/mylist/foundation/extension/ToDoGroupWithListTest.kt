package com.tudu.android.mylist.foundation.extension

import com.tudu.android.mylist.DateFactory
import com.tudu.android.mylist.foundation.datasource.local.mapper.groupWithListToGroup
import com.tudu.android.mylist.foundation.datasource.local.model.ToDoGroupDb
import com.tudu.android.mylist.foundation.datasource.local.model.ToDoGroupWithList
import com.tudu.android.mylist.model.ToDoGroup
import org.junit.Assert
import org.junit.Test

class ToDoGroupWithListTest {

    @Test
    fun toDoGroupWithListToGroup() {
        Assert.assertEquals(
            listOf(
                ToDoGroup(
                    id = "id",
                    name = "name",
                    lists = listOf(),
                    createdAt = DateFactory.constantDate,
                    updatedAt = DateFactory.constantDate,
                )
            ),
            listOf(
                ToDoGroupWithList(
                    group = ToDoGroupDb(
                        id = "id",
                        name = "name",
                        createdAt = DateFactory.constantDate,
                        updatedAt = DateFactory.constantDate,
                    ),
                    listWithTasks = listOf()
                )
            ).groupWithListToGroup()
        )
    }

}
