package com.tudu.android.mylist.foundation.datasource.preference.mapper

import com.tudu.android.mylist.foundation.datasource.preference.model.LanguagePreference
import com.tudu.android.mylist.model.Language

fun Language.toLanguagePreference(): LanguagePreference {
    return when (this) {
        Language.ENGLISH -> LanguagePreference.ENGLISH
        Language.INDONESIA -> LanguagePreference.INDONESIA
    }
}

fun LanguagePreference.toLanguage(): Language {
    return when (this) {
        LanguagePreference.ENGLISH -> Language.ENGLISH
        LanguagePreference.INDONESIA -> Language.INDONESIA
        LanguagePreference.UNRECOGNIZED -> Language.ENGLISH
    }
}
