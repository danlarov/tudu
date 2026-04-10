package com.tudu.android.mylist.foundation.preview

import com.tudu.android.mylist.foundation.wrapper.DateTimeProviderImpl
import com.tudu.android.mylist.model.ToDoColor
import com.tudu.android.mylist.model.ToDoGroup
import com.tudu.android.mylist.model.ToDoList
import com.tudu.android.mylist.model.ToDoStatus
import com.tudu.android.mylist.model.ToDoStep
import com.tudu.android.mylist.model.ToDoTask

fun dummyRandomData() = buildGroup(
    muchGroup = 5,
    muchList = 10,
    muchTask = 10,
    muchStep = 5
)

fun dummySmallData() = buildGroup(
    muchGroup = 10,
    muchList = 1,
    muchTask = 1,
    muchStep = 1
)

fun dummyEmptyData() = buildGroup(
    muchGroup = 0,
    muchList = 0,
    muchTask = 0,
    muchStep = 0
)

private fun buildGroup(
    muchGroup: Int,
    muchList: Int,
    muchTask: Int,
    muchStep: Int
): List<ToDoGroup> {
    return build(muchGroup) {
        ToDoGroup(
            id = "group$it",
            name = "Group$it",
            lists = buildList(muchList, muchTask, muchStep),
            createdAt = DateTimeProviderImpl().now(),
            updatedAt = DateTimeProviderImpl().now()
        )
    }
}

private fun buildList(
    muchList: Int,
    muchTask: Int,
    muchStep: Int
): List<ToDoList> {
    return build(muchList) {
        ToDoList(
            id = "list$it",
            name = "List$it",
            color = ToDoColor.BLUE,
            tasks = buildTask(muchTask, muchStep),
            createdAt = DateTimeProviderImpl().now(),
            updatedAt = DateTimeProviderImpl().now()
        )
    }
}

private fun buildTask(
    muchTask: Int,
    muchStep: Int
): List<ToDoTask> {
    return build(muchTask) {
        ToDoTask(
            id = "task$it",
            name = "Task$it",
            status = ToDoStatus.IN_PROGRESS,
            steps = buildStep(muchStep),
            createdAt = DateTimeProviderImpl().now(),
            updatedAt = DateTimeProviderImpl().now()
        )
    }
}

private fun buildStep(muchStep: Int): List<ToDoStep> {
    return build(muchStep) {
        ToDoStep(
            id = "step$it",
            name = "Step$it",
            status = ToDoStatus.IN_PROGRESS,
            createdAt = DateTimeProviderImpl().now(),
            updatedAt = DateTimeProviderImpl().now()
        )
    }
}

private fun <T> build(much: Int, obj: (Int) -> T): List<T> {
    val list = mutableListOf<T>()
    for (i in 0 until much) {
        list.add(obj(i))
    }
    return list
}
