package com.master.android.advancedroomdatabased.presentaion.add_employee

import com.master.android.advancedroomdatabased.domain.model.EmploymentHistory
import com.master.android.advancedroomdatabased.domain.model.Technology

data class AddEmployeeUiState(

    val name: String = "",

    val email: String = "",

    val role: String = "",

    val salary: String = "",

    val technologies: List<Technology> = emptyList(),

    val employmentHistory: List<EmploymentHistory> = emptyList()
)