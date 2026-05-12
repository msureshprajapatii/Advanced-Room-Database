package com.master.android.advancedroomdatabased.di

import android.content.Context
import androidx.room.Room
import com.master.android.advancedroomdatabased.data.local.daabase.EmployeeDatabase
import com.master.android.advancedroomdatabased.data.local.dao.EmployeeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): EmployeeDatabase {

        return Room.databaseBuilder(
            context,
            EmployeeDatabase::class.java,
            "employee_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideEmployeeDao(
        database: EmployeeDatabase
    ): EmployeeDao {

        return database.employeeDao()
    }
}