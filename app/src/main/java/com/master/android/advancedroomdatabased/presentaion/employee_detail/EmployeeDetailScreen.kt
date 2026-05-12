package com.master.android.advancedroomdatabased.presentaion.employee_detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeDetailScreen(
    viewModel: EmployeeDetailViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsState()

    val employee = uiState.employee ?: return

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Employee Details")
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            item {

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        Text(
                            text = employee.name,
                            style = MaterialTheme.typography.headlineSmall
                        )

                        Text(text = employee.email)

                        Text(text = employee.role)

                        Text(text = "Salary: ${employee.salary}")
                    }
                }
            }

            item {

                Text(
                    text = "Technologies",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            items(employee.technologies) { technology ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Text(
                            text = technology.technologyName
                        )

                        Text(
                            text = technology.experience
                        )
                    }
                }
            }

            item {

                HorizontalDivider()
            }

            item {

                Text(
                    text = "Employment History",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            items(employee.employmentHistory) { history ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Text(
                            text = history.companyName
                        )

                        Text(
                            text = history.duration
                        )

                        Text(
                            text = history.location
                        )
                    }
                }
            }
        }
    }
}