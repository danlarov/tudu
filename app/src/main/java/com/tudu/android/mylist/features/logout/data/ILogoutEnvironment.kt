package com.tudu.android.mylist.features.logout.data

import com.tudu.android.mylist.model.User
import kotlinx.coroutines.flow.Flow

interface ILogoutEnvironment {
    suspend fun logout()
    fun getUser(): Flow<User>
}
