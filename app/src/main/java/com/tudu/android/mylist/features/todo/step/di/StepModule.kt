package com.tudu.android.mylist.features.todo.step.di

import com.tudu.android.mylist.features.todo.step.data.IStepEnvironment
import com.tudu.android.mylist.features.todo.step.data.StepEnvironment
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class StepModule {

    @Binds
    abstract fun provideEnvironment(
        environment: StepEnvironment
    ): IStepEnvironment

}
