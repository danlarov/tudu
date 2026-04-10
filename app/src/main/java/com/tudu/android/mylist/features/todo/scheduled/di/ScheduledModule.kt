package com.tudu.android.mylist.features.todo.scheduled.di

import com.tudu.android.mylist.features.todo.scheduled.data.IScheduledEnvironment
import com.tudu.android.mylist.features.todo.scheduled.data.ScheduledEnvironment
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class ScheduledModule {

    @Binds
    abstract fun provideEnvironment(
        environment: ScheduledEnvironment
    ): IScheduledEnvironment

}
