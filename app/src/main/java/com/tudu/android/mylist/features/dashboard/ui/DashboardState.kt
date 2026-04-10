package com.tudu.android.mylist.features.dashboard.ui

import androidx.compose.runtime.Immutable
import com.tudu.android.mylist.model.User

@Immutable
data class DashboardState(val user: User = User())
