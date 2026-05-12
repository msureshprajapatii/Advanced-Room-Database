package com.master.android.advancedroomdatabased.di

import com.master.android.advancedroomdatabased.data.repository.EmployeeRepositoryImpl
import com.master.android.advancedroomdatabased.domain.repository.EmployeeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindEmployeeRepository(
        repositoryImpl: EmployeeRepositoryImpl
    ): EmployeeRepository
}