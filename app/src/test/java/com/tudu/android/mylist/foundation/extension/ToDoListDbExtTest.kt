package com.tudu.android.mylist.foundation.extension

import com.tudu.android.mylist.DateFactory
import com.tudu.android.mylist.foundation.datasource.local.mapper.toToDoList
import com.tudu.android.mylist.foundation.datasource.local.model.ToDoListDb
import com.tudu.android.mylist.model.ToDoColor
import com.tudu.android.mylist.model.ToDoList
import org.junit.Assert
import org.junit.Test

class ToDoListDbExtTest {

    @Test
    fun toList() {
        Assert.assertEquals(
            listOf(
                ToDoList(
                    id = "id",
                    name = "name",
                    color = ToDoColor.RED,
                    tasks = listOf(),
                    createdAt = DateFactory.constantDate,
                    updatedAt = DateFactory.constantDate,
                )
            ),
            listOf(
                ToDoListDb(
                    id = "id",
                    name = "name",
                    color = ToDoColor.RED,
                    groupId = "groupId",
                    createdAt = DateFactory.constantDate,
                    updatedAt = DateFactory.constantDate,
                )
            ).toToDoList()
        )
    }

}
