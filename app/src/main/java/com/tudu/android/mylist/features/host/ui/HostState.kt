package com.tudu.android.mylist.features.host.ui

import com.tudu.android.mylist.model.Theme
import javax.annotation.concurrent.Immutable

@Immutable
data class HostState(val theme: Theme = Theme.SYSTEM)
