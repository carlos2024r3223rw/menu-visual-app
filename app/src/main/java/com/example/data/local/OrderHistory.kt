package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "order_history")
data class OrderHistory(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tableNumber: Int,
    val itemsSummary: String,
    val totalAmount: Double,
    val itemCount: Int,
    val hasUpsell: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)
