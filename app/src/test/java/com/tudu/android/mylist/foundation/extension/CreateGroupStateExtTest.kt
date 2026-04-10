package com.tudu.android.mylist.foundation.extension

import androidx.compose.ui.text.input.TextFieldValue
import com.tudu.android.mylist.features.todo.group.ui.CreateGroupState
import com.tudu.android.mylist.features.todo.group.ui.isValidGroupName
import org.junit.Assert
import org.junit.Test

class CreateGroupStateExtTest {

    @Test
    fun validGroupName() {
        Assert.assertTrue(CreateGroupState(TextFieldValue("name")).isValidGroupName())
    }

    @Test
    fun invalidGroupName() {
        Assert.assertFalse(CreateGroupState(TextFieldValue("")).isValidGroupName())
    }

}
