package com.example.data.repository

import com.example.data.local.MenuItem
import com.example.data.local.MenuItemDao
import com.example.data.local.OrderHistory
import com.example.data.local.OrderHistoryDao
import com.example.data.local.WaitersCall
import com.example.data.local.WaitersCallDao
import kotlinx.coroutines.flow.Flow

class MenuRepository(
    private val menuItemDao: MenuItemDao,
    private val waitersCallDao: WaitersCallDao,
    private val orderHistoryDao: OrderHistoryDao
) {
    val allMenuItems: Flow<List<MenuItem>> = menuItemDao.getAllMenuItems()
    val activeWaitersCalls: Flow<List<WaitersCall>> = waitersCallDao.getPendingCalls()
    val allWaitersCalls: Flow<List<WaitersCall>> = waitersCallDao.getAllCalls()
    val orderHistory: Flow<List<OrderHistory>> = orderHistoryDao.getAllOrders()
    val totalRevenue: Flow<Double?> = orderHistoryDao.getTotalRevenueFlow()
    val totalOrdersCount: Flow<Int> = orderHistoryDao.getTotalOrderCountFlow()

    suspend fun getMenuItemById(id: Int): MenuItem? = menuItemDao.getMenuItemById(id)

    suspend fun updateStockAvailability(id: Int, isAvailable: Boolean) {
        menuItemDao.updateAvailability(id, isAvailable)
    }

    suspend fun updatePriceAndPromo(id: Int, newPrice: Double, originalPrice: Double?, badgeTag: String?) {
        menuItemDao.updatePriceAndPromo(id, newPrice, originalPrice, badgeTag)
    }

    suspend fun registerDishView(id: Int) {
        menuItemDao.incrementViewCount(id)
    }

    suspend fun createWaiterCall(tableNumber: Int, type: String, note: String) {
        waitersCallDao.insertCall(
            WaitersCall(
                tableNumber = tableNumber,
                type = type,
                note = note,
                timestamp = System.currentTimeMillis(),
                isAttended = false
            )
        )
    }

    suspend fun markCallAttended(callId: Int) {
        waitersCallDao.markAsAttended(callId)
    }

    suspend fun clearAllCalls() {
        waitersCallDao.clearAllCalls()
    }

    suspend fun submitOrder(tableNumber: Int, items: List<Pair<MenuItem, Int>>, hasUpsell: Boolean, total: Double) {
        // Record order summary
        val summary = items.joinToString(", ") { "${it.second}x ${it.first.name}" }
        val count = items.sumOf { it.second }

        orderHistoryDao.insertOrder(
            OrderHistory(
                tableNumber = tableNumber,
                itemsSummary = summary,
                totalAmount = total,
                itemCount = count,
                hasUpsell = hasUpsell,
                timestamp = System.currentTimeMillis()
            )
        )

        // Increment order counts for analytics
        items.forEach { (item, qty) ->
            menuItemDao.incrementOrderCount(item.id, qty)
        }
    }

    suspend fun saveMenuItem(item: MenuItem) {
        if (item.id == 0) {
            menuItemDao.insertMenuItem(item)
        } else {
            menuItemDao.updateMenuItem(item)
        }
    }

    suspend fun deleteMenuItem(id: Int) {
        menuItemDao.deleteMenuItem(id)
    }
}
