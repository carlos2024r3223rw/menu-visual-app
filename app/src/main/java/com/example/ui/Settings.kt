package com.example.ui

import androidx.compose.runtime.compositionLocalOf

enum class AppLanguage { SPANISH, ENGLISH }

enum class AppCurrency(val symbol: String, val code: String, val rateFromUSD: Double) {
    USD("$", "USD", 1.0),
    MXN("$", "MXN", 17.0),
    EUR("€", "EUR", 0.9)
}

val LocalAppLanguage = compositionLocalOf { AppLanguage.SPANISH }
val LocalAppCurrency = compositionLocalOf { AppCurrency.USD }

fun formatPrice(basePriceUSD: Double, currency: AppCurrency): String {
    val converted = basePriceUSD * currency.rateFromUSD
    return "${currency.symbol}${converted.toInt()} ${currency.code}"
}

fun String.translated(language: AppLanguage): String {
    if (language == AppLanguage.SPANISH) {
        if (this.startsWith("Table ")) {
            return this.replace("Table ", "Mesa ")
                .replace("asks for the bill", "pide la cuenta")
                .replace("requests waiter assistance", "solicita atención de mesero")
                .replace("requests extra water or ice", "solicita agua o hielos extra")
                .replace("requests napkins and extra water", "solicita servilletas y agua extra")
                .replace("Card payment", "Pago con tarjeta")
        }
        return this
    }

    val directTranslation = when (this) {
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
        "MESA" -> "TABLE"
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
        "Llamar al Mesero" -> "Call Waiter"
        "Selecciona la asistencia que necesitas y tu mesero vendrá de inmediato:" -> "Select the assistance you need and your waiter will come right away:"
        "Pedir la Cuenta" -> "Ask for the Bill"
        "Traer la cuenta a Mesa %d (Efectivo/Tarjeta)" -> "Bring the bill to Table %d (Cash/Card)"
        "Necesito Atención" -> "I Need Attention"
        "Atención general de mesero en mesa" -> "General waiter assistance at table"
        "Solicitar Agua / Hielo" -> "Request Water / Ice"
        "Solicitar jarra de agua o cubos de hielo extra" -> "Request extra water pitcher or ice cubes"
        "Cancelar" -> "Cancel"
        "Atender" -> "Attend"
        "Stock & Precios" -> "Stock & Prices"
        "Analítica Ventas" -> "Sales Analytics"
        "Meseros" -> "Waiters"
        "Control en Tiempo Real: Desactiva platillos agotados en un toque para ocultarlos o marcar 'Agotado' al instante en las tablets." -> "Real-Time Control: Disable sold-out dishes in one tap to hide or mark them 'Sold Out' instantly on tablets."
        "Ventas Hoy" -> "Sales Today"
        "Pedidos" -> "Orders"
        "órdenes" -> "orders"
        "OPORTUNIDAD DE MEJORA EN MENÚ" -> "MENU IMPROVEMENT OPPORTUNITY"
        "Visto %d veces en la tablet pero solo pedido %d veces." -> "Viewed %d times on tablet but only ordered %d times."
        "Recomendación del Sistema: El platillo llama mucho la atención. Prueba bajar su precio $20 o mejorar la foto/descripción para aumentar conversión." -> "System Recommendation: Dish attracts a lot of attention. Try lowering its price by $20 or improving the photo/description to boost conversions."
        "COMBINACIÓN UPSELLING TOP" -> "TOP UPSELLING COMBINATION"
        "Hamburguesa Trufa + Papas Trufadas & Cerveza" -> "Truffle Burger + Truffled Fries & Beer"
        "El 42% de los clientes aceptan la sugerencia automática al agregar la hamburguesa." -> "42% of customers accept the automatic suggestion when adding the burger."
        "Platillos Más Vendidos" -> "Top Selling Dishes"
        "Categoría:" -> "Category:"
        "pedidos" -> "orders"
        "¡Todas las mesas están atendidas!" -> "All tables are attended!"
        "No hay solicitudes pendientes de meseros en este momento." -> "No pending waiter requests at this moment."
        "PIDE LA CUENTA" -> "ASK FOR BILL"
        "ATENCIÓN MESERO" -> "WAITER ATTENTION"
        "Editar Precio & Promoción" -> "Edit Price & Promo"
        "Guardar Cambios Instantáneos" -> "Save Instant Changes"
        "Agregar Nuevo Platillo" -> "Add New Dish"
        "Nombre del Platillo" -> "Dish Name"
        "Categoría (Entradas, Fuertes, Bebidas, Postres)" -> "Category (Appetizers, Mains, Desserts, Drinks)"
        "Descripción corta tentadora" -> "Short tempting description"
        "Precio" -> "Price"
        "Precio Actual (%s)" -> "Current Price (%s)"
        "Precio Anterior / Tachado (%s)" -> "Previous / Strikethrough Price (%s)"
        "Etiqueta Promocional (p.ej. PROMO, 2X1)" -> "Promotional Tag (e.g. PROMO, 2x1)"
        "Publicar al Menú al Instante" -> "Publish to Menu Instantly"
        "Preferencias & Alérgenos" -> "Preferences & Allergens"
        "Agregar a la Orden" -> "Add to Order"
        "Agotado por hoy" -> "Sold out for today"
        "Ver ingredientes" -> "Details"
        "MÁS VENDIDO" -> "BESTSELLER"
        "RECOMENDADO" -> "RECOMMENDED"
        "MÁS PEDIDO" -> "MOST ORDERED"
        "ESPECIALIDAD" -> "SPECIALTY"
        "FAVORITO" -> "FAVORITE"
        "CHEF CHOICE" -> "CHEF'S CHOICE"
        "HEALTHY" -> "HEALTHY"
        "PROMO" -> "PROMO"
        "NUEVO" -> "NEW"
        "Agregar Combo" -> "Add Combo"
        "¡Sí! Agregar Combo con descuento" -> "Yes! Add Combo with discount"
        "No gracias, solo" -> "No thanks, just"
        "¿Deseas acompañar tu %s con %s por solo %s?" -> "Would you like to pair your %s with %s for just %s?"
        "No se encontraron platillos con esos filtros." -> "No dishes found matching those filters."
        "Prueba cambiando de categoría o limpiando la búsqueda." -> "Try changing category or clearing search."
        "platillos" -> "dishes"
        "c/u" -> "each"
        "Veggie" -> "Veggie"
        "¡Tienes 1 solicitud pendiente de mesa!" -> "You have 1 pending table request!"
        "¡Tienes %d solicitudes pendientes de mesas!" -> "You have %d pending table requests!"
        "Plato marcado como AGOTADO" -> "Dish marked as SOLD OUT"
        "Plato disponible en menú" -> "Dish available in menu"
        "Precio y promoción actualizados instantáneamente" -> "Price and promotion updated instantly"
        "¡Nuevo platillo agregado al menú!" -> "New dish added to menu!"
        "Llamada marcada como atendida." -> "Call marked as attended."

        // Dishes Translation
        "Hamburguesa Trufa Supreme" -> "Truffle Supreme Burger"
        "Carne 100% Black Angus 200g, queso cheddar añejo, mermelada de tocino, alioli de trufa negra en pan brioche artesanal." -> "100% Black Angus beef 200g, aged cheddar, bacon jam, black truffle aioli on artisanal brioche bun."
        "Papas Francesas Trufadas & Parmesano" -> "Truffled French Fries & Parmesan"
        "Papas corte fino crujientes con aceite de trufa blanca, queso parmesano Reggiano rallado y perejil fresco." -> "Crispy thin-cut fries with white truffle oil, grated Reggiano parmesan cheese, and fresh parsley."
        "Salmón Noruego a la Parrilla" -> "Grilled Norwegian Salmon"
        "Filete de salmón de captura sustentable en costra de hierbas finas, servido sobre cama de espárragos y puré de camote." -> "Sustainably caught salmon fillet in fine herb crust, served over a bed of asparagus and sweet potato puree."
        "Tacos Ribeye al Carbón (3 pzs)" -> "Charcoal Ribeye Tacos (3 pcs)"
        "Slices de Ribeye Prime macerado en chiles secos, montados en tortilla de maíz azul hecha a mano con guacamole y cebolla asada." -> "Slices of Prime Ribeye marinated in dried chiles, served on handmade blue corn tortilla with guacamole and grilled onion."
        "Guacamole Rústico con Totopos" -> "Rustic Guacamole with Chips"
        "Aguacate Hass martajado al momento con jitomate, cilantro, chile serrano, queso cotija y totopos crujientes de maíz." -> "Freshly mashed Hass avocado with tomato, cilantro, serrano pepper, cotija cheese, and crispy corn tortilla chips."
        "Margarita Artesanal Frutos Rojos" -> "Artisanal Red Berry Margarita"
        "Tequila reposado 100% de agave, infusionado con frutos rojos frescos, licor de naranja y un toque de escarchado de sal de gusano." -> "100% agave reposado tequila, infused with fresh red berries, orange liqueur, and a touch of worm salt rim."
        "Cerveza IPA Artisan Draught" -> "Artisan IPA Draught Beer"
        "Cerveza artesanal de barril estilo India Pale Ale con notas cítricas, amargor balanceado y aroma a lúpulo fresco (500ml)." -> "Draft India Pale Ale craft beer with citrus notes, balanced bitterness, and fresh hop aroma (500ml)."
        "Volcán Melted Chocolate & Vanilla" -> "Melted Chocolate & Vanilla Volcano"
        "Pastel soufflé de chocolate belga con centro líquido tibio, acompañado de helado artesanal de vainilla de Papantla y frutos del bosque." -> "Belgian chocolate soufflé cake with a warm liquid center, served with artisanal Papantla vanilla ice cream and berries."
        "Carajillo Shake Shake" -> "Shake Shake Carajillo"
        "Licor 43 batido en shaker con espresso recién extraído y hielo cristalino. El digestivo clásico de la casa." -> "Licor 43 shaken with freshly pulled espresso and crystalline ice. The classic house digestif."
        "Bowl Plant-Based Quinoa & Avocado" -> "Plant-Based Quinoa & Avocado Bowl"
        "Quinoa orgánica, aguacate hass, garbanzos sazonados, jitomates cherry, vinagreta de limón y aderezo cremoso de tahini." -> "Organic quinoa, Hass avocado, seasoned chickpeas, cherry tomatoes, lemon vinaigrette, and creamy tahini dressing."
        else -> this
    }

    if (directTranslation != this) return directTranslation

    if (this.startsWith("Mesa ")) {
        return this.replace("Mesa ", "Table ")
            .replace("pide la cuenta", "asks for the bill")
            .replace("solicita atención de mesero", "requests waiter assistance")
            .replace("solicita agua o hielos extra", "requests extra water or ice")
            .replace("solicita servilletas y agua extra", "requests napkins and extra water")
            .replace("Pago con tarjeta", "Card payment")
    }

    return this
}
