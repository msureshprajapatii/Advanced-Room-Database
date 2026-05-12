package com.master.android.advancedroomdatabased.presentaion.navigation

import com.master.android.advancedroomdatabased.presentaion.employee_list.EmployeeListScreen
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.master.android.advancedroomdatabased.presentaion.add_employee.AddEmployeeScreen
import com.master.android.advancedroomdatabased.presentaion.employee_detail.EmployeeDetailScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.EMPLOYEE_LIST
    ) {

        composable(Routes.EMPLOYEE_LIST) {

            EmployeeListScreen(
                navController = navController
            )
        }
        composable(Routes.ADD_EMPLOYEE) {

            AddEmployeeScreen(
                navController = navController
            )
        }
        composable(
            route = Routes.EMPLOYEE_DETAIL
        ) {

            EmployeeDetailScreen()
        }
    }
}