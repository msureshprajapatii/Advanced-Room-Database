package com.master.android.advancedroomdatabased.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "employment_history",
    foreignKeys = [
        ForeignKey(
            entity = EmployeeEntity::class,
            parentColumns = ["employeeId"],
            childColumns = ["employeeOwnerId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["employeeOwnerId"])]
)
data class EmploymentHistoryEntity(

    @PrimaryKey(autoGenerate = true)
    val historyId: Int = 0,

    val companyName: String,

    val duration: String,

    val location: String,

    val employeeOwnerId: Int
)