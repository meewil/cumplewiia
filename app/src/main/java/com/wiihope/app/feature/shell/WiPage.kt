package com.cumplewii.app.feature.shell

enum class WiPage(val label: String, val navIndex: Int? = null) {
    Oracion("Inicio", 0),
    Biblia("Cumples", 1),
    Citas("Meses", 2),
    Musica("Musica", 3),
    Blog("Blog"),
    Ajustes("Ajustes", 4),
    Dashboard("Dashboard"),
    Descubre("Descubre"),
    OraPorMi("Ora por mi"),
    ChatWil("ChatWil"),
    Beneficios("Beneficios"),
    Precios("Precios"),
    Acerca("Acerca"),
    Terminos("Terminos"),
    Privacidad("Privacidad"),
    Feedback("Feedback"),
    Contacto("Contacto"),
    Mensajes("Mensajes"),
    Notificaciones("Notificaciones"),
    Racha("Racha"),
    Notas("Notas"),
    Planificar("Planificar"),
    NuevoPost("Nuevo Post"),
    Admin("Admin"),
    Usuarios("Usuarios"),
    Gestor("Gestor");

    val isMain: Boolean get() = navIndex != null

    companion object {
        val mainPages = listOf(Oracion, Biblia, Citas, Musica, Ajustes)

        fun fromLaunchScreen(value: String?): WiPage? = when (value) {
            "home" -> Oracion
            "inicio" -> Oracion
            "cumples" -> Biblia
            "meses" -> Citas
            "music", "player" -> Musica
            "settings" -> Ajustes
            "blog" -> Blog
            "messages" -> Mensajes
            "beneficios" -> Beneficios
            "precios" -> Precios
            "notifications" -> Notificaciones
            "dashboard" -> Dashboard
            else -> null
        }
    }
}
