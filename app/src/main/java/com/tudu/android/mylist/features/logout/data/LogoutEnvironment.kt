package com.tudu.android.mylist.features.logout.data

import com.tudu.android.mylist.foundation.datasource.preference.provider.CredentialProvider
import com.tudu.android.mylist.foundation.datasource.preference.provider.UserProvider
import com.tudu.android.mylist.model.Credential
import com.tudu.android.mylist.model.User
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LogoutEnvironment @Inject constructor(
    private val credentialProvider: CredentialProvider,
    private val userProvider: UserProvider
) : ILogoutEnvironment {
    override suspend fun logout() {
        credentialProvider.setCredential(Credential(token = ""))
        userProvider.setUser(User(email = ""))
    }

    override fun getUser(): Flow<User> {
        return userProvider.getUser()
    }

}
