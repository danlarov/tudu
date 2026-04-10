package com.tudu.android.mylist.foundation.extension

import com.tudu.android.mylist.model.Credential

fun Credential.isLoggedIn() = token.isNotBlank()
