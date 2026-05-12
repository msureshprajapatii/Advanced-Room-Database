package com.master.android.advancedroomdatabased.presentaion.add_employee

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.master.android.advancedroomdatabased.presentaion.components.AddEmploymentDialog
import com.master.android.advancedroomdatabased.presentaion.components.AddTechnologyDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEmployeeScreen(
    navController: NavController,
    viewModel: AddEmployeeViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsState()

    var showTechnologyDialog by remember {
        mutableStateOf(false)
    }

    var showEmploymentDialog by remember {
        mutableStateOf(false)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Add Employee")
                },
                colors = TopAppBarDefaults.topAppBarColors()
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item {

                OutlinedTextField(
                    value = uiState.name,
                    onValueChange = {
                        viewModel.updateName(it)
                    },
                    label = {
                        Text(text = "Name")
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {

                OutlinedTextField(
                    value = uiState.email,
                    onValueChange = {
                        viewModel.updateEmail(it)
                    },
                    label = {
                        Text(text = "Email")
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {

                OutlinedTextField(
                    value = uiState.role,
                    onValueChange = {
                        viewModel.updateRole(it)
                    },
                    label = {
                        Text(text = "Role")
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {

                OutlinedTextField(
                    value = uiState.salary,
                    onValueChange = {
                        viewModel.updateSalary(it)
                    },
                    label = {
                        Text(text = "Salary")
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {

                Button(
                    onClick = {
                        showTechnologyDialog = true
                    }
                ) {
                    Text(text = "Add Technology")
                }
            }

            items(uiState.technologies) {

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Text(text = it.technologyName)

                        Text(text = it.experience)
                    }
                }
            }

            item {

                Button(
                    onClick = {
                        showEmploymentDialog = true
                    }
                ) {
                    Text(text = "Add Employment History")
                }
            }

            items(uiState.employmentHistory) {

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Text(text = it.companyName)

                        Text(text = it.duration)

                        Text(text = it.location)
                    }
                }
            }

            item {

                Button(
                    onClick = {

                        viewModel.saveEmployee {

                            navController.popBackStack()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Save Employee")
                }
            }
        }
    }

    if (showTechnologyDialog) {

        AddTechnologyDialog(
            onDismiss = {
                showTechnologyDialog = false
            },
            onSave = { technology ->

                viewModel.addTechnology(
                    technology
                )

                showTechnologyDialog = false
            }
        )
    }

    if (showEmploymentDialog) {

        AddEmploymentDialog(
            onDismiss = {
                showEmploymentDialog = false
            },
            onSave = { history ->

                viewModel.addEmploymentHistory(
                    history
                )

                showEmploymentDialog = false
            }
        )
    }
}