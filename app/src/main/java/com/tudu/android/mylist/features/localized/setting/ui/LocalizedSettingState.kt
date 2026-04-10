package com.tudu.android.mylist.features.localized.setting.ui

import androidx.compose.runtime.Immutable
import com.tudu.android.mylist.model.Language

@Immutable
data class LocalizedSettingState(val items: List<LanguageItem> = listOf())

data class LanguageItem(
    val title: Int,
    val language: Language,
    val applied: Boolean
)
