package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "waiters_calls")
data class WaitersCall(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tableNumber: Int,
    val type: String, // "NEED_ATTENTION", "REQUEST_BILL", "REQUEST_WATER"
    val note: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isAttended: Boolean = false
)
