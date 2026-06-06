package com.cumplewii.app.feature.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cumplewii.app.feature.player.CumpleWiiViewModel
import com.cumplewii.app.feature.shell.MainShell
import com.cumplewii.app.ui.theme.CieloThemeColors
import com.cumplewii.app.ui.theme.CumpleWiiTheme
import com.cumplewii.app.ui.theme.DulceThemeColors
import com.cumplewii.app.ui.theme.FuturoThemeColors
import com.cumplewii.app.ui.theme.MoraThemeColors
import com.cumplewii.app.ui.theme.OroThemeColors
import com.cumplewii.app.ui.theme.PazThemeColors
import com.cumplewii.app.ui.theme.premiumBackground

@Composable
fun CumpleWiiRoot(viewModel: CumpleWiiViewModel, launchScreen: String?, onGoogleClick: () -> Unit) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val playback by viewModel.playbackState.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }

    LaunchedEffect(state.message, state.error) {
        val message = state.error ?: state.message
        if (message != null) {
            snackbar.showSnackbar(message)
            viewModel.consumeMessages()
        }
    }

    val themeColors = when (state.activeTheme) {
        "Cielo" -> CieloThemeColors
        "Dulce" -> DulceThemeColors
        "Paz" -> PazThemeColors
        "Oro" -> OroThemeColors
        "Mora" -> MoraThemeColors
        "Futuro" -> FuturoThemeColors
        else -> OroThemeColors
    }

    CumpleWiiTheme(themeColors = themeColors) {
        val view = LocalView.current
        SideEffect {
            val window = (view.context as? android.app.Activity)?.window
            window?.statusBarColor = themeColors.bgSoft.toArgb()
            window?.navigationBarColor = themeColors.cream.toArgb()
        }
        Box(Modifier.fillMaxSize().premiumBackground()) {
            when {
                state.booting -> SplashScreen()
                !state.isLoggedIn -> AuthShell(
                    state = state,
                    onLogin = viewModel::login,
                    onRegister = viewModel::register,
                    onRecover = viewModel::recover,
                    onGoogleClick = onGoogleClick,
                    onCompleteGoogle = viewModel::completeGoogleRegistration,
                )
                else -> MainShell(
                    state = state,
                    playback = playback,
                    launchScreen = launchScreen,
                    viewModel = viewModel,
                    snackbar = snackbar,
                )
            }
            SnackbarHost(hostState = snackbar, modifier = Modifier.align(Alignment.BottomCenter))
        }
    }
}
