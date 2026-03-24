package com.smartclinic.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.smartclinic.domain.model.AppointmentStatus
import com.smartclinic.presentation.theme.EmergencyAmber
import com.smartclinic.presentation.theme.SuccessGreen

@Composable
fun StatusBadge(status: AppointmentStatus) {
    val (color, label) = when (status) {
        AppointmentStatus.SCHEDULED -> EmergencyAmber to "SCHEDULED"
        AppointmentStatus.COMPLETED -> SuccessGreen to "COMPLETED"
        AppointmentStatus.CANCELLED -> Color.Gray to "CANCELLED"
    }

    Box(
        modifier = Modifier
            .border(1.dp, color.copy(alpha = 0.5f), RoundedCornerShape(4.dp))
            .background(color.copy(alpha = 0.1f), RoundedCornerShape(4.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            label,
            style = MaterialTheme.typography.caption,
            color = color
        )
    }
}
