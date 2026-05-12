package com.master.android.advancedroomdatabased.presentaion.employee_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.master.android.advancedroomdatabased.domain.usecase.GetEmployeesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class EmployeeListViewModel @Inject constructor(
    getEmployeesUseCase: GetEmployeesUseCase
) : ViewModel() {

    val uiState: StateFlow<EmployeeListUiState> =
        getEmployeesUseCase()
            .map { employeeList ->
                EmployeeListUiState(
                    employees = employeeList
                )
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = EmployeeListUiState(
                    isLoading = true
                )
            )
}