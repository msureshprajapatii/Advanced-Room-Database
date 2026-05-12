package com.master.android.advancedroomdatabased.presentaion.add_employee


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.master.android.advancedroomdatabased.domain.model.Employee
import com.master.android.advancedroomdatabased.domain.model.EmploymentHistory
import com.master.android.advancedroomdatabased.domain.model.Technology
import com.master.android.advancedroomdatabased.domain.usecase.InsertEmployeeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class AddEmployeeViewModel @Inject constructor(
    private val insertEmployeeUseCase: InsertEmployeeUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        AddEmployeeUiState()
    )

    val uiState: StateFlow<AddEmployeeUiState> =
        _uiState.asStateFlow()

    fun updateName(name: String) {

        _uiState.value = _uiState.value.copy(
            name = name
        )
    }

    fun updateEmail(email: String) {

        _uiState.value = _uiState.value.copy(
            email = email
        )
    }

    fun updateRole(role: String) {

        _uiState.value = _uiState.value.copy(
            role = role
        )
    }

    fun updateSalary(salary: String) {

        _uiState.value = _uiState.value.copy(
            salary = salary
        )
    }

    fun addTechnology(
        technology: Technology
    ) {

        _uiState.value = _uiState.value.copy(
            technologies = _uiState.value.technologies + technology
        )
    }

    fun addEmploymentHistory(
        history: EmploymentHistory
    ) {

        _uiState.value = _uiState.value.copy(
            employmentHistory =
                _uiState.value.employmentHistory + history
        )
    }

    fun saveEmployee(
        onSuccess: () -> Unit
    ) {

        viewModelScope.launch {

            insertEmployeeUseCase(
                Employee(
                    employeeId = 0,
                    name = _uiState.value.name,
                    email = _uiState.value.email,
                    role = _uiState.value.role,
                    salary = _uiState.value.salary.toDoubleOrNull() ?: 0.0,
                    technologies = _uiState.value.technologies,
                    employmentHistory = _uiState.value.employmentHistory
                )
            )

            onSuccess()
        }
    }
}