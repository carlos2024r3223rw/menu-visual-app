package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [MenuItem::class, WaitersCall::class, OrderHistory::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun menuItemDao(): MenuItemDao
    abstract fun waitersCallDao(): WaitersCallDao
    abstract fun orderHistoryDao(): OrderHistoryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "menu_visual_database"
                )
                .addCallback(AppDatabaseCallback(scope))
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class AppDatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateInitialData(database.menuItemDao(), database.waitersCallDao(), database.orderHistoryDao())
                }
            }
        }
    }
}

suspend fun populateInitialData(
    menuItemDao: MenuItemDao,
    waitersCallDao: WaitersCallDao,
    orderHistoryDao: OrderHistoryDao
) {
    if (menuItemDao.getMenuItemCount() == 0) {
        val initialItems = listOf(
            MenuItem(
                id = 1,
                name = "Hamburguesa Trufa Supreme",
                category = "Platos Fuertes",
                description = "Carne 100% Black Angus 200g, queso cheddar añejo, mermelada de tocino, alioli de trufa negra en pan brioche artesanal.",
                price = 245.0,
                originalPrice = 280.0,
                badgeTag = "RECOMENDADO",
                isAvailable = true,
                isBestseller = true,
                isGlutenFree = false,
                isVegetarian = false,
                isSpicy = false,
                viewsCount = 142,
                orderCount = 89,
                upsellPromptText = "¿Deseas agregar Papas Trufadas y Cerveza Artesanal IPA?",
                upsellSuggestedItemId = 2,
                upsellDiscountPrice = 65.0
            ),
            MenuItem(
                id = 2,
                name = "Papas Francesas Trufadas & Parmesano",
                category = "Entradas",
                description = "Papas corte fino crujientes con aceite de trufa blanca, queso parmesano Reggiano rallado y perejil fresco.",
                price = 110.0,
                originalPrice = null,
                badgeTag = "MÁS PEDIDO",
                isAvailable = true,
                isBestseller = true,
                isGlutenFree = true,
                isVegetarian = true,
                isSpicy = false,
                viewsCount = 195,
                orderCount = 130,
                upsellPromptText = null,
                upsellSuggestedItemId = null,
                upsellDiscountPrice = null
            ),
            MenuItem(
                id = 3,
                name = "Salmón Noruego a la Parrilla",
                category = "Platos Fuertes",
                description = "Filete de salmón de captura sustentable en costra de hierbas finas, servido sobre cama de espárragos y puré de camote.",
                price = 320.0,
                originalPrice = 360.0,
                badgeTag = "PROMO",
                isAvailable = true,
                isBestseller = false,
                isGlutenFree = true,
                isVegetarian = false,
                isSpicy = false,
                viewsCount = 188, // Alto número de vistas, pocas ventas -> excelente ejemplo para analítica!
                orderCount = 12,
                upsellPromptText = "¿Agregar Copa de Vino Blanco Sauvignon Blanc?",
                upsellSuggestedItemId = 6,
                upsellDiscountPrice = 90.0
            ),
            MenuItem(
                id = 4,
                name = "Tacos Ribeye al Carbón (3 pzs)",
                category = "Platos Fuertes",
                description = "Slices de Ribeye Prime macerado en chiles secos, montados en tortilla de maíz azul hecha a mano con guacamole y cebolla asada.",
                price = 225.0,
                originalPrice = null,
                badgeTag = "ESPECIALIDAD",
                isAvailable = true,
                isBestseller = true,
                isGlutenFree = true,
                isVegetarian = false,
                isSpicy = true,
                viewsCount = 160,
                orderCount = 104,
                upsellPromptText = "¿Agregar Guacamole Extra con Totopos y Margarita?",
                upsellSuggestedItemId = 5,
                upsellDiscountPrice = 75.0
            ),
            MenuItem(
                id = 5,
                name = "Guacamole Rústico con Totopos",
                category = "Entradas",
                description = "Aguacate Hass martajado al momento con jitomate, cilantro, chile serrano, queso cotija y totopos crujientes de maíz.",
                price = 135.0,
                originalPrice = null,
                badgeTag = null,
                isAvailable = true,
                isBestseller = true,
                isGlutenFree = true,
                isVegetarian = true,
                isSpicy = true,
                viewsCount = 110,
                orderCount = 78,
                upsellPromptText = null,
                upsellSuggestedItemId = null,
                upsellDiscountPrice = null
            ),
            MenuItem(
                id = 6,
                name = "Margarita Artesanal Frutos Rojos",
                category = "Bebidas",
                description = "Tequila reposado 100% de agave, infusionado con frutos rojos frescos, licor de naranja y un toque de escarchado de sal de gusano.",
                price = 140.0,
                originalPrice = 160.0,
                badgeTag = "PROMO",
                isAvailable = true,
                isBestseller = true,
                isGlutenFree = true,
                isVegetarian = true,
                isSpicy = false,
                viewsCount = 175,
                orderCount = 92,
                upsellPromptText = null,
                upsellSuggestedItemId = null,
                upsellDiscountPrice = null
            ),
            MenuItem(
                id = 7,
                name = "Cerveza IPA Artisan Draught",
                category = "Bebidas",
                description = "Cerveza artesanal de barril estilo India Pale Ale con notas cítricas, amargor balanceado y aroma a lúpulo fresco (500ml).",
                price = 95.0,
                originalPrice = null,
                badgeTag = null,
                isAvailable = true,
                isBestseller = false,
                isGlutenFree = false,
                isVegetarian = true,
                isSpicy = false,
                viewsCount = 98,
                orderCount = 65,
                upsellPromptText = null,
                upsellSuggestedItemId = null,
                upsellDiscountPrice = null
            ),
            MenuItem(
                id = 8,
                name = "Volcán Melted Chocolate & Vanilla",
                category = "Postres",
                description = "Pastel soufflé de chocolate belga con centro líquido tibio, acompañado de helado artesanal de vainilla de Papantla y frutos del bosque.",
                price = 125.0,
                originalPrice = 145.0,
                badgeTag = "FAVORITO",
                isAvailable = true,
                isBestseller = true,
                isGlutenFree = false,
                isVegetarian = true,
                isSpicy = false,
                viewsCount = 130,
                orderCount = 84,
                upsellPromptText = "¿Acompañar con Café Espresso Italiano Carajillo?",
                upsellSuggestedItemId = 9,
                upsellDiscountPrice = 70.0
            ),
            MenuItem(
                id = 9,
                name = "Carajillo Shake Shake",
                category = "Postres",
                description = "Licor 43 batido en shaker con espresso recién extraído y hielo cristalino. El digestivo clásico de la casa.",
                price = 150.0,
                originalPrice = null,
                badgeTag = "CHEF CHOICE",
                isAvailable = true,
                isBestseller = false,
                isGlutenFree = true,
                isVegetarian = true,
                isSpicy = false,
                viewsCount = 85,
                orderCount = 42,
                upsellPromptText = null,
                upsellSuggestedItemId = null,
                upsellDiscountPrice = null
            ),
            MenuItem(
                id = 10,
                name = "Bowl Plant-Based Quinoa & Avocado",
                category = "Platos Fuertes",
                description = "Quinoa orgánica, aguacate hass, garbanzos sazonados, jitomates cherry, vinagreta de limón y aderezo cremoso de tahini.",
                price = 195.0,
                originalPrice = null,
                badgeTag = "HEALTHY",
                isAvailable = true,
                isBestseller = false,
                isGlutenFree = true,
                isVegetarian = true,
                isSpicy = false,
                viewsCount = 74,
                orderCount = 28,
                upsellPromptText = null,
                upsellSuggestedItemId = null,
                upsellDiscountPrice = null
            )
        )
        menuItemDao.insertMenuItems(initialItems)

        // Seed sample pending waiter call
        waitersCallDao.insertCall(
            WaitersCall(
                tableNumber = 4,
                type = "REQUEST_BILL",
                note = "Mesa 4 pide la cuenta (Pago con tarjeta)",
                timestamp = System.currentTimeMillis() - 120000, // 2 mins ago
                isAttended = false
            )
        )
        waitersCallDao.insertCall(
            WaitersCall(
                tableNumber = 2,
                type = "NEED_ATTENTION",
                note = "Mesa 2 solicita servilletas y agua extra",
                timestamp = System.currentTimeMillis() - 340000,
                isAttended = false
            )
        )

        // Seed initial order history for owner analytics
        orderHistoryDao.insertOrder(
            OrderHistory(
                tableNumber = 1,
                itemsSummary = "2x Hamburguesa Trufa Supreme, 2x Papas Trufadas",
                totalAmount = 640.0,
                itemCount = 4,
                hasUpsell = true,
                timestamp = System.currentTimeMillis() - 3600000
            )
        )
        orderHistoryDao.insertOrder(
            OrderHistory(
                tableNumber = 5,
                itemsSummary = "1x Tacos Ribeye, 1x Margarita Frutos Rojos",
                totalAmount = 365.0,
                itemCount = 2,
                hasUpsell = true,
                timestamp = System.currentTimeMillis() - 1800000
            )
        )
    }
}
