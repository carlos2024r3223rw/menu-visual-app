package com.example.ui.components

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PointOfSale
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.local.MenuItem
import com.example.data.local.OrderHistory
import com.example.data.local.WaitersCall
import com.example.ui.AdminTab
import com.example.ui.LocalAppCurrency
import com.example.ui.LocalAppLanguage
import com.example.ui.formatPrice
import com.example.ui.translated

@Composable
fun OwnerAdminView(
    activeTab: AdminTab,
    menuItems: List<MenuItem>,
    activeCalls: List<WaitersCall>,
    orderHistory: List<OrderHistory>,
    totalRevenue: Double,
    totalOrdersCount: Int,
    onTabSelected: (AdminTab) -> Unit,
    onToggleStock: (id: Int, currentAvailable: Boolean) -> Unit,
    onEditDish: (MenuItem) -> Unit,
    onAddDishClick: () -> Unit,
    onMarkCallAttended: (Int) -> Unit
) {
    val language = LocalAppLanguage.current

    Scaffold(
        floatingActionButton = {
            if (activeTab == AdminTab.STOCK_AND_PRICES) {
                FloatingActionButton(
                    onClick = onAddDishClick,
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = Color.White,
                    modifier = Modifier.testTag("add_new_dish_fab")
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Agregar Nuevo Platillo".translated(language))
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Admin Navigation Tabs
            TabRow(
                selectedTabIndex = activeTab.ordinal,
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            ) {
                Tab(
                    selected = activeTab == AdminTab.STOCK_AND_PRICES,
                    onClick = { onTabSelected(AdminTab.STOCK_AND_PRICES) },
                    text = { Text("Stock & Precios".translated(language), fontWeight = FontWeight.Bold) },
                    icon = { Icon(imageVector = Icons.Default.RestaurantMenu, contentDescription = null) },
                    modifier = Modifier.testTag("admin_tab_stock")
                )
                Tab(
                    selected = activeTab == AdminTab.ANALYTICS,
                    onClick = { onTabSelected(AdminTab.ANALYTICS) },
                    text = { Text("Analítica Ventas".translated(language), fontWeight = FontWeight.Bold) },
                    icon = { Icon(imageVector = Icons.Default.Analytics, contentDescription = null) },
                    modifier = Modifier.testTag("admin_tab_analytics")
                )
                Tab(
                    selected = activeTab == AdminTab.WAITER_RADAR,
                    onClick = { onTabSelected(AdminTab.WAITER_RADAR) },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Meseros".translated(language), fontWeight = FontWeight.Bold)
                            if (activeCalls.isNotEmpty()) {
                                Spacer(modifier = Modifier.width(4.dp))
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = Color.Red
                                ) {
                                    Text(
                                        text = "${activeCalls.size}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                    },
                    icon = { Icon(imageVector = Icons.Default.NotificationsActive, contentDescription = null) },
                    modifier = Modifier.testTag("admin_tab_waiters")
                )
            }

            // Crossfade content
            Crossfade(targetState = activeTab, label = "AdminTabs") { tab ->
                when (tab) {
                    AdminTab.STOCK_AND_PRICES -> AdminStockAndPricesTab(
                        menuItems = menuItems,
                        onToggleStock = onToggleStock,
                        onEditDish = onEditDish
                    )
                    AdminTab.ANALYTICS -> AdminAnalyticsTab(
                        menuItems = menuItems,
                        totalRevenue = totalRevenue,
                        totalOrdersCount = totalOrdersCount,
                        orderHistory = orderHistory
                    )
                    AdminTab.WAITER_RADAR -> AdminWaiterRadarTab(
                        activeCalls = activeCalls,
                        onMarkAttended = onMarkCallAttended
                    )
                }
            }
        }
    }
}

@Composable
private fun AdminStockAndPricesTab(
    menuItems: List<MenuItem>,
    onToggleStock: (id: Int, currentAvailable: Boolean) -> Unit,
    onEditDish: (MenuItem) -> Unit
) {
    val language = LocalAppLanguage.current
    val currency = LocalAppCurrency.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color(0xFFE8F5E9),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = Color(0xFF2E7D32)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Control en Tiempo Real: Desactiva platillos agotados en un toque para ocultarlos o marcar 'Agotado' al instante en las tablets.".translated(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF1B5E20)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(menuItems) { item ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (item.isAvailable) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_item_row_${item.id}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = item.name.translated(language),
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                )
                                if (!item.isAvailable) {
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = Color.Red
                                    ) {
                                        Text(
                                            text = "AGOTADO".translated(language),
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(2.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "${"Precio".translated(language)}: ${formatPrice(item.price, currency)}",
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                )
                                if (item.badgeTag != null) {
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "• Tag: ${item.badgeTag.translated(language)}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            IconButton(onClick = { onEditDish(item) }) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = "Editar Precio & Promoción".translated(language),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }

                            // Toggle Switch for Disponibilidad
                            Switch(
                                checked = item.isAvailable,
                                onCheckedChange = { onToggleStock(item.id, item.isAvailable) },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = Color(0xFF2E7D32)
                                ),
                                modifier = Modifier.testTag("stock_switch_${item.id}")
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminAnalyticsTab(
    menuItems: List<MenuItem>,
    totalRevenue: Double,
    totalOrdersCount: Int,
    orderHistory: List<OrderHistory>
) {
    val language = LocalAppLanguage.current
    val currency = LocalAppCurrency.current
    val scrollState = rememberScrollState()

    // Find "Plato más visto que pocos piden" (High views, low orders)
    val highViewLowOrderDish = menuItems.maxByOrNull {
        if (it.orderCount > 0) (it.viewsCount.toDouble() / it.orderCount) else (it.viewsCount * 2.0)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Sales Summary Header Cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1E1412)
                ),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.PointOfSale, contentDescription = null, tint = Color(0xFFFFD54F))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Ventas Hoy".translated(language), style = MaterialTheme.typography.labelMedium, color = Color.LightGray)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = formatPrice(totalRevenue, currency),
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                        color = Color(0xFFFFD54F)
                    )
                }
            }

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF2C1E1B)
                ),
                modifier = Modifier.weight(1f)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.TrendingUp, contentDescription = null, tint = Color(0xFF81C784))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Pedidos".translated(language), style = MaterialTheme.typography.labelMedium, color = Color.LightGray)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "$totalOrdersCount " + "órdenes".translated(language),
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                        color = Color.White
                    )
                }
            }
        }

        // Key Insight 1: "Plato más visto que pocos piden"
        if (highViewLowOrderDish != null) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFF8E1)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = "Oportunidad de Venta",
                            tint = Color(0xFFF57F17),
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "OPORTUNIDAD DE MEJORA EN MENÚ".translated(language),
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.Black,
                                letterSpacing = 1.sp
                            ),
                            color = Color(0xFFF57F17)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = highViewLowOrderDish.name.translated(language),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Visto %d veces en la tablet pero solo pedido %d veces.".translated(language).format(highViewLowOrderDish.viewsCount, highViewLowOrderDish.orderCount),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF3E2723)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFFFECB3)
                    ) {
                        Text(
                            text = "Recomendación del Sistema: El platillo llama mucho la atención. Prueba bajar su precio $20 o mejorar la foto/descripción para aumentar conversión.".translated(language),
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                            color = Color(0xFF5D4037),
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }

        // Key Insight 2: "Combinación de Upselling más Vendida"
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFE1F5FE)
            )
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Analytics, contentDescription = null, tint = Color(0xFF0288D1))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "COMBINACIÓN UPSELLING TOP".translated(language),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Black,
                            letterSpacing = 1.sp
                        ),
                        color = Color(0xFF0288D1)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Hamburguesa Trufa + Papas Trufadas & Cerveza".translated(language),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color(0xFF01579B)
                )

                Text(
                    text = "El 42% de los clientes aceptan la sugerencia automática al agregar la hamburguesa.".translated(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF0277BD)
                )
            }
        }

        // Ranking of Dishes
        Text(
            text = "Platillos Más Vendidos".translated(language),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
        )

        menuItems.sortedByDescending { it.orderCount }.take(5).forEach { dish ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = dish.name.translated(language), style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                        Text(text = "${"Categoría:".translated(language)} ${dish.category.translated(language)}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = "${dish.orderCount} " + "pedidos".translated(language),
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminWaiterRadarTab(
    activeCalls: List<WaitersCall>,
    onMarkAttended: (Int) -> Unit
) {
    val language = LocalAppLanguage.current
    if (activeCalls.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = Color(0xFF2E7D32),
                    modifier = Modifier.size(64.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "¡Todas las mesas están atendidas!".translated(language),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
                Text(
                    text = "No hay solicitudes pendientes de meseros en este momento.".translated(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(activeCalls) { call ->
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (call.type == "REQUEST_BILL") Color(0xFFE8F5E9) else Color(0xFFFFF3E0)
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("waiter_call_row_${call.id}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (call.type == "REQUEST_BILL") Color(0xFF2E7D32) else Color(0xFFE65100)
                            ) {
                                Text(
                                    text = if (call.type == "REQUEST_BILL") "PIDE LA CUENTA".translated(language) else "ATENCIÓN MESERO".translated(language),
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "${"MESA".translated(language)} ${call.tableNumber}",
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Black),
                                color = Color.Black
                            )

                            Text(
                                text = call.note.translated(language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.DarkGray
                            )
                        }

                        Button(
                            onClick = { onMarkAttended(call.id) },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Black,
                                contentColor = Color.White
                            ),
                            modifier = Modifier.testTag("attend_waiter_call_${call.id}")
                        ) {
                            Text("Atender".translated(language))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EditPriceDialog(
    item: MenuItem,
    onSave: (newPrice: Double, originalPrice: Double?, badgeTag: String?) -> Unit,
    onDismiss: () -> Unit
) {
    val language = LocalAppLanguage.current
    val currency = LocalAppCurrency.current
    var priceText by remember { mutableStateOf(item.price.toInt().toString()) }
    var promoText by remember { mutableStateOf(item.originalPrice?.toInt()?.toString() ?: "") }
    var badgeTag by remember { mutableStateOf(item.badgeTag ?: "") }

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
            ) {
                Text(
                    text = "Editar Precio & Promoción".translated(language),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
                Text(
                    text = item.name.translated(language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = priceText,
                    onValueChange = { priceText = it },
                    label = { Text("Precio Actual (${currency.symbol})".translated(language)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = promoText,
                    onValueChange = { promoText = it },
                    label = { Text("Precio Anterior / Tachado (${currency.symbol})".translated(language)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = badgeTag,
                    onValueChange = { badgeTag = it },
                    label = { Text("Etiqueta Promocional (p.ej. PROMO, 2X1)".translated(language)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        val np = priceText.toDoubleOrNull() ?: item.price
                        val op = promoText.toDoubleOrNull()
                        val bt = badgeTag.ifBlank { null }
                        onSave(np, op, bt)
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Guardar Cambios Instantáneos".translated(language))
                }
            }
        }
    }
}
