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
    val gradientEnd: Color,
    val clubMark: String? = null
)

object Themes {
    val Zenit = BrowserTheme(
        id = "zenit",
        name = "Зенит",
        description = "Сине-бело-голубые • Санкт-Петербург",
        primary = Color(0xFF0073CE),
        secondary = Color(0xFF19BDF2),
        background = Color(0xFFEAF8FF),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF0A1F33),
        onSurface = Color(0xFF0A1F33),
        accent = Color(0xFF00B8FF),
        isDark = false,
        gradientStart = Color(0xFF006CC5),
        gradientEnd = Color(0xFF16BDF0),
        clubMark = "З"
    )

    val CSKA = BrowserTheme(
        id = "cska",
        name = "ЦСКА",
        description = "Красно-синие • Москва",
        primary = Color(0xFFE21D2B),
        secondary = Color(0xFF0647A8),
        background = Color(0xFFF2F6FF),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF1A0A0A),
        onSurface = Color(0xFF1A0A0A),
        accent = Color(0xFF0647A8),
        isDark = false,
        gradientStart = Color(0xFFE21D2B),
        gradientEnd = Color(0xFF0647A8),
        clubMark = "Ц"
    )

    val RealMadrid = BrowserTheme(
        id = "realmadrid",
        name = "Реал Мадрид",
        description = "Королевский синий и золото • Мадрид",
        primary = Color(0xFF123A8C),
        secondary = Color(0xFFF1C644),
        background = Color(0xFFF2F6FF),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF102044),
        onSurface = Color(0xFF102044),
        accent = Color(0xFFE0AB18),
        isDark = false,
        gradientStart = Color(0xFF123A8C),
        gradientEnd = Color(0xFFF1C644),
        clubMark = "RM"
    )

    val Spartak = BrowserTheme(
        id = "spartak",
        name = "Спартак",
        description = "Ярко-красный • Москва",
        primary = Color(0xFFE30613),
        secondary = Color(0xFF8B0000),
        background = Color(0xFFFFF0F0),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF330000),
        onSurface = Color(0xFF330000),
        accent = Color(0xFFFF4B55),
        isDark = false,
        gradientStart = Color(0xFFF20D24),
        gradientEnd = Color(0xFF980018),
        clubMark = "С"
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
        accent = Color(0xFFF2C300),
        isDark = false,
        gradientStart = Color(0xFFA50044),
        gradientEnd = Color(0xFF004D98),
        clubMark = "B"
    )

    val ManCity = BrowserTheme(
        id = "mancity",
        name = "Ман Сити",
        description = "Небесно-голубые • Манчестер",
        primary = Color(0xFF1689C9),
        secondary = Color(0xFF9ED8F5),
        background = Color(0xFFF0F8FF),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF0A1A2E),
        onSurface = Color(0xFF0A1A2E),
        accent = Color(0xFF1689C9),
        isDark = false,
        gradientStart = Color(0xFF39A9E8),
        gradientEnd = Color(0xFF1376B5),
        clubMark = "MC"
    )

    val Liverpool = BrowserTheme(
        id = "liverpool",
        name = "Ливерпуль",
        description = "Красный и золотой • Ливерпуль",
        primary = Color(0xFFC8102E),
        secondary = Color(0xFFF2D45C),
        background = Color(0xFFFFF5F5),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF2A0000),
        onSurface = Color(0xFF2A0000),
        accent = Color(0xFFF2D45C),
        isDark = false,
        gradientStart = Color(0xFFD71936),
        gradientEnd = Color(0xFFA30D24),
        clubMark = "L"
    )

    val Dynamo = BrowserTheme(
        id = "dynamo",
        name = "Динамо",
        description = "Глубокий синий • Москва",
        primary = Color(0xFF0057B7),
        secondary = Color(0xFFFFFFFF),
        background = Color(0xFFF0F7FF),
        surface = Color(0xFFFFFFFF),
        onPrimary = Color.White,
        onBackground = Color(0xFF001A33),
        onSurface = Color(0xFF001A33),
        accent = Color(0xFF0057B7),
        isDark = false,
        gradientStart = Color(0xFF0570D5),
        gradientEnd = Color(0xFF003B83),
        clubMark = "Д"
    )

    val Loko = BrowserTheme(
        id = "loko",
        name = "Локомотив",
        description = "Красно-зелёные • Москва",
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
        gradientEnd = Color(0xFF00833E),
        clubMark = "Л"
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
