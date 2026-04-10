package com.tudu.android.mylist.foundation.extension

import com.tudu.android.mylist.DateFactory
import com.tudu.android.mylist.foundation.datasource.local.mapper.toGroup
import com.tudu.android.mylist.foundation.datasource.local.model.ToDoGroupDb
import com.tudu.android.mylist.model.ToDoGroup
import org.junit.Assert
import org.junit.Test

class ToDoGroupDbExtTest {

    @Test
    fun groupDbToGroup() {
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
                ToDoGroupDb(
                    id = "id",
                    name = "name",
                    createdAt = DateFactory.constantDate,
                    updatedAt = DateFactory.constantDate,
                )
            ).toGroup()
        )
    }

}
