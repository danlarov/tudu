package com.tudu.android.mylist.foundation.extension

import com.tudu.android.mylist.foundation.theme.ListBlue
import com.tudu.android.mylist.foundation.theme.ListBrown
import com.tudu.android.mylist.foundation.theme.ListGreen
import com.tudu.android.mylist.foundation.theme.ListOrange
import com.tudu.android.mylist.foundation.theme.ListPurple
import com.tudu.android.mylist.foundation.theme.ListRed
import com.tudu.android.mylist.foundation.theme.ListYellow
import com.tudu.android.mylist.model.ToDoColor
import org.junit.Assert
import org.junit.Test

class ToDoColorExtTest {

    @Test
    fun toColor() {
        Assert.assertEquals(ListBlue, ToDoColor.BLUE.toColor())
        Assert.assertEquals(ListRed, ToDoColor.RED.toColor())
        Assert.assertEquals(ListGreen, ToDoColor.GREEN.toColor())
        Assert.assertEquals(ListYellow, ToDoColor.YELLOW.toColor())
        Assert.assertEquals(ListOrange, ToDoColor.ORANGE.toColor())
        Assert.assertEquals(ListPurple, ToDoColor.PURPLE.toColor())
        Assert.assertEquals(ListBrown, ToDoColor.BROWN.toColor())
    }

}
