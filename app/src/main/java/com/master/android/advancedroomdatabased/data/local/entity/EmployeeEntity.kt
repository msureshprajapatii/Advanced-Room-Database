package com.master.android.advancedroomdatabased.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "employees")
data class EmployeeEntity(

    @PrimaryKey(autoGenerate = true)
    val employeeId: Int = 0,

    val name: String,

    val email: String,

    val role: String,

    val salary: Double,

    val createdAt: Long = System.currentTimeMillis()
)