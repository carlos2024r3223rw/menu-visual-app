package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import com.example.ui.LocalAppLanguage
import com.example.ui.translated

@Composable
fun CategoryAndFiltersRow(
    selectedCategory: String,
    bestsellersOnly: Boolean,
    glutenFreeOnly: Boolean,
    vegetarianOnly: Boolean,
    spicyOnly: Boolean,
    searchQuery: String,
    onCategorySelected: (String) -> Unit,
    onToggleBestseller: () -> Unit,
    onToggleGlutenFree: () -> Unit,
    onToggleVegetarian: () -> Unit,
    onToggleSpicy: () -> Unit,
    onSearchQueryChanged: (String) -> Unit
) {
    val language = LocalAppLanguage.current
    val categories = listOf("Todos", "Entradas", "Platos Fuertes", "Bebidas", "Postres", "Promos")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        // Search Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchQueryChanged,
                placeholder = { Text("Buscar platillo, ingrediente...".translated(language)) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Buscar",
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchQueryChanged("") }) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "Limpiar")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = Color.LightGray.copy(alpha = 0.5f),
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.15f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("search_menu_input")
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Categories Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { cat ->
                val isSelected = cat.equals(selectedCategory, ignoreCase = true)
                val bgColor by animateColorAsState(
                    targetValue = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerHigh,
                    label = "catBg"
                )
                val textColor by animateColorAsState(
                    targetValue = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                    label = "catTxt"
                )

                Surface(
                    onClick = { onCategorySelected(cat) },
                    shape = RoundedCornerShape(20.dp),
                    color = bgColor,
                    shadowElevation = if (isSelected) 2.dp else 0.dp,
                    modifier = Modifier.testTag("category_tab_$cat")
                ) {
                    Text(
                        text = cat.translated(language),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                        ),
                        color = textColor,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Allergen & Preference Chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilterChip(
                selected = bestsellersOnly,
                onClick = onToggleBestseller,
                label = { Text("⭐ " + "MÁS VENDIDOS".translated(language), fontWeight = FontWeight.SemiBold) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFFFFB300),
                    selectedLabelColor = Color.Black
                ),
                modifier = Modifier.testTag("filter_chip_bestsellers")
            )

            FilterChip(
                selected = glutenFreeOnly,
                onClick = onToggleGlutenFree,
                label = { Text("🌾 " + "Sin Gluten".translated(language), fontWeight = FontWeight.Medium) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFF81C784),
                    selectedLabelColor = Color.Black
                ),
                modifier = Modifier.testTag("filter_chip_gluten_free")
            )

            FilterChip(
                selected = vegetarianOnly,
                onClick = onToggleVegetarian,
                label = { Text("🌿 " + "Vegetariano".translated(language), fontWeight = FontWeight.Medium) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFF66BB6A),
                    selectedLabelColor = Color.White
                ),
                modifier = Modifier.testTag("filter_chip_vegetarian")
            )

            FilterChip(
                selected = spicyOnly,
                onClick = onToggleSpicy,
                label = { Text("🌶️ " + "Picante".translated(language), fontWeight = FontWeight.Medium) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFFEF5350),
                    selectedLabelColor = Color.White
                ),
                modifier = Modifier.testTag("filter_chip_spicy")
            )
        }
    }
}
