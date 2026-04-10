package com.tudu.android.mylist.foundation.extension

import com.tudu.android.mylist.foundation.datasource.preference.mapper.toTheme
import com.tudu.android.mylist.foundation.datasource.preference.model.ThemePreference
import com.tudu.android.mylist.model.Theme
import org.junit.Assert
import org.junit.Test

class ThemePreferenceExtTest {

    @Test
    fun mapToTheme() {
        Assert.assertEquals(Theme.SYSTEM, ThemePreference.SYSTEM.toTheme())
        Assert.assertEquals(Theme.LIGHT, ThemePreference.LIGHT.toTheme())
        Assert.assertEquals(Theme.NIGHT, ThemePreference.NIGHT.toTheme())
        Assert.assertEquals(Theme.TWILIGHT, ThemePreference.TWILIGHT.toTheme())
        Assert.assertEquals(Theme.AURORA, ThemePreference.AURORA.toTheme())
        Assert.assertEquals(Theme.SUNRISE, ThemePreference.SUNRISE.toTheme())
    }

}
