package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.AddDishDialog
import com.example.ui.components.CartBottomBarAndDrawer
import com.example.ui.components.CategoryAndFiltersRow
import com.example.ui.components.DishCard
import com.example.ui.components.DishDetailModal
import com.example.ui.components.EditPriceDialog
import com.example.ui.components.HeaderBar
import com.example.ui.components.OwnerAdminView
import com.example.ui.components.UpsellModalDialog
import com.example.ui.components.WaitersCallModal

import androidx.compose.runtime.CompositionLocalProvider
import com.example.ui.components.SettingsDialog

@Composable
fun MainScreen(viewModel: MenuViewModel) {
    val appMode by viewModel.appMode.collectAsStateWithLifecycle()
    val selectedTable by viewModel.selectedTable.collectAsStateWithLifecycle()
    val adminTab by viewModel.adminTab.collectAsStateWithLifecycle()

    val currentLanguage by viewModel.currentLanguage.collectAsStateWithLifecycle()
    val currentCurrency by viewModel.currentCurrency.collectAsStateWithLifecycle()
    val showSettingsDialog by viewModel.showSettingsDialog.collectAsStateWithLifecycle()

    val filteredDishes by viewModel.filteredMenuItems.collectAsStateWithLifecycle()
    val allDishes by viewModel.allMenuItems.collectAsStateWithLifecycle()

    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val bestsellerFilter by viewModel.bestsellerFilter.collectAsStateWithLifecycle()
    val glutenFreeFilter by viewModel.glutenFreeFilter.collectAsStateWithLifecycle()
    val vegetarianFilter by viewModel.vegetarianFilter.collectAsStateWithLifecycle()
    val spicyFilter by viewModel.spicyFilter.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()

    val cartItems by viewModel.cartItems.collectAsStateWithLifecycle()
    val upsellCandidate by viewModel.upsellCandidate.collectAsStateWithLifecycle()
    val selectedDishDetail by viewModel.selectedDishDetail.collectAsStateWithLifecycle()
    val userNotification by viewModel.userNotification.collectAsStateWithLifecycle()

    val editingMenuItem by viewModel.editingMenuItem.collectAsStateWithLifecycle()
    val showAddDishDialog by viewModel.showAddDishDialog.collectAsStateWithLifecycle()

    val activeCalls by viewModel.activeWaitersCalls.collectAsStateWithLifecycle()
    val orderHistory by viewModel.orderHistory.collectAsStateWithLifecycle()
    val totalRevenue by viewModel.totalRevenue.collectAsStateWithLifecycle()
    val totalOrdersCount by viewModel.totalOrdersCount.collectAsStateWithLifecycle()

    var showWaitersCallModal by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(userNotification) {
        userNotification?.let { msg ->
            snackbarHostState.showSnackbar(msg.translated(currentLanguage))
            viewModel.clearNotification()
        }
    }

    CompositionLocalProvider(
        LocalAppLanguage provides currentLanguage,
        LocalAppCurrency provides currentCurrency
    ) {
        Scaffold(
            topBar = {
            HeaderBar(
                currentMode = appMode,
                selectedTable = selectedTable,
                activeCallsCount = activeCalls.size,
                onTableSelected = { viewModel.setSelectedTable(it) },
                onModeToggle = { viewModel.setAppMode(it) },
                onOpenCallWaiterModal = { showWaitersCallModal = true },
                onOpenSettings = { viewModel.openSettingsDialog() }
            )
        },
        bottomBar = {
            if (appMode == AppMode.CLIENT_TABLE) {
                CartBottomBarAndDrawer(
                    cartItems = cartItems,
                    selectedTable = selectedTable,
                    onUpdateQuantity = { id, delta -> viewModel.updateCartQuantity(id, delta) },
                    onCheckout = { viewModel.checkoutOrder() }
                )
            }
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    containerColor = Color(0xFF1E1412),
                    contentColor = Color.White,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(data.visuals.message, fontWeight = FontWeight.Bold)
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            if (appMode == AppMode.CLIENT_TABLE) {
                // CLIENT / TABLE MENU VIEW
                Column(modifier = Modifier.fillMaxSize()) {
                    CategoryAndFiltersRow(
                        selectedCategory = selectedCategory,
                        bestsellersOnly = bestsellerFilter,
                        glutenFreeOnly = glutenFreeFilter,
                        vegetarianOnly = vegetarianFilter,
                        spicyOnly = spicyFilter,
                        searchQuery = searchQuery,
                        onCategorySelected = { viewModel.setCategory(it) },
                        onToggleBestseller = { viewModel.toggleBestsellerFilter() },
                        onToggleGlutenFree = { viewModel.toggleGlutenFreeFilter() },
                        onToggleVegetarian = { viewModel.toggleVegetarianFilter() },
                        onToggleSpicy = { viewModel.toggleSpicyFilter() },
                        onSearchQueryChanged = { viewModel.setSearchQuery(it) }
                    )

                    if (filteredDishes.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    imageVector = Icons.Default.RestaurantMenu,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(56.dp)
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "No se encontraron platillos con esos filtros.".translated(currentLanguage),
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = "Prueba cambiando de categoría o limpiando la búsqueda.".translated(currentLanguage),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    } else {
                        LazyVerticalGrid(
                            columns = GridCells.Adaptive(minSize = 160.dp),
                            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 100.dp),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                            modifier = Modifier
                                .fillMaxSize()
                                .testTag("dishes_grid")
                        ) {
                            items(filteredDishes, key = { it.id }) { dish ->
                                DishCard(
                                    dish = dish,
                                    onDishClick = { viewModel.selectDishDetail(it) },
                                    onAddToCart = { viewModel.addToCart(it) }
                                )
                            }
                        }
                    }
                }
            } else {
                // OWNER / ADMIN DASHBOARD VIEW
                OwnerAdminView(
                    activeTab = adminTab,
                    menuItems = allDishes,
                    activeCalls = activeCalls,
                    orderHistory = orderHistory,
                    totalRevenue = totalRevenue ?: 0.0,
                    totalOrdersCount = totalOrdersCount,
                    onTabSelected = { viewModel.setAdminTab(it) },
                    onToggleStock = { id, available -> viewModel.toggleDishAvailability(id, available) },
                    onEditDish = { viewModel.openEditDish(it) },
                    onAddDishClick = { viewModel.openAddDishDialog() },
                    onMarkCallAttended = { viewModel.markCallAttended(it) }
                )
            }

            // MODALS & DIALOGS
            // 1. Smart Upsell Modal
            upsellCandidate?.let { (mainDish, suggestedDish) ->
                UpsellModalDialog(
                    mainDish = mainDish,
                    suggestedDish = suggestedDish,
                    onAcceptUpsell = { m, s -> viewModel.acceptUpsell(m, s) },
                    onDeclineUpsell = { m -> viewModel.declineUpsell(m) },
                    onDismiss = { viewModel.dismissUpsellModal() }
                )
            }

            // 2. Call Waiter Modal
            if (showWaitersCallModal) {
                WaitersCallModal(
                    tableNumber = selectedTable,
                    onSendCall = { type -> viewModel.callWaiter(type) },
                    onDismiss = { showWaitersCallModal = false }
                )
            }

            // 3. Dish Detail Modal
            selectedDishDetail?.let { dish ->
                DishDetailModal(
                    dish = dish,
                    onAddToCart = { viewModel.addToCart(it) },
                    onDismiss = { viewModel.dismissDishDetail() }
                )
            }

            // 4. Edit Price & Promo Dialog (Admin)
            editingMenuItem?.let { item ->
                EditPriceDialog(
                    item = item,
                    onSave = { np, op, bt -> viewModel.updateDishPriceAndPromo(item.id, np, op, bt) },
                    onDismiss = { viewModel.closeEditDish() }
                )
            }

            // 5. Add Dish Dialog (Admin)
            if (showAddDishDialog) {
                AddDishDialog(
                    onSave = { viewModel.saveNewDish(it) },
                    onDismiss = { viewModel.closeAddDishDialog() }
                )
            }

            // 6. Settings Dialog
            if (showSettingsDialog) {
                SettingsDialog(
                    currentLanguage = currentLanguage,
                    currentCurrency = currentCurrency,
                    onLanguageSelected = { viewModel.setLanguage(it) },
                    onCurrencySelected = { viewModel.setCurrency(it) },
                    onDismiss = { viewModel.closeSettingsDialog() }
                )
            }
        }
    }
}
}
