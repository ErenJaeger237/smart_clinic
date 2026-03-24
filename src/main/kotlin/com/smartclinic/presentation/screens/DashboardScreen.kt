package com.smartclinic.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.smartclinic.presentation.components.StatusBadge
import com.smartclinic.presentation.theme.BorderGray
import com.smartclinic.presentation.viewmodel.DashboardViewModel
import java.time.format.DateTimeFormatter

@Composable
fun DashboardScreen(viewModel: DashboardViewModel) {
    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(40.dp)
    ) {
        Text("Hospital Overview", style = MaterialTheme.typography.h1)
        Spacer(modifier = Modifier.height(40.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            StatCard("Total Patients", state.totalPatients.toString(), Modifier.weight(1f))
            Spacer(modifier = Modifier.width(24.dp))
            StatCard("Total Doctors", state.totalDoctors.toString(), Modifier.weight(1f))
            Spacer(modifier = Modifier.width(24.dp))
            StatCard("Today's Appointments", state.upcomingAppointments.size.toString(), Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(48.dp))

        Text("Upcoming Appointments", style = MaterialTheme.typography.h2)
        Spacer(modifier = Modifier.height(24.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, BorderGray, RoundedCornerShape(8.dp))
                .background(MaterialTheme.colors.surface, RoundedCornerShape(8.dp))
        ) {
            if (state.upcomingAppointments.isEmpty()) {
                Text(
                    "No upcoming appointments scheduled.",
                    modifier = Modifier.padding(24.dp),
                    style = MaterialTheme.typography.body1,
                    color = MaterialTheme.colors.onSurface.copy(alpha = 0.5f)
                )
            } else {
                state.upcomingAppointments.forEachIndexed { index, appointment ->
                    AppointmentRow(
                        patientName = "Patient ID: ${appointment.patientId.toString().take(8)}", // Placeholder until joined
                        doctorName = "Doctor ID: ${appointment.doctorId.toString().take(8)}",   // Placeholder
                        dateTime = appointment.dateTime.format(DateTimeFormatter.ofPattern("MMM dd, yyyy - HH:mm")),
                        status = appointment.status
                    )
                    if (index < state.upcomingAppointments.size - 1) {
                        Divider(color = BorderGray, thickness = 1.dp)
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .border(1.dp, BorderGray, RoundedCornerShape(8.dp))
            .background(MaterialTheme.colors.surface, RoundedCornerShape(8.dp))
            .padding(24.dp)
    ) {
        Text(label, style = MaterialTheme.typography.caption)
        Spacer(modifier = Modifier.height(8.dp))
        Text(value, style = MaterialTheme.typography.h1)
    }
}

@Composable
fun AppointmentRow(
    patientName: String,
    doctorName: String,
    dateTime: String,
    status: com.smartclinic.domain.model.AppointmentStatus
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(patientName, style = MaterialTheme.typography.h3)
            Text(doctorName, style = MaterialTheme.typography.body2)
        }
        Column(horizontalAlignment = androidx.compose.ui.Alignment.End) {
            Text(dateTime, style = MaterialTheme.typography.body2)
            Spacer(modifier = Modifier.height(8.dp))
            StatusBadge(status)
        }
    }
}
