package com.example.ui

import androidx.compose.runtime.staticCompositionLocalOf

enum class AppLanguage { SPANISH, ENGLISH }

enum class AppCurrency(val symbol: String, val code: String, val rateFromUSD: Double) {
    USD("$", "USD", 1.0),
    MXN("$", "MXN", 17.0),
    EUR("€", "EUR", 0.9)
}

val LocalAppLanguage = staticCompositionLocalOf { AppLanguage.SPANISH }
val LocalAppCurrency = staticCompositionLocalOf { AppCurrency.USD }

fun formatPrice(basePriceUSD: Double, currency: AppCurrency): String {
    val converted = basePriceUSD * currency.rateFromUSD
    return "${currency.symbol}${converted.toInt()} ${currency.code}"
}

fun String.translated(language: AppLanguage): String {
    if (language == AppLanguage.SPANISH) return this
    return when (this) {
        "Todos" -> "All"
        "Entradas" -> "Appetizers"
        "Platos Fuertes" -> "Main Courses"
        "Bebidas" -> "Drinks"
        "Postres" -> "Desserts"
        "Promos" -> "Promos"
        "MENÚ VISUAL" -> "VISUAL MENU"
        "Servicio Interactivo Mesa" -> "Interactive Table Service"
        "Panel Control Dueño" -> "Owner Control Panel"
        "Mesa" -> "Table"
        "Buscar platillo, ingrediente..." -> "Search dish, ingredient..."
        "MÁS VENDIDOS" -> "BEST SELLERS"
        "Sin Gluten" -> "Gluten Free"
        "Vegetariano" -> "Vegetarian"
        "Picante" -> "Spicy"
        "AGOTADO" -> "SOLD OUT"
        "AGOTADO HOY" -> "SOLD OUT TODAY"
        "Agregar" -> "Add"
        "Detalles" -> "Details"
        "Mi Pedido" -> "My Order"
        "Ver Pedido" -> "View Order"
        "Resumen de Pedido" -> "Order Summary"
        "Enviar Pedido a Cocina" -> "Send Order to Kitchen"
        "Configuración" -> "Settings"
        "Idioma" -> "Language"
        "Moneda" -> "Currency"
        "Cerrar" -> "Close"
        "¡COMPLETA TU EXPERIENCIA!" -> "COMPLETE YOUR EXPERIENCE!"
        "OFERTA" -> "OFFER"
        "Si, añadir" -> "Yes, add"
        "No gracias" -> "No thanks"
        "Llamar Mesero" -> "Call Waiter"
        "Cancelar" -> "Cancel"
        "Pedir la Cuenta" -> "Ask for the Bill"
        "Necesito Atención" -> "I need attention"
        "Solicitar Agua / Hielo" -> "Request Water / Ice"
        "Atender" -> "Attend"
        "Stock & Precios" -> "Stock & Prices"
        "Analítica Ventas" -> "Sales Analytics"
        "Meseros" -> "Waiters"
        "Ventas Hoy" -> "Sales Today"
        "Pedidos" -> "Orders"
        "OPORTUNIDAD DE MEJORA EN MENÚ" -> "MENU IMPROVEMENT OPPORTUNITY"
        "COMBINACIÓN UPSELLING TOP" -> "TOP UPSELLING COMBINATION"
        "Platillos Más Vendidos" -> "Top Selling Dishes"
        "Editar Precio & Promoción" -> "Edit Price & Promo"
        "Guardar Cambios Instantáneos" -> "Save Instant Changes"
        "Agregar Nuevo Platillo" -> "Add New Dish"
        "Nombre del Platillo" -> "Dish Name"
        "Descripción corta tentadora" -> "Short tempting description"
        "Precio" -> "Price"
        "Publicar al Menú al Instante" -> "Publish to Menu Instantly"
        "Preferencias & Alérgenos" -> "Preferences & Allergens"
        "Agregar a la Orden" -> "Add to Order"
        "Agotado por hoy" -> "Sold out for today"
        "Ver ingredientes" -> "Details"
        "MÁS VENDIDO" -> "BESTSELLER"
        "Agregar Combo" -> "Add Combo"
        "¡Sí! Agregar Combo con descuento" -> "Yes! Add Combo with discount"
        "No gracias, solo" -> "No thanks, just"
        "¿Deseas acompañar tu %s con %s por solo %s?" -> "Would you like to pair your %s with %s for just %s?"
        else -> this
    }
}
