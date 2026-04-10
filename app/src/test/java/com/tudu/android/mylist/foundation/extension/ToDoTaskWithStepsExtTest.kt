package com.tudu.android.mylist.foundation.extension

import com.tudu.android.mylist.DateFactory
import com.tudu.android.mylist.foundation.datasource.local.mapper.taskWithStepsToTask
import com.tudu.android.mylist.foundation.datasource.local.model.ToDoTaskDb
import com.tudu.android.mylist.foundation.datasource.local.model.ToDoTaskWithSteps
import com.tudu.android.mylist.model.ToDoRepeat
import com.tudu.android.mylist.model.ToDoStatus
import com.tudu.android.mylist.model.ToDoTask
import org.junit.Assert
import org.junit.Test

class ToDoTaskWithStepsExtTest {

    @Test
    fun toTask() {
        Assert.assertEquals(
            listOf(
                ToDoTask(
                    id = "id",
                    name = "name",
                    status = ToDoStatus.IN_PROGRESS,
                    dueDate = null,
                    repeat = ToDoRepeat.NEVER,
                    steps = listOf(),
                    createdAt = DateFactory.constantDate,
                    updatedAt = DateFactory.constantDate,
                )
            ),
            listOf(
                ToDoTaskWithSteps(
                    task = ToDoTaskDb(
                        id = "id",
                        name = "name",
                        status = ToDoStatus.IN_PROGRESS,
                        dueDate = null,
                        repeat = ToDoRepeat.NEVER,
                        listId = "listId",
                        createdAt = DateFactory.constantDate,
                        updatedAt = DateFactory.constantDate,
                    ),
                    steps = listOf()
                )
            ).taskWithStepsToTask()
        )
    }
}
