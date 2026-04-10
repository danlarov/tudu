package com.tudu.android.mylist.features.localized.setting.ui

import com.tudu.android.mylist.model.Language

sealed class LocalizedEffect {
    data class ApplyLanguage(val language: Language) : LocalizedEffect()
}
