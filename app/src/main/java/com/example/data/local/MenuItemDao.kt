package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MenuItemDao {
    @Query("SELECT * FROM menu_items ORDER BY isBestseller DESC, id ASC")
    fun getAllMenuItems(): Flow<List<MenuItem>>

    @Query("SELECT * FROM menu_items WHERE id = :id")
    suspend fun getMenuItemById(id: Int): MenuItem?

    @Query("UPDATE menu_items SET isAvailable = :isAvailable WHERE id = :id")
    suspend fun updateAvailability(id: Int, isAvailable: Boolean)

    @Query("UPDATE menu_items SET price = :newPrice, originalPrice = :originalPrice, badgeTag = :badgeTag WHERE id = :id")
    suspend fun updatePriceAndPromo(id: Int, newPrice: Double, originalPrice: Double?, badgeTag: String?)

    @Query("UPDATE menu_items SET viewsCount = viewsCount + 1 WHERE id = :id")
    suspend fun incrementViewCount(id: Int)

    @Query("UPDATE menu_items SET orderCount = orderCount + :count WHERE id = :id")
    suspend fun incrementOrderCount(id: Int, count: Int = 1)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMenuItems(items: List<MenuItem>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMenuItem(item: MenuItem): Long

    @Update
    suspend fun updateMenuItem(item: MenuItem)

    @Query("DELETE FROM menu_items WHERE id = :id")
    suspend fun deleteMenuItem(id: Int)

    @Query("SELECT COUNT(*) FROM menu_items")
    suspend fun getMenuItemCount(): Int
}
