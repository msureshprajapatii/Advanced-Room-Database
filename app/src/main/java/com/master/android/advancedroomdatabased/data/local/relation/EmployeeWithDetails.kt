package com.master.android.advancedroomdatabased.data.local.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.master.android.advancedroomdatabased.data.local.entity.EmployeeEntity
import com.master.android.advancedroomdatabased.data.local.entity.EmploymentHistoryEntity
import com.master.android.advancedroomdatabased.data.local.entity.TechnologyEntity

data class EmployeeWithDetails(

    @Embedded
    val employee: EmployeeEntity,

    @Relation(
        parentColumn = "employeeId",
        entityColumn = "employeeOwnerId"
    )
    val technologies: List<TechnologyEntity>,

    @Relation(
        parentColumn = "employeeId",
        entityColumn = "employeeOwnerId"
    )
    val employmentHistory: List<EmploymentHistoryEntity>
)