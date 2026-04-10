package com.tudu.android.mylist.features.todo.grouplist.di

import com.tudu.android.mylist.features.todo.grouplist.data.IUpdateGroupListEnvironment
import com.tudu.android.mylist.features.todo.grouplist.data.UpdateGroupListEnvironment
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class UpdateGroupListModule {

    @Binds
    abstract fun provideEnvironment(
        environment: UpdateGroupListEnvironment
    ): IUpdateGroupListEnvironment

}
