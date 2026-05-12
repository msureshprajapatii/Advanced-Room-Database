package com.master.android.advancedroomdatabased.presentaion.employee_detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.master.android.advancedroomdatabased.domain.usecase.GetEmployeeByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class EmployeeDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    getEmployeeByIdUseCase: GetEmployeeByIdUseCase
) : ViewModel() {

    private val employeeId: Int =
        checkNotNull(
            savedStateHandle.get<String>("employeeId")
        ).toInt()

    val uiState: StateFlow<EmployeeDetailUiState> =
        getEmployeeByIdUseCase(employeeId)
            .map { employee ->

                EmployeeDetailUiState(
                    employee = employee
                )
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = EmployeeDetailUiState(
                    isLoading = true
                )
            )
}