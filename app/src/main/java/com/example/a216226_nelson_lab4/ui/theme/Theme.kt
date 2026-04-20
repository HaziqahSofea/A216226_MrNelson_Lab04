package com.example.a216226_nelson_lab4.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary              = Green40,
    onPrimary            = Color.White,
    primaryContainer     = Green90,
    onPrimaryContainer   = Green10,
    secondary            = Teal40,
    onSecondary          = Color.White,
    secondaryContainer   = Teal90,
    onSecondaryContainer = DarkGreen10,
    background           = LightGreen,
    onBackground         = Neutral10,
    surface              = Neutral99,
    onSurface            = Neutral10,
    surfaceVariant       = NeutralVariant90,
    onSurfaceVariant     = NeutralVariant30,
    outline              = NeutralVariant50,
    error                = Error40,
    onError              = Color.White,
    errorContainer       = Error90,
    onErrorContainer     = Error10,

)

private val DarkColorScheme = darkColorScheme(
    primary              = Green80,
    onPrimary            = Green20,
    primaryContainer     = Green30,
    onPrimaryContainer   = Green90,
    secondary            = Teal80,
    onSecondary          = DarkGreen20,
    secondaryContainer   = DarkGreen30,
    onSecondaryContainer = Teal90,
    background           = Neutral10,
    onBackground         = Neutral90,
    surface              = Neutral10,
    onSurface            = Neutral90,
    surfaceVariant       = NeutralVariant30,
    onSurfaceVariant     = NeutralVariant80,
    outline              = NeutralVariant60,
    error                = Error80,
    onError              = Error10,
    errorContainer       = Error40,
    onErrorContainer     = Error90,
)

@Composable
fun BiodiversityTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else      -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = Typography,
        content     = content
    )
}