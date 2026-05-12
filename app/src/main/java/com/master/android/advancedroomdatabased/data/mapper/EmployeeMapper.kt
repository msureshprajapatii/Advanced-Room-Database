package com.master.android.advancedroomdatabased.data.mapper

import com.master.android.advancedroomdatabased.data.local.entity.EmployeeEntity
import com.master.android.advancedroomdatabased.data.local.entity.EmploymentHistoryEntity
import com.master.android.advancedroomdatabased.data.local.entity.TechnologyEntity
import com.master.android.advancedroomdatabased.data.local.relation.EmployeeWithDetails
import com.master.android.advancedroomdatabased.domain.model.Employee
import com.master.android.advancedroomdatabased.domain.model.EmploymentHistory
import com.master.android.advancedroomdatabased.domain.model.Technology

fun EmployeeWithDetails.toDomain(): Employee {

    return Employee(
        employeeId = employee.employeeId,
        name = employee.name,
        email = employee.email,
        role = employee.role,
        salary = employee.salary,
        technologies = technologies.map {
            Technology(
                technologyName = it.technologyName,
                experience = it.experience
            )
        },
        employmentHistory = employmentHistory.map {
            EmploymentHistory(
                companyName = it.companyName,
                duration = it.duration,
                location = it.location
            )
        }
    )
}

fun Employee.toEmployeeEntity(): EmployeeEntity {

    return EmployeeEntity(
        name = name,
        email = email,
        role = role,
        salary = salary
    )
}

fun Employee.toTechnologyEntities(): List<TechnologyEntity> {

    return technologies.map {
        TechnologyEntity(
            technologyName = it.technologyName,
            experience = it.experience,
            employeeOwnerId = 0
        )
    }
}

fun Employee.toEmploymentEntities(): List<EmploymentHistoryEntity> {

    return employmentHistory.map {
        EmploymentHistoryEntity(
            companyName = it.companyName,
            duration = it.duration,
            location = it.location,
            employeeOwnerId = 0
        )
    }
}