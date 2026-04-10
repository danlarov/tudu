package com.tudu.android.mylist.features.localized.setting.data

import com.tudu.android.mylist.model.Language
import kotlinx.coroutines.flow.Flow

interface ILocalizedSettingEnvironment {
    fun getLanguage(): Flow<Language>
    suspend fun setLanguage(language: Language)
}

