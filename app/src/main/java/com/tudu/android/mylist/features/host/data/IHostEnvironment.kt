package com.tudu.android.mylist.features.host.data

import com.tudu.android.mylist.model.Theme
import kotlinx.coroutines.flow.Flow

interface IHostEnvironment {
    fun getTheme(): Flow<Theme>
}
