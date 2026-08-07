package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WaitersCallDao {
    @Query("SELECT * FROM waiters_calls ORDER BY isAttended ASC, timestamp DESC")
    fun getAllCalls(): Flow<List<WaitersCall>>

    @Query("SELECT * FROM waiters_calls WHERE isAttended = 0 ORDER BY timestamp DESC")
    fun getPendingCalls(): Flow<List<WaitersCall>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCall(call: WaitersCall)

    @Query("UPDATE waiters_calls SET isAttended = 1 WHERE id = :id")
    suspend fun markAsAttended(id: Int)

    @Query("DELETE FROM waiters_calls")
    suspend fun clearAllCalls()
}
