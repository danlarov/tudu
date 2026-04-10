package com.tudu.android.mylist.foundation.extension

import com.tudu.android.mylist.DateFactory
import com.tudu.android.mylist.foundation.datasource.local.mapper.toDoListWithTasksToToDoList
import com.tudu.android.mylist.foundation.datasource.local.mapper.toToDoList
import com.tudu.android.mylist.foundation.datasource.local.model.ToDoListDb
import com.tudu.android.mylist.foundation.datasource.local.model.ToDoListWithTasks
import com.tudu.android.mylist.model.ToDoColor
import com.tudu.android.mylist.model.ToDoList
import org.junit.Assert
import org.junit.Test

class ToDoListWithTasksExtTest {

    @Test
    fun toDoListWithTasksToLists() {
        Assert.assertEquals(
            listOf(
                ToDoList(
                    id = "id",
                    name = "name",
                    color = ToDoColor.PURPLE,
                    tasks = listOf(),
                    createdAt = DateFactory.constantDate,
                    updatedAt = DateFactory.constantDate,
                )
            ),
            listOf(
                ToDoListWithTasks(
                    list = ToDoListDb(
                        id = "id",
                        name = "name",
                        color = ToDoColor.PURPLE,
                        groupId = "groupId",
                        createdAt = DateFactory.constantDate,
                        updatedAt = DateFactory.constantDate,
                    ),
                    taskWithSteps = listOf()
                )
            ).toDoListWithTasksToToDoList()
        )
    }

    @Test
    fun toDoListWithTasksToList() {
        Assert.assertEquals(
            ToDoList(
                id = "id",
                name = "name",
                color = ToDoColor.PURPLE,
                tasks = listOf(),
                createdAt = DateFactory.constantDate,
                updatedAt = DateFactory.constantDate,

                ),
            ToDoListWithTasks(
                list = ToDoListDb(
                    id = "id",
                    name = "name",
                    color = ToDoColor.PURPLE,
                    groupId = "groupId",
                    createdAt = DateFactory.constantDate,
                    updatedAt = DateFactory.constantDate,
                ),
                taskWithSteps = listOf()
            ).toToDoList()
        )
    }
}
