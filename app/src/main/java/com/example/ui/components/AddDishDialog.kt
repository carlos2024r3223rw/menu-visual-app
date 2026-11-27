package com.example.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.data.local.MenuItem

import com.example.ui.LocalAppCurrency
import com.example.ui.LocalAppLanguage
import com.example.ui.formatPrice
import com.example.ui.translated

@Composable
fun AddDishDialog(
    onSave: (MenuItem) -> Unit,
    onDismiss: () -> Unit
) {
    val language = LocalAppLanguage.current
    val currency = LocalAppCurrency.current
    var name by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Platos Fuertes") }
    var description by remember { mutableStateOf("") }
    var priceText by remember { mutableStateOf("") }
    var isGlutenFree by remember { mutableStateOf(false) }
    var isVegetarian by remember { mutableStateOf(false) }
    var isSpicy by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = "Agregar Nuevo Platillo".translated(language),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nombre del Platillo".translated(language)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = category,
                    onValueChange = { category = it },
                    label = { Text("Categoría (Entradas, Fuertes, Bebidas, Postres)".translated(language)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Descripción corta tentadora".translated(language)) },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = priceText,
                    onValueChange = { priceText = it },
                    label = { Text("Precio (${currency.symbol})".translated(language)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isGlutenFree, onCheckedChange = { isGlutenFree = it })
                    Text("🌾 " + "Sin Gluten".translated(language))
                    Spacer(modifier = Modifier.width(12.dp))
                    Checkbox(checked = isVegetarian, onCheckedChange = { isVegetarian = it })
                    Text("🌿 " + "Veggie".translated(language))
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isSpicy, onCheckedChange = { isSpicy = it })
                    Text("🌶️ " + "Picante".translated(language))
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        val p = priceText.toDoubleOrNull() ?: 100.0
                        onSave(
                            MenuItem(
                                name = name.ifBlank { "Platillo Especial" },
                                category = category,
                                description = description,
                                price = p,
                                isAvailable = true,
                                isGlutenFree = isGlutenFree,
                                isVegetarian = isVegetarian,
                                isSpicy = isSpicy
                            )
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Publicar al Menú al Instante".translated(language))
                }
            }
        }
    }
}
