package com.smartclinic.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.smartclinic.domain.model.Gender
import com.smartclinic.domain.model.Patient
import com.smartclinic.presentation.theme.BorderGray
import com.smartclinic.presentation.viewmodel.PatientViewModel

@Composable
fun PatientScreen(viewModel: PatientViewModel) {
    val state by viewModel.state.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(40.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Patients", style = MaterialTheme.typography.h1)
            Button(
                onClick = { showAddDialog = true },
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.height(48.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("ADD PATIENT")
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedTextField(
            value = state.searchQuery,
            onValueChange = { viewModel.onSearchQueryChange(it) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search by name...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            shape = RoundedCornerShape(8.dp),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                focusedBorderColor = MaterialTheme.colors.secondary,
                unfocusedBorderColor = BorderGray
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .fillMaxSize()
                .border(1.dp, BorderGray, RoundedCornerShape(8.dp))
                .background(MaterialTheme.colors.surface, RoundedCornerShape(8.dp))
        ) {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(state.patients) { patient ->
                    PatientListItem(patient)
                    Divider(color = BorderGray, thickness = 1.dp)
                }
            }
        }
    }

    if (showAddDialog) {
        AddPatientDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { patient ->
                viewModel.addPatient(patient)
                showAddDialog = false
            }
        )
    }
}

@Composable
fun PatientListItem(patient: Patient) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(patient.name, style = MaterialTheme.typography.h3)
            Text("ID: ${patient.id.toString().take(8)} | Age: ${patient.age} | ${patient.gender}", style = MaterialTheme.typography.body2)
        }
        Text(patient.contact, style = MaterialTheme.typography.body1)
    }
}

@Composable
fun AddPatientDialog(onDismiss: () -> Unit, onConfirm: (Patient) -> Unit) {
    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf(Gender.MALE) }
    var contact by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("New Patient Record", style = MaterialTheme.typography.h2) },
        text = {
            Column(modifier = Modifier.padding(top = 16.dp)) {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Full Name") }, modifier = Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    OutlinedTextField(value = age, onValueChange = { age = it }, label = { Text("Age") }, modifier = Modifier.weight(1f))
                    Spacer(modifier = Modifier.width(16.dp))
                    // Simplification for demo
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Gender", style = MaterialTheme.typography.caption)
                        Row {
                            RadioButton(selected = gender == Gender.MALE, onClick = { gender = Gender.MALE })
                            Text("M")
                            RadioButton(selected = gender == Gender.FEMALE, onClick = { gender = Gender.FEMALE })
                            Text("F")
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(value = contact, onValueChange = { contact = it }, label = { Text("Contact Info") }, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(onClick = { 
                if (name.isNotBlank() && age.toIntOrNull() != null) {
                    onConfirm(Patient(name = name, age = age.toInt(), gender = gender, contact = contact))
                }
            }) { Text("SAVE RECORD") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("CANCEL") } }
    )
}
