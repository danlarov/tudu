package com.tudu.android.mylist.foundation.extension

import androidx.compose.ui.graphics.Color
import com.tudu.android.mylist.foundation.theme.ListBlue
import com.tudu.android.mylist.foundation.theme.ListBrown
import com.tudu.android.mylist.foundation.theme.ListGreen
import com.tudu.android.mylist.foundation.theme.ListOrange
import com.tudu.android.mylist.foundation.theme.ListPurple
import com.tudu.android.mylist.foundation.theme.ListRed
import com.tudu.android.mylist.foundation.theme.ListYellow
import com.tudu.android.mylist.model.ToDoColor

fun ToDoColor.toColor() = when (this) {
    ToDoColor.BLUE -> ListBlue
    ToDoColor.RED -> ListRed
    ToDoColor.GREEN -> ListGreen
    ToDoColor.YELLOW -> ListYellow
    ToDoColor.ORANGE -> ListOrange
    ToDoColor.PURPLE -> ListPurple
    ToDoColor.BROWN -> ListBrown
}

fun Color.toToDoColor() = when (this) {
    ListRed -> ToDoColor.RED
    ListGreen -> ToDoColor.GREEN
    ListYellow -> ToDoColor.YELLOW
    ListOrange -> ToDoColor.ORANGE
    ListPurple -> ToDoColor.PURPLE
    ListBrown -> ToDoColor.BROWN
    else -> ToDoColor.BLUE
}

