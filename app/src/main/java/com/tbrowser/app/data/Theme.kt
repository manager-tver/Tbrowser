package com.tbrowser.app.data

import androidx.compose.ui.graphics.Color

data class BrowserTheme(
    val id: String,
    val name: String,
    val description: String,
    val primary: Color,
    val secondary: Color,
    val background: Color,
    val surface: Color,
    val onPrimary: Color,
    val onBackground: Color,
    val onSurface: Color,
    val accent: Color,
    val isDark: Boolean,
    val gradientStart: Color,
    val gradientEnd: Color
)

object Themes {
    val Zenit = BrowserTheme(
        id = "zenit",
        name = "Зенит",
        description = "Сине-бело-голубой • Санкт-Петербург",
        primary = Color(0xFF0072CE),
        secondary = Color(0xFF00A0E3),
        background = Color(0xFFF0F7FF),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF0A1F33),
        onSurface = Color(0xFF0A1F33),
        accent = Color(0xFF00C2FF),
        isDark = false,
        gradientStart = Color(0xFF0072CE),
        gradientEnd = Color(0xFF00A0E3)
    )

    val CSKA = BrowserTheme(
        id = "cska",
        name = "ЦСКА",
        description = "Красно-синий • Москва",
        primary = Color(0xFFED1C24),
        secondary = Color(0xFF0033A0),
        background = Color(0xFFFFF5F5),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF1A0A0A),
        onSurface = Color(0xFF1A0A0A),
        accent = Color(0xFF0033A0),
        isDark = false,
        gradientStart = Color(0xFFED1C24),
        gradientEnd = Color(0xFF0033A0)
    )

    val RealMadrid = BrowserTheme(
        id = "realmadrid",
        name = "Реал Мадрид",
        description = "Белый и золотой • Мадрид",
        primary = Color(0xFF1A1A1A),
        secondary = Color(0xFFC9A227),
        background = Color(0xFFF9F7F0),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF1A1A1A),
        onSurface = Color(0xFF1A1A1A),
        accent = Color(0xFFC9A227),
        isDark = false,
        gradientStart = Color(0xFF1A1A1A),
        gradientEnd = Color(0xFFC9A227)
    )

    val Spartak = BrowserTheme(
        id = "spartak",
        name = "Спартак",
        description = "Красный • Москва",
        primary = Color(0xFFE30613),
        secondary = Color(0xFF8B0000),
        background = Color(0xFFFFF0F0),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF330000),
        onSurface = Color(0xFF330000),
        accent = Color(0xFFFF3B30),
        isDark = false,
        gradientStart = Color(0xFFE30613),
        gradientEnd = Color(0xFF8B0000)
    )

    val Barcelona = BrowserTheme(
        id = "barcelona",
        name = "Барселона",
        description = "Сине-гранатовый • Барселона",
        primary = Color(0xFFA50044),
        secondary = Color(0xFF004D98),
        background = Color(0xFFF5F0FF),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF1A0033),
        onSurface = Color(0xFF1A0033),
        accent = Color(0xFFEDBB00),
        isDark = false,
        gradientStart = Color(0xFFA50044),
        gradientEnd = Color(0xFF004D98)
    )

    val ManCity = BrowserTheme(
        id = "mancity",
        name = "Ман Сити",
        description = "Небесно-голубой • Манчестер",
        primary = Color(0xFF6CABDD),
        secondary = Color(0xFF1C2C5B),
        background = Color(0xFFF0F8FF),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF0A1A2E),
        onSurface = Color(0xFF0A1A2E),
        accent = Color(0xFF6CABDD),
        isDark = false,
        gradientStart = Color(0xFF6CABDD),
        gradientEnd = Color(0xFF1C2C5B)
    )

    val Liverpool = BrowserTheme(
        id = "liverpool",
        name = "Ливерпуль",
        description = "Красный • Ливерпуль",
        primary = Color(0xFFC8102E),
        secondary = Color(0xFF00B2A9),
        background = Color(0xFFFFF5F5),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF2A0000),
        onSurface = Color(0xFF2A0000),
        accent = Color(0xFF00B2A9),
        isDark = false,
        gradientStart = Color(0xFFC8102E),
        gradientEnd = Color(0xFF8B0000)
    )

    val Dynamo = BrowserTheme(
        id = "dynamo",
        name = "Динамо",
        description = "Синий • Москва",
        primary = Color(0xFF0057B7),
        secondary = Color(0xFFFFFFFF),
        background = Color(0xFFF0F7FF),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF001A33),
        onSurface = Color(0xFF001A33),
        accent = Color(0xFF0057B7),
        isDark = false,
        gradientStart = Color(0xFF0057B7),
        gradientEnd = Color(0xFF003366)
    )

    val Loko = BrowserTheme(
        id = "loko",
        name = "Локомотив",
        description = "Красно-зелёный • Москва",
        primary = Color(0xFFE30613),
        secondary = Color(0xFF007A33),
        background = Color(0xFFF5FFF5),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF1A1A1A),
        onSurface = Color(0xFF1A1A1A),
        accent = Color(0xFF007A33),
        isDark = false,
        gradientStart = Color(0xFFE30613),
        gradientEnd = Color(0xFF007A33)
    )

    val Dark = BrowserTheme(
        id = "dark",
        name = "Тёмная",
        description = "Ночная тема",
        primary = Color(0xFF0072CE),
        secondary = Color(0xFF00A0E3),
        background = Color(0xFF121212),
        surface = Color(0xFF1E1E1E),
        onPrimary = Color.White,
        onBackground = Color(0xFFE0E0E0),
        onSurface = Color(0xFFE0E0E0),
        accent = Color(0xFF00C2FF),
        isDark = true,
        gradientStart = Color(0xFF0072CE),
        gradientEnd = Color(0xFF00A0E3)
    )

    val Light = BrowserTheme(
        id = "light",
        name = "Светлая",
        description = "Классическая светлая",
        primary = Color(0xFF6200EE),
        secondary = Color(0xFF03DAC6),
        background = Color(0xFFFFFFFF),
        surface = Color(0xFFF5F5F5),
        onPrimary = Color.White,
        onBackground = Color(0xFF1C1B1F),
        onSurface = Color(0xFF1C1B1F),
        accent = Color(0xFF6200EE),
        isDark = false,
        gradientStart = Color(0xFF6200EE),
        gradientEnd = Color(0xFF03DAC6)
    )

    val Sunset = BrowserTheme(
        id = "sunset",
        name = "Закат",
        description = "Тёплый оранжевый",
        primary = Color(0xFFFF6B35),
        secondary = Color(0xFFF7931E),
        background = Color(0xFFFFF8F0),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF331A00),
        onSurface = Color(0xFF331A00),
        accent = Color(0xFFFF6B35),
        isDark = false,
        gradientStart = Color(0xFFFF6B35),
        gradientEnd = Color(0xFFF7931E)
    )

    val Ocean = BrowserTheme(
        id = "ocean",
        name = "Океан",
        description = "Глубокий синий",
        primary = Color(0xFF0066CC),
        secondary = Color(0xFF00CC99),
        background = Color(0xFFF0FFFF),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF001A33),
        onSurface = Color(0xFF001A33),
        accent = Color(0xFF00CC99),
        isDark = false,
        gradientStart = Color(0xFF0066CC),
        gradientEnd = Color(0xFF00CC99)
    )

    val all = listOf(Zenit, CSKA, RealMadrid, Spartak, Barcelona, ManCity, Liverpool, Dynamo, Loko, Dark, Light, Sunset, Ocean)

    fun getById(id: String): BrowserTheme = all.find { it.id == id } ?: Zenit
}
