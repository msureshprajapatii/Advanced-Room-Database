package com.master.android.advancedroomdatabased.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "technologies",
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
data class TechnologyEntity(

    @PrimaryKey(autoGenerate = true)
    val technologyId: Int = 0,

    val technologyName: String,

    val experience: String,

    val employeeOwnerId: Int
)