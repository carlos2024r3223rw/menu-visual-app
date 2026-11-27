package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.MenuItem
import com.example.data.local.OrderHistory
import com.example.data.local.WaitersCall
import com.example.data.repository.MenuRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AppMode {
    CLIENT_TABLE,
    OWNER_ADMIN
}

enum class AdminTab {
    STOCK_AND_PRICES,
    ANALYTICS,
    WAITER_RADAR
}

data class CartItem(
    val item: MenuItem,
    val quantity: Int,
    val isUpsellAdded: Boolean = false
)

data class MenuFilters(
    val category: String = "Todos",
    val bestseller: Boolean = false,
    val glutenFree: Boolean = false,
    val vegetarian: Boolean = false,
    val spicy: Boolean = false
)

class MenuViewModel(private val repository: MenuRepository) : ViewModel() {

    // App state
    private val _appMode = MutableStateFlow(AppMode.CLIENT_TABLE)
    val appMode: StateFlow<AppMode> = _appMode.asStateFlow()

    private val _selectedTable = MutableStateFlow(4)
    val selectedTable: StateFlow<Int> = _selectedTable.asStateFlow()

    private val _adminTab = MutableStateFlow(AdminTab.STOCK_AND_PRICES)
    val adminTab: StateFlow<AdminTab> = _adminTab.asStateFlow()

    // Filters & Category
    private val _selectedCategory = MutableStateFlow("Todos")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _bestsellerFilter = MutableStateFlow(false)
    val bestsellerFilter: StateFlow<Boolean> = _bestsellerFilter.asStateFlow()

    private val _glutenFreeFilter = MutableStateFlow(false)
    val glutenFreeFilter: StateFlow<Boolean> = _glutenFreeFilter.asStateFlow()

    private val _vegetarianFilter = MutableStateFlow(false)
    val vegetarianFilter: StateFlow<Boolean> = _vegetarianFilter.asStateFlow()

    private val _spicyFilter = MutableStateFlow(false)
    val spicyFilter: StateFlow<Boolean> = _spicyFilter.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // Cart
    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    // Upsell Modal State
    private val _upsellCandidate = MutableStateFlow<Pair<MenuItem, MenuItem>?>(null)
    val upsellCandidate: StateFlow<Pair<MenuItem, MenuItem>?> = _upsellCandidate.asStateFlow()

    // Detail modal
    private val _selectedDishDetail = MutableStateFlow<MenuItem?>(null)
    val selectedDishDetail: StateFlow<MenuItem?> = _selectedDishDetail.asStateFlow()

    // Notifications / Toasts
    private val _userNotification = MutableStateFlow<String?>(null)
    val userNotification: StateFlow<String?> = _userNotification.asStateFlow()

    // Admin Editing state
    private val _editingMenuItem = MutableStateFlow<MenuItem?>(null)
    val editingMenuItem: StateFlow<MenuItem?> = _editingMenuItem.asStateFlow()

    private val _showAddDishDialog = MutableStateFlow(false)
    val showAddDishDialog: StateFlow<Boolean> = _showAddDishDialog.asStateFlow()

    private val _currentLanguage = MutableStateFlow(AppLanguage.SPANISH)
    val currentLanguage: StateFlow<AppLanguage> = _currentLanguage.asStateFlow()

    private val _currentCurrency = MutableStateFlow(AppCurrency.USD)
    val currentCurrency: StateFlow<AppCurrency> = _currentCurrency.asStateFlow()

    private val _showSettingsDialog = MutableStateFlow(false)
    val showSettingsDialog: StateFlow<Boolean> = _showSettingsDialog.asStateFlow()

    // Database flows
    val allMenuItems: StateFlow<List<MenuItem>> = repository.allMenuItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val activeWaitersCalls: StateFlow<List<WaitersCall>> = repository.activeWaitersCalls
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val orderHistory: StateFlow<List<OrderHistory>> = repository.orderHistory
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalRevenue: StateFlow<Double?> = repository.totalRevenue
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val totalOrdersCount: StateFlow<Int> = repository.totalOrdersCount
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    private val _filterFlags = combine(
        _selectedCategory,
        _bestsellerFilter,
        _glutenFreeFilter,
        _vegetarianFilter,
        _spicyFilter
    ) { cat, best, gf, veg, sp ->
        MenuFilters(category = cat, bestseller = best, glutenFree = gf, vegetarian = veg, spicy = sp)
    }

    // Filtered menu items for Client UI
    val filteredMenuItems: StateFlow<List<MenuItem>> = combine(
        allMenuItems,
        _filterFlags,
        _searchQuery
    ) { items, filters, query ->
        items.filter { item ->
            val matchCategory = filters.category == "Todos" || (filters.category == "Promos" && item.originalPrice != null) || item.category.equals(filters.category, ignoreCase = true)
            val matchBestseller = !filters.bestseller || item.isBestseller
            val matchGlutenFree = !filters.glutenFree || item.isGlutenFree
            val matchVegetarian = !filters.vegetarian || item.isVegetarian
            val matchSpicy = !filters.spicy || item.isSpicy
            val matchQuery = query.isBlank() || item.name.contains(query, ignoreCase = true) || item.description.contains(query, ignoreCase = true)

            matchCategory && matchBestseller && matchGlutenFree && matchVegetarian && matchSpicy && matchQuery
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Actions
    fun setAppMode(mode: AppMode) {
        _appMode.value = mode
    }

    fun setSelectedTable(tableNum: Int) {
        _selectedTable.value = tableNum
    }

    fun setAdminTab(tab: AdminTab) {
        _adminTab.value = tab
    }

    fun setCategory(category: String) {
        _selectedCategory.value = category
    }

    fun toggleBestsellerFilter() {
        _bestsellerFilter.value = !_bestsellerFilter.value
    }

    fun toggleGlutenFreeFilter() {
        _glutenFreeFilter.value = !_glutenFreeFilter.value
    }

    fun toggleVegetarianFilter() {
        _vegetarianFilter.value = !_vegetarianFilter.value
    }

    fun toggleSpicyFilter() {
        _spicyFilter.value = !_spicyFilter.value
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun clearNotification() {
        _userNotification.value = null
    }

    fun openSettingsDialog() {
        _showSettingsDialog.value = true
    }

    fun closeSettingsDialog() {
        _showSettingsDialog.value = false
    }

    fun setLanguage(language: AppLanguage) {
        _currentLanguage.value = language
        _userNotification.value = if (language == AppLanguage.SPANISH) "Idioma cambiado a Español" else "Language changed to English"
    }

    fun setCurrency(currency: AppCurrency) {
        _currentCurrency.value = currency
        _userNotification.value = "Moneda cambiada a ${currency.code}"
    }

    // Dish view detail
    fun selectDishDetail(item: MenuItem) {
        _selectedDishDetail.value = item
        viewModelScope.launch {
            repository.registerDishView(item.id)
        }
    }

    fun dismissDishDetail() {
        _selectedDishDetail.value = null
    }

    // Cart and Upsell Logic
    fun addToCart(item: MenuItem) {
        // Check if this item has an automated upselling recommendation
        val suggestedId = item.upsellSuggestedItemId
        val currentItems = allMenuItems.value

        if (suggestedId != null && suggestedId > 0) {
            val suggestedItem = currentItems.find { it.id == suggestedId }
            if (suggestedItem != null && suggestedItem.isAvailable) {
                // Trigger Upsell modal!
                _upsellCandidate.value = Pair(item, suggestedItem)
                return
            }
        }

        // Direct add without upsell modal
        forceAddToCart(item, isUpsell = false)
    }

    fun forceAddToCart(item: MenuItem, isUpsell: Boolean = false) {
        val currentList = _cartItems.value.toMutableList()
        val index = currentList.indexOfFirst { it.item.id == item.id }
        if (index >= 0) {
            val existing = currentList[index]
            currentList[index] = existing.copy(quantity = existing.quantity + 1)
        } else {
            currentList.add(CartItem(item = item, quantity = 1, isUpsellAdded = isUpsell))
        }
        _cartItems.value = currentList
        _userNotification.value = "Añadido: ${item.name}"
    }

    fun acceptUpsell(mainItem: MenuItem, upsellItem: MenuItem) {
        forceAddToCart(mainItem, isUpsell = false)
        // Add upsell item with special discount price if present
        val discountedUpsellItem = if (mainItem.upsellDiscountPrice != null) {
            upsellItem.copy(price = mainItem.upsellDiscountPrice)
        } else {
            upsellItem
        }
        forceAddToCart(discountedUpsellItem, isUpsell = true)
        _upsellCandidate.value = null
        _userNotification.value = "¡Gran elección! Combo especial con ${upsellItem.name} agregado."
    }

    fun declineUpsell(mainItem: MenuItem) {
        forceAddToCart(mainItem, isUpsell = false)
        _upsellCandidate.value = null
    }

    fun dismissUpsellModal() {
        _upsellCandidate.value = null
    }

    fun updateCartQuantity(itemId: Int, delta: Int) {
        val currentList = _cartItems.value.toMutableList()
        val index = currentList.indexOfFirst { it.item.id == itemId }
        if (index >= 0) {
            val existing = currentList[index]
            val newQty = existing.quantity + delta
            if (newQty <= 0) {
                currentList.removeAt(index)
            } else {
                currentList[index] = existing.copy(quantity = newQty)
            }
            _cartItems.value = currentList
        }
    }

    fun clearCart() {
        _cartItems.value = emptyList()
    }

    fun checkoutOrder() {
        val currentCart = _cartItems.value
        if (currentCart.isEmpty()) return

        val tableNum = _selectedTable.value
        val totalAmount = currentCart.sumOf { it.item.price * it.quantity }
        val hasUpsell = currentCart.any { it.isUpsellAdded }
        val orderPairs = currentCart.map { Pair(it.item, it.quantity) }

        viewModelScope.launch {
            repository.submitOrder(
                tableNumber = tableNum,
                items = orderPairs,
                hasUpsell = hasUpsell,
                total = totalAmount
            )
            _cartItems.value = emptyList()
            _userNotification.value = if (_currentLanguage.value == AppLanguage.ENGLISH) {
                "Order sent to kitchen for Table $tableNum! Enjoy your meal."
            } else {
                "¡Pedido enviado a cocina para Mesa $tableNum! Buen provecho."
            }
        }
    }

    // Waiter Call Action
    fun callWaiter(type: String, customNote: String = "") {
        val tableNum = _selectedTable.value
        val lang = _currentLanguage.value

        val title = if (lang == AppLanguage.ENGLISH) {
            when (type) {
                "REQUEST_BILL" -> "Table $tableNum asks for the bill"
                "NEED_ATTENTION" -> "Table $tableNum requests waiter assistance"
                "REQUEST_WATER" -> "Table $tableNum requests extra water or ice"
                else -> "Table $tableNum: $customNote"
            }
        } else {
            when (type) {
                "REQUEST_BILL" -> "Mesa $tableNum pide la cuenta"
                "NEED_ATTENTION" -> "Mesa $tableNum solicita atención de mesero"
                "REQUEST_WATER" -> "Mesa $tableNum solicita agua o hielos extra"
                else -> "Mesa $tableNum: $customNote"
            }
        }

        viewModelScope.launch {
            repository.createWaiterCall(
                tableNumber = tableNum,
                type = type,
                note = title
            )
            val msg = if (lang == AppLanguage.ENGLISH) {
                when (type) {
                    "REQUEST_BILL" -> "Request sent: A waiter will bring the bill to Table $tableNum."
                    else -> "A waiter will attend Table $tableNum in a moment."
                }
            } else {
                when (type) {
                    "REQUEST_BILL" -> "Solicitud enviada: Un mesero traerá la cuenta a la Mesa $tableNum."
                    else -> "Un mesero atenderá la Mesa $tableNum en un instante."
                }
            }
            _userNotification.value = msg
        }
    }

    // Owner / Admin Operations
    fun toggleDishAvailability(id: Int, currentAvailable: Boolean) {
        viewModelScope.launch {
            repository.updateStockAvailability(id, !currentAvailable)
            _userNotification.value = if (currentAvailable) "Plato marcado como AGOTADO" else "Plato disponible en menú"
        }
    }

    fun updateDishPriceAndPromo(id: Int, newPrice: Double, originalPrice: Double?, badgeTag: String?) {
        viewModelScope.launch {
            repository.updatePriceAndPromo(id, newPrice, originalPrice, badgeTag)
            _editingMenuItem.value = null
            _userNotification.value = "Precio y promoción actualizados instantáneamente"
        }
    }

    fun openEditDish(item: MenuItem) {
        _editingMenuItem.value = item
    }

    fun closeEditDish() {
        _editingMenuItem.value = null
    }

    fun openAddDishDialog() {
        _showAddDishDialog.value = true
    }

    fun closeAddDishDialog() {
        _showAddDishDialog.value = false
    }

    fun saveNewDish(item: MenuItem) {
        viewModelScope.launch {
            repository.saveMenuItem(item)
            _showAddDishDialog.value = false
            _userNotification.value = "¡Nuevo platillo agregado al menú!"
        }
    }

    fun markCallAttended(callId: Int) {
        viewModelScope.launch {
            repository.markCallAttended(callId)
            _userNotification.value = "Llamada marcada como atendida."
        }
    }
}

class MenuViewModelFactory(private val repository: MenuRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MenuViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MenuViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
