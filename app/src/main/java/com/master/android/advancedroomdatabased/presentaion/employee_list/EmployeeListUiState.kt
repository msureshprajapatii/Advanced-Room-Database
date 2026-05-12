package com.master.android.advancedroomdatabased.presentaion.employee_list

import com.master.android.advancedroomdatabased.domain.model.Employee

data class EmployeeListUiState(

    val isLoading: Boolean = false,

    val employees: List<Employee> = emptyList()
)