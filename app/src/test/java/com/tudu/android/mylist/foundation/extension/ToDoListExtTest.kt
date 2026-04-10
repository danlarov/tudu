package com.tudu.android.mylist.foundation.extension

import com.tudu.android.mylist.DateFactory
import com.tudu.android.mylist.foundation.datasource.local.mapper.toToDoListDb
import com.tudu.android.mylist.foundation.datasource.local.model.ToDoListDb
import com.tudu.android.mylist.model.ToDoColor
import com.tudu.android.mylist.model.ToDoList
import org.junit.Assert
import org.junit.Test

class ToDoListExtTest {

    @Test
    fun toListDb() {
        Assert.assertEquals(
            listOf(
                ToDoListDb(
                    id = "id",
                    name = "name",
                    color = ToDoColor.PURPLE,
                    groupId = "groupId",
                    createdAt = DateFactory.constantDate,
                    updatedAt = DateFactory.constantDate,
                )
            ),
            listOf(
                ToDoList(
                    id = "id",
                    name = "name",
                    color = ToDoColor.PURPLE,
                    tasks = listOf(),
                    createdAt = DateFactory.constantDate,
                    updatedAt = DateFactory.constantDate,
                )
            ).toToDoListDb("groupId")
        )
    }

}
