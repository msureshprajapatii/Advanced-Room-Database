package com.master.android.advancedroomdatabased.domain.usecase

import com.master.android.advancedroomdatabased.domain.model.Employee
import com.master.android.advancedroomdatabased.domain.repository.EmployeeRepository
import javax.inject.Inject

class InsertEmployeeUseCase @Inject constructor(
    private val repository: EmployeeRepository
) {

    suspend operator fun invoke(
        employee: Employee
    ) {

        repository.insertEmployee(employee)
    }
}