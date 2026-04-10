package com.tudu.android.mylist.foundation.datasource.preference.provider

import androidx.datastore.core.DataStore
import com.tudu.android.mylist.foundation.datasource.preference.mapper.toLanguage
import com.tudu.android.mylist.foundation.datasource.preference.mapper.toLanguagePreference
import com.tudu.android.mylist.foundation.datasource.preference.model.UserLanguagePreference
import com.tudu.android.mylist.foundation.di.DiName
import com.tudu.android.mylist.model.Language
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Named

class LanguageProvider @Inject constructor(
    @Named(DiName.DISPATCHER_IO) private val dispatcher: CoroutineDispatcher,
    private val languageDataStore: DataStore<UserLanguagePreference>,
) {

    fun getLanguage(): Flow<Language> {
        return languageDataStore.data.map { it.language.toLanguage() }
            .catch { emit(Language.ENGLISH) }
            .flowOn(dispatcher)
    }

    suspend fun setLanguage(data: Language) {
        withContext(dispatcher) {
            languageDataStore.updateData {
                UserLanguagePreference
                    .newBuilder()
                    .setLanguage(
                        data.toLanguagePreference()
                    ).build()
            }
        }
    }

}
