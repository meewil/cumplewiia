package com.cumplewii.app.feature.shell

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.platform.LocalContext
import com.cumplewii.app.core.audio.PlaybackState
import com.cumplewii.app.core.streak.StreakState
import com.cumplewii.app.core.streak.StreakStore
import com.cumplewii.app.feature.player.CumpleWiiUiState
import com.cumplewii.app.feature.player.CumpleWiiViewModel
import com.cumplewii.app.ui.theme.premiumBackground
import kotlinx.coroutines.launch

@Composable
internal fun MainShell(
    state: CumpleWiiUiState,
    playback: PlaybackState,
    launchScreen: String?,
    viewModel: CumpleWiiViewModel,
    snackbar: SnackbarHostState,
) {
    val context = LocalContext.current
    val cumpleWiiPages = remember { listOf(WiPage.Precios, WiPage.Beneficios, WiPage.Blog, WiPage.Descubre, WiPage.Mensajes) }
    val acercaPages = remember { listOf(WiPage.Acerca, WiPage.Terminos, WiPage.Privacidad, WiPage.Contacto, WiPage.Feedback) }
    val pagerState = rememberPagerState(pageCount = { WiPage.mainPages.size })
    val cumpleWiiPagerState = rememberPagerState(pageCount = { cumpleWiiPages.size })
    val acercaPagerState = rememberPagerState(pageCount = { acercaPages.size })
    val scope = rememberCoroutineScope()
    var currentPage by remember { mutableStateOf(WiPage.Oracion) }
    var lastMainPage by remember { mutableStateOf(WiPage.Oracion) }
    var menuOpen by remember { mutableStateOf(false) }
    var blogPostOpen by remember { mutableStateOf(false) }
    var blogBackSignal by remember { mutableStateOf(0) }
    var ajustesSubPageOpen by remember { mutableStateOf(false) }
    var ajustesBackSignal by remember { mutableStateOf(0) }
    var pageBackStack by remember { mutableStateOf<List<WiPage>>(emptyList()) }
    var streak by remember { mutableStateOf(StreakState()) }

    fun openPage(page: WiPage, addToHistory: Boolean = true) {
        if (page == currentPage) return
        if (addToHistory && !page.isMain) {
            pageBackStack = (pageBackStack + currentPage).takeLast(8)
        }
        if (page.isMain) {
            pageBackStack = emptyList()
        }
        currentPage = page
        if (page.isMain) {
            lastMainPage = page
            page.navIndex?.let { index ->
                scope.launch { pagerState.animateScrollToPage(index) }
            }
        } else if (page in cumpleWiiPages) {
            scope.launch { cumpleWiiPagerState.animateScrollToPage(cumpleWiiPages.indexOf(page)) }
        } else if (page in acercaPages) {
            scope.launch { acercaPagerState.animateScrollToPage(acercaPages.indexOf(page)) }
        }
    }

    fun goBack() {
        when {
            currentPage == WiPage.Blog && blogPostOpen -> blogBackSignal++
            currentPage == WiPage.Ajustes && ajustesSubPageOpen -> ajustesBackSignal++
            pageBackStack.isNotEmpty() -> {
                val previous = pageBackStack.last()
                pageBackStack = pageBackStack.dropLast(1)
                openPage(previous, addToHistory = false)
            }
            !currentPage.isMain -> openPage(lastMainPage, addToHistory = false)
        }
    }

    val canGoBack = (currentPage == WiPage.Blog && blogPostOpen) ||
        (currentPage == WiPage.Ajustes && ajustesSubPageOpen) ||
        !currentPage.isMain
    val isSectionPagerPage = currentPage in cumpleWiiPages || currentPage in acercaPages
    val showHeaderBack = (currentPage == WiPage.Blog && blogPostOpen) ||
        (currentPage == WiPage.Ajustes && ajustesSubPageOpen) ||
        (canGoBack && !isSectionPagerPage)

    LaunchedEffect(launchScreen) {
        WiPage.fromLaunchScreen(launchScreen)?.let { openPage(it, addToHistory = false) }
    }

    LaunchedEffect(Unit) {
        streak = StreakStore.touch(context)
    }

    LaunchedEffect(currentPage) {
        if (currentPage != WiPage.Blog) blogPostOpen = false
        if (currentPage != WiPage.Ajustes) ajustesSubPageOpen = false
    }

    LaunchedEffect(pagerState.currentPage) {
        if (currentPage.isMain) {
            val page = WiPage.mainPages[pagerState.currentPage]
            currentPage = page
            lastMainPage = page
            pageBackStack = emptyList()
        }
    }

    LaunchedEffect(cumpleWiiPagerState.currentPage) {
        if (currentPage in cumpleWiiPages) {
            currentPage = cumpleWiiPages[cumpleWiiPagerState.currentPage]
        }
    }

    LaunchedEffect(acercaPagerState.currentPage) {
        if (currentPage in acercaPages) {
            currentPage = acercaPages[acercaPagerState.currentPage]
        }
    }

    BackHandler(enabled = canGoBack) { goBack() }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            Header(
                profile = state.profile,
                onHome = { openPage(WiPage.Oracion) },
                onStreak = { openPage(WiPage.Racha) },
                onNotifications = { openPage(WiPage.Notificaciones) },
                onMenu = { menuOpen = true },
                streakCount = streak.current,
                streakActive = streak.activeToday,
                showBack = showHeaderBack,
                onBack = ::goBack,
            )
        },
        floatingActionButton = {
        },
        bottomBar = {
            Column {
                if (currentPage != WiPage.Oracion) {
                    MiniPlayer(
                        state = playback,
                        onOpen = { source ->
                            when (source) {
                                com.cumplewii.app.core.model.TrackSource.Prayer -> openPage(WiPage.Oracion)
                                com.cumplewii.app.core.model.TrackSource.Bible -> openPage(WiPage.Musica)
                                com.cumplewii.app.core.model.TrackSource.Music -> openPage(WiPage.Musica)
                            }
                        },
                        onToggle = viewModel::togglePlayback,
                        onPrevious = viewModel::previous,
                        onNext = viewModel::next,
                        onLoop = viewModel::toggleLoopOne,
                        onSeek = viewModel::seekTo,
                    )
                }
                NavMain(lastMainPage) { page -> openPage(page, addToHistory = false) }
            }
        },
    ) { padding ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .premiumBackground()
                .then(
                    if (currentPage == WiPage.Ajustes && !menuOpen) {
                        Modifier.pointerInput(Unit) {
                            awaitEachGesture {
                                val down = awaitFirstDown(pass = PointerEventPass.Initial)
                                var totalX = 0f
                                var totalY = 0f
                                do {
                                    val event = awaitPointerEvent(PointerEventPass.Initial)
                                    val change = event.changes.firstOrNull { it.id == down.id }
                                    if (change != null) {
                                        val delta = change.positionChange()
                                        totalX += delta.x
                                        totalY += delta.y
                                    }
                                } while (event.changes.any { it.pressed })

                                if (totalX < -150f && kotlin.math.abs(totalX) > kotlin.math.abs(totalY) * 1.4f) {
                                    menuOpen = true
                                }
                            }
                        }
                    } else {
                        Modifier
                    },
                ),
        ) {
            if (currentPage.isMain) {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize(),
                    userScrollEnabled = !(currentPage == WiPage.Blog && blogPostOpen),
                ) { index ->
                    WiMain(
                        WiPage.mainPages[index],
                        state,
                        playback,
                        viewModel,
                        blogBackSignal = blogBackSignal,
                        onBlogPostOpenChange = { blogPostOpen = it },
                        ajustesBackSignal = ajustesBackSignal,
                        onAjustesSubPageOpenChange = { ajustesSubPageOpen = it },
                        streak = streak,
                        onNavigate = { page -> openPage(page) },
                    )
                }
            } else if (currentPage in cumpleWiiPages) {
                HorizontalPager(
                    state = cumpleWiiPagerState,
                    modifier = Modifier.fillMaxSize(),
                    userScrollEnabled = !(currentPage == WiPage.Blog && blogPostOpen),
                ) { index ->
                    WiMain(
                        cumpleWiiPages[index],
                        state,
                        playback,
                        viewModel,
                        blogBackSignal = blogBackSignal,
                        onBlogPostOpenChange = { blogPostOpen = it },
                        ajustesBackSignal = ajustesBackSignal,
                        onAjustesSubPageOpenChange = { ajustesSubPageOpen = it },
                        streak = streak,
                        onNavigate = { page -> openPage(page) },
                    )
                }
            } else if (currentPage in acercaPages) {
                HorizontalPager(
                    state = acercaPagerState,
                    modifier = Modifier.fillMaxSize(),
                ) { index ->
                    WiMain(
                        acercaPages[index],
                        state,
                        playback,
                        viewModel,
                        blogBackSignal = blogBackSignal,
                        onBlogPostOpenChange = { blogPostOpen = it },
                        ajustesBackSignal = ajustesBackSignal,
                        onAjustesSubPageOpenChange = { ajustesSubPageOpen = it },
                        streak = streak,
                        onNavigate = { page -> openPage(page) },
                    )
                }
            } else {
                WiMain(
                    currentPage,
                    state,
                    playback,
                    viewModel,
                    blogBackSignal = blogBackSignal,
                    onBlogPostOpenChange = { blogPostOpen = it },
                    ajustesBackSignal = ajustesBackSignal,
                    onAjustesSubPageOpenChange = { ajustesSubPageOpen = it },
                    streak = streak,
                    onNavigate = { page -> openPage(page) },
                )
            }
        }
    }

    MenuRight(
        open = menuOpen,
        profile = state.profile,
        role = state.profile?.rol.orEmpty(),
        onClose = { menuOpen = false },
        onNavigate = { page ->
            menuOpen = false
            openPage(page)
        },
        onLogout = {
            menuOpen = false
            viewModel.logout()
        },
    )
}
