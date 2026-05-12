package com.master.android.advancedroomdatabased.domain.usecase

import com.master.android.advancedroomdatabased.domain.repository.EmployeeRepository
import javax.inject.Inject

class GetEmployeeByIdUseCase @Inject constructor(
    private val repository: EmployeeRepository
) {

    operator fun invoke(
        employeeId: Int
    ) = repository.getEmployeeById(employeeId)
}