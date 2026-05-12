package com.master.android.advancedroomdatabased.domain.repository


import com.master.android.advancedroomdatabased.domain.model.Employee
import kotlinx.coroutines.flow.Flow

interface EmployeeRepository {

    fun getEmployees(): Flow<List<Employee>>

    suspend fun insertEmployee(
        employee: Employee
    )

    fun getEmployeeById(
        employeeId: Int
    ): kotlinx.coroutines.flow.Flow<Employee>
}