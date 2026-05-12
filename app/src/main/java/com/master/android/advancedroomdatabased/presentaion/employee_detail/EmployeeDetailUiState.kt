package com.master.android.advancedroomdatabased.presentaion.employee_detail

import com.master.android.advancedroomdatabased.domain.model.Employee

data class EmployeeDetailUiState(

    val isLoading: Boolean = false,

    val employee: Employee? = null
)