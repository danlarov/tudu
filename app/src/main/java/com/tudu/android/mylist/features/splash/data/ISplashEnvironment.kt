package com.tudu.android.mylist.features.splash.data

import com.tudu.android.mylist.model.Credential
import kotlinx.coroutines.flow.Flow

interface ISplashEnvironment {
    fun getCredential(): Flow<Credential>
}
