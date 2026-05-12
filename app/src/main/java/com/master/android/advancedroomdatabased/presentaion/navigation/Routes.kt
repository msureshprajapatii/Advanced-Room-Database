package com.master.android.advancedroomdatabased.presentaion.navigation

object Routes {

    const val EMPLOYEE_LIST = "employee_list"

    const val ADD_EMPLOYEE = "add_employee"

    const val EMPLOYEE_DETAIL = "employee_detail/{employeeId}"


    fun employeeDetailRoute(
        employeeId: Int
    ): String {

        return "employee_detail/$employeeId"
    }
}