package com.master.android.advancedroomdatabased.data.local.daabase

import androidx.room.Database
import androidx.room.RoomDatabase
import com.master.android.advancedroomdatabased.data.local.dao.EmployeeDao
import com.master.android.advancedroomdatabased.data.local.entity.EmployeeEntity
import com.master.android.advancedroomdatabased.data.local.entity.EmploymentHistoryEntity
import com.master.android.advancedroomdatabased.data.local.entity.TechnologyEntity

@Database(
    entities = [
        EmployeeEntity::class,
        TechnologyEntity::class,
        EmploymentHistoryEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class EmployeeDatabase : RoomDatabase() {

    abstract fun employeeDao(): EmployeeDao
}