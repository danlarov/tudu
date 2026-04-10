package com.tudu.android.mylist.features.host.data

import com.tudu.android.mylist.foundation.datasource.preference.provider.ThemeProvider
import com.tudu.android.mylist.model.Theme
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class HostEnvironment @Inject constructor(
    private val themeProvider: ThemeProvider
) : IHostEnvironment {

    override fun getTheme(): Flow<Theme> {
        return themeProvider.getTheme()
    }

}
