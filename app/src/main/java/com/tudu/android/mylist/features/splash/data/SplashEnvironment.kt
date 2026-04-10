package com.tudu.android.mylist.features.splash.data

import com.tudu.android.mylist.foundation.datasource.preference.provider.CredentialProvider
import com.tudu.android.mylist.model.Credential
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SplashEnvironment @Inject constructor(
    private val credentialProvider: CredentialProvider
) : ISplashEnvironment {

    override fun getCredential(): Flow<Credential> {
        return credentialProvider.getCredential()
    }

}
