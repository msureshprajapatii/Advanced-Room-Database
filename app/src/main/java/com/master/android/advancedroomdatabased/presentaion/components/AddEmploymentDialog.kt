package com.master.android.advancedroomdatabased.presentaion.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.master.android.advancedroomdatabased.domain.model.EmploymentHistory

@Composable
fun AddEmploymentDialog(
    onDismiss: () -> Unit,
    onSave: (EmploymentHistory) -> Unit
) {

    var companyName by remember {
        mutableStateOf("")
    }

    var duration by remember {
        mutableStateOf("")
    }

    var location by remember {
        mutableStateOf("")
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(text = "Employment History")
        },
        text = {

            androidx.compose.foundation.layout.Column {

                OutlinedTextField(
                    value = companyName,
                    onValueChange = {
                        companyName = it
                    },
                    label = {
                        Text(text = "Company Name")
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = duration,
                    onValueChange = {
                        duration = it
                    },
                    label = {
                        Text(text = "Duration")
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = location,
                    onValueChange = {
                        location = it
                    },
                    label = {
                        Text(text = "Location")
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {

            TextButton(
                onClick = {

                    onSave(
                        EmploymentHistory(
                            companyName = companyName,
                            duration = duration,
                            location = location
                        )
                    )
                }
            ) {
                Text(text = "Save")
            }
        }
    )
}