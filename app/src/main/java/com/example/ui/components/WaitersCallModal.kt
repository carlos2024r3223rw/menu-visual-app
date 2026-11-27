package com.example.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

import com.example.ui.LocalAppLanguage
import com.example.ui.translated

import androidx.compose.ui.window.DialogProperties

@Composable
fun WaitersCallModal(
    tableNumber: Int,
    onSendCall: (type: String) -> Unit,
    onDismiss: () -> Unit
) {
    val language = LocalAppLanguage.current

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(8.dp)
                .testTag("waiter_call_modal")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Icon Header
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Color(0xFFC84B31)
                ) {
                    Icon(
                        imageVector = Icons.Default.NotificationsActive,
                        contentDescription = "Llamar Mesero".translated(language),
                        tint = Color.White,
                        modifier = Modifier
                            .padding(12.dp)
                            .size(28.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Llamar al Mesero".translated(language),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = "${"Mesa".translated(language)} $tableNumber",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Selecciona la asistencia que necesitas y tu mesero vendrá de inmediato:".translated(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(18.dp))

                // Option 1: Pedir Cuenta
                WaitersCallOptionCard(
                    title = "Pedir la Cuenta".translated(language),
                    description = if (language == com.example.ui.AppLanguage.ENGLISH) "Bring the bill to Table $tableNumber (Cash/Card)" else "Traer la cuenta a Mesa $tableNumber (Efectivo/Tarjeta)",
                    icon = Icons.Default.CreditCard,
                    bgColor = Color(0xFFE8F5E9),
                    textColor = Color(0xFF1B5E20),
                    testTag = "call_waiter_option_bill",
                    onClick = {
                        onSendCall("REQUEST_BILL")
                        onDismiss()
                    }
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Option 2: Necesito Atención
                WaitersCallOptionCard(
                    title = "Necesito Atención".translated(language),
                    description = "Atención general de mesero en mesa".translated(language),
                    icon = Icons.Default.Person,
                    bgColor = Color(0xFFFFF3E0),
                    textColor = Color(0xFFE65100),
                    testTag = "call_waiter_option_attention",
                    onClick = {
                        onSendCall("NEED_ATTENTION")
                        onDismiss()
                    }
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Option 3: Agua / Hielo
                WaitersCallOptionCard(
                    title = "Solicitar Agua / Hielo".translated(language),
                    description = "Solicitar jarra de agua o cubos de hielo extra".translated(language),
                    icon = Icons.Default.LocalDrink,
                    bgColor = Color(0xFFE1F5FE),
                    textColor = Color(0xFF0277BD),
                    testTag = "call_waiter_option_water",
                    onClick = {
                        onSendCall("REQUEST_WATER")
                        onDismiss()
                    }
                )

                Spacer(modifier = Modifier.height(18.dp))

                OutlinedButton(
                    onClick = onDismiss,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Cancelar".translated(language))
                }
            }
        }
    }
}

@Composable
private fun WaitersCallOptionCard(
    title: String,
    description: String,
    icon: ImageVector,
    bgColor: Color,
    textColor: Color,
    testTag: String,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = bgColor,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = textColor,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = textColor
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = textColor.copy(alpha = 0.8f)
                )
            }
        }
    }
}
