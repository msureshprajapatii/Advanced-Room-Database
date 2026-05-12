package com.master.android.advancedroomdatabased.presentaion.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.master.android.advancedroomdatabased.domain.model.Technology

@Composable
fun AddTechnologyDialog(
    onDismiss: () -> Unit,
    onSave: (Technology) -> Unit
) {

    var technologyName by remember {
        mutableStateOf("")
    }

    var experience by remember {
        mutableStateOf("")
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(text = "Add Technology")
        },
        text = {

            androidx.compose.foundation.layout.Column {

                OutlinedTextField(
                    value = technologyName,
                    onValueChange = {
                        technologyName = it
                    },
                    label = {
                        Text(text = "Technology")
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = experience,
                    onValueChange = {
                        experience = it
                    },
                    label = {
                        Text(text = "Experience")
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {

            TextButton(
                onClick = {

                    onSave(
                        Technology(
                            technologyName = technologyName,
                            experience = experience
                        )
                    )
                }
            ) {
                Text(text = "Save")
            }
        }
    )
}