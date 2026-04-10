package com.tudu.android.mylist.features.logout.ui

import androidx.compose.runtime.Immutable
import com.tudu.android.mylist.model.User

@Immutable
data class LogoutState(val user: User = User())
