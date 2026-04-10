package com.tudu.android.mylist.features.todo.taskreminder.di

import com.tudu.android.mylist.features.todo.taskreminder.data.ITaskReminderEnvironment
import com.tudu.android.mylist.features.todo.taskreminder.data.TaskReminderEnvironment
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class TaskReminderModule {

    @Binds
    abstract fun provideEnvironment(
        environment: TaskReminderEnvironment
    ): ITaskReminderEnvironment

}
