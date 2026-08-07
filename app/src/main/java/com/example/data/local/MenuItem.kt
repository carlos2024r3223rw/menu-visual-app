package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "menu_items")
data class MenuItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val category: String, // "Entradas", "Platos Fuertes", "Bebidas", "Postres", "Para Compartir"
    val description: String,
    val price: Double,
    val originalPrice: Double? = null,
    val badgeTag: String? = null, // "PROMO", "NUEVO", "RECOMENDADO"
    val isAvailable: Boolean = true, // Control de stock en tiempo real
    val isBestseller: Boolean = false, // "Los más vendidos"
    val isGlutenFree: Boolean = false, // "Sin gluten"
    val isVegetarian: Boolean = false, // "Vegetariano"
    val isSpicy: Boolean = false, // "Picante"
    val viewsCount: Int = 0, // Analítica: cuántas veces se vio
    val orderCount: Int = 0, // Analítica: cuántas veces se pidió
    val upsellPromptText: String? = null, // p.ej. "¿Deseas agregar Papas Trufadas o Bebida Extra?"
    val upsellSuggestedItemId: Int? = null, // ID del item sugerido para upselling
    val upsellDiscountPrice: Double? = null // Precio especial de upselling
)
