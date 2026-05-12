package com.master.android.advancedroomdatabased.data.repository

import com.master.android.advancedroomdatabased.data.local.dao.EmployeeDao
import com.master.android.advancedroomdatabased.data.mapper.toDomain
import com.master.android.advancedroomdatabased.data.mapper.toEmployeeEntity
import com.master.android.advancedroomdatabased.data.mapper.toEmploymentEntities
import com.master.android.advancedroomdatabased.data.mapper.toTechnologyEntities
import com.master.android.advancedroomdatabased.domain.model.Employee
import com.master.android.advancedroomdatabased.domain.repository.EmployeeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class EmployeeRepositoryImpl @Inject constructor(
    private val employeeDao: EmployeeDao
) : EmployeeRepository {

    override fun getEmployees(): Flow<List<Employee>> {

        return employeeDao.getEmployeesWithDetails()
            .map { employeeList ->
                employeeList.map {
                    it.toDomain()
                }
            }
    }

    override suspend fun insertEmployee(
        employee: Employee
    ) {

        employeeDao.insertEmployeeWithDetails(
            employee = employee.toEmployeeEntity(),
            technologies = employee.toTechnologyEntities(),
            employmentHistory = employee.toEmploymentEntities()
        )
    }

    override fun getEmployeeById(
        employeeId: Int
    ): Flow<Employee> {

        return employeeDao.getEmployeeDetailsById(employeeId)
            .map {
                it.toDomain()
            }
    }
}