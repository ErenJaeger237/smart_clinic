package com.smartclinic.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.smartclinic.presentation.theme.MedicBlue

enum class Screen {
    Dashboard, Patients, Appointments
}

@Composable
fun Sidebar(
    currentScreen: Screen,
    onScreenSelected: (Screen) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(240.dp)
            .background(MedicBlue)
            .padding(vertical = 32.dp)
    ) {
        Text(
            "SMART CLINIC",
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
            style = MaterialTheme.typography.h3,
            color = MaterialTheme.colors.onPrimary
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        SidebarItem("Dashboard", Icons.Default.Home, currentScreen == Screen.Dashboard) {
            onScreenSelected(Screen.Dashboard)
        }
        SidebarItem("Patients", Icons.Default.Person, currentScreen == Screen.Patients) {
            onScreenSelected(Screen.Patients)
        }
        SidebarItem("Appointments", Icons.Default.DateRange, currentScreen == Screen.Appointments) {
            onScreenSelected(Screen.Appointments)
        }
    }
}

@Composable
private fun SidebarItem(
    label: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .background(if (isSelected) MaterialTheme.colors.secondary.copy(alpha = 0.1f) else androidx.compose.ui.graphics.Color.Transparent)
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon,
            contentDescription = label,
            tint = if (isSelected) MaterialTheme.colors.secondary else MaterialTheme.colors.onPrimary.copy(alpha = 0.6f),
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            label,
            style = MaterialTheme.typography.button,
            color = if (isSelected) MaterialTheme.colors.secondary else MaterialTheme.colors.onPrimary.copy(alpha = 0.6f)
        )
    }
}
