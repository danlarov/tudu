package com.tudu.android.mylist.foundation.di

import com.tudu.android.mylist.foundation.wrapper.DateTimeProvider
import com.tudu.android.mylist.foundation.wrapper.DateTimeProviderImpl
import com.tudu.android.mylist.foundation.wrapper.IdProvider
import com.tudu.android.mylist.foundation.wrapper.IdProviderImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CommonModule {

    @Singleton
    @Provides
    fun provideIdProvider(): IdProvider {
        return IdProviderImpl()
    }

    @Singleton
    @Provides
    fun provideDateTimeProvider(): DateTimeProvider {
        return DateTimeProviderImpl()
    }

}
