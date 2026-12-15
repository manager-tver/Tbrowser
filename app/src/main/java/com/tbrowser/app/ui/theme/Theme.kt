package com.tbrowser.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import com.tbrowser.app.data.BrowserTheme

@Composable
fun TBrowserTheme(
    browserTheme: BrowserTheme,
    content: @Composable () -> Unit
) {
    val colorScheme = if (browserTheme.isDark) {
        darkColorScheme(
            primary = browserTheme.primary,
            secondary = browserTheme.secondary,
            background = browserTheme.background,
            surface = browserTheme.surface,
            onPrimary = browserTheme.onPrimary,
            onBackground = browserTheme.onBackground,
            onSurface = browserTheme.onSurface
        )
    } else {
        lightColorScheme(
            primary = browserTheme.primary,
            secondary = browserTheme.secondary,
            background = browserTheme.background,
            surface = browserTheme.surface,
            onPrimary = browserTheme.onPrimary,
            onBackground = browserTheme.onBackground,
            onSurface = browserTheme.onSurface
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
