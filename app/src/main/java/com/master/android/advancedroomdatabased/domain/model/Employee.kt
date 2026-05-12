package com.master.android.advancedroomdatabased.domain.model

data class Employee(

    val employeeId: Int,

    val name: String,

    val email: String,

    val role: String,

    val salary: Double,

    val technologies: List<Technology>,

    val employmentHistory: List<EmploymentHistory>
)