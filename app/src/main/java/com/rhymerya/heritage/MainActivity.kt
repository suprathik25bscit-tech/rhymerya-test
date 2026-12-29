package com.rhymerya.heritage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.rhymerya.heritage.audio.RhymeAudioPlayer
import com.rhymerya.heritage.data.local.RhymeryaDatabase
import com.rhymerya.heritage.data.local.entity.FavoriteEntity
import com.rhymerya.heritage.data.local.entity.HistoryEntity
import com.rhymerya.heritage.data.local.entity.QuizProgressEntity
import com.rhymerya.heritage.data.local.entity.UserSettingsEntity
import com.rhymerya.heritage.data.repository.RhymeRepository
import com.rhymerya.heritage.ui.screens.AuthScreen
import com.rhymerya.heritage.ui.screens.CategoriesScreen
import com.rhymerya.heritage.ui.screens.CultureHeritageScreen
import com.rhymerya.heritage.ui.screens.FavoritesScreen
import com.rhymerya.heritage.ui.screens.HomeScreen
import com.rhymerya.heritage.ui.screens.LearningModeScreen
import com.rhymerya.heritage.ui.screens.ProfileSettingsScreen
import com.rhymerya.heritage.ui.screens.QuizScreen
import com.rhymerya.heritage.ui.screens.RhymeDetailScreen
import com.rhymerya.heritage.ui.screens.SearchScreen
import com.rhymerya.heritage.ui.screens.SplashScreen
import com.rhymerya.heritage.ui.theme.RhymeryaTheme
import com.rhymerya.heritage.ui.viewmodel.AuthViewModel
import com.rhymerya.heritage.util.LocaleHelper
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val baseContext = LocalContext.current
            val db = remember { RhymeryaDatabase.getInstance(baseContext) }
            val authViewModel: AuthViewModel = viewModel()
            val authState by authViewModel.uiState.collectAsState()
            val userId = authState.currentUser?.id ?: -1L

            val settingsFlow = remember(userId) { db.userSettingsDao().getSettings(userId) }
            val userSettings by settingsFlow.collectAsState(initial = null)
            val activeSettings = userSettings ?: UserSettingsEntity(userId = userId)

            val darkTheme = when (activeSettings.themeMode) {
                "dark" -> true
                "light" -> false
                else -> isSystemInDarkTheme()
            }

            val localizedContext = remember(activeSettings.languageCode) {
                LocaleHelper.wrapContext(baseContext, activeSettings.languageCode)
            }

            CompositionLocalProvider(LocalContext provides localizedContext) {
                RhymeryaTheme(darkTheme = darkTheme) {
                    var showSplash by remember { mutableStateOf(true) }

                    Crossfade(targetState = showSplash, label = "splashTransition") { isSplash ->
                        if (isSplash) {
                            SplashScreen(onSplashFinished = { showSplash = false })
                        } else {
                            when {
                                authState.isLoading -> Box(
                                    modifier = Modifier.fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) { CircularProgressIndicator() }

                                authState.currentUser == null -> AuthScreen(
                                    errorMessage = authState.errorMessage,
                                    onSignIn = authViewModel::signIn,
                                    onSignUp = authViewModel::signUp,
                                    onClearError = authViewModel::clearError
                                )

                                else -> {
                                    val navController = rememberNavController()
                                    val scope = rememberCoroutineScope()
                                    val audioPlayer = remember { RhymeAudioPlayer() }
                                    DisposableEffect(Unit) {
                                        onDispose { audioPlayer.release() }
                                    }

                                    val isPlaying by audioPlayer.isPlaying.collectAsState()
                                    val audioProgress by audioPlayer.progress.collectAsState()

                                    val favIds by remember(userId) {
                                        db.favoriteDao().getFavoriteIds(userId)
                                    }.collectAsState(initial = emptyList())

                                    val recentIds by remember(userId) {
                                        db.historyDao().getRecentRhymeIds(userId)
                                    }.collectAsState(initial = emptyList())

                                    val quizResults by remember(userId) {
                                        db.quizProgressDao().getProgressForUser(userId)
                                    }.collectAsState(initial = emptyList())

                                    val favoriteRhymes = remember(favIds) {
                                        favIds.mapNotNull { RhymeRepository.getById(it) }
                                    }
                                    val recentRhymes = remember(recentIds) {
                                        recentIds.mapNotNull { RhymeRepository.getById(it) }
                                    }

                                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                                    val currentRoute = navBackStackEntry?.destination?.route
                                    val bottomRoutes = setOf("home", "categories", "learn", "heritage", "profile")

                                    Scaffold(
                                        modifier = Modifier.fillMaxSize(),
                                        bottomBar = {
                                            if (currentRoute in bottomRoutes) {
                                                NavigationBar {
                                                    val items = listOf(
                                                        Triple("home", stringResource(R.string.nav_home), Icons.Default.Home),
                                                        Triple("categories", stringResource(R.string.nav_categories), Icons.Default.Category),
                                                        Triple("learn", stringResource(R.string.nav_learn), Icons.Default.School),
                                                        Triple("heritage", stringResource(R.string.nav_heritage), Icons.AutoMirrored.Filled.MenuBook),
                                                        Triple("profile", stringResource(R.string.nav_profile), Icons.Default.Person)
                                                    )
                                                    items.forEach { (route, label, icon) ->
                                                        NavigationBarItem(
                                                            selected = currentRoute == route,
                                                            onClick = {
                                                                navController.navigate(route) {
                                                                    popUpTo("home") { saveState = true }
                                                                    launchSingleTop = true
                                                                    restoreState = true
                                                                }
                                                            },
                                                            icon = { Icon(icon, contentDescription = label) },
                                                            label = { Text(label) }
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    ) { innerPadding ->
                                        NavHost(
                                            navController = navController,
                                            startDestination = "home",
                                            modifier = Modifier.padding(innerPadding)
                                        ) {
                                            composable("home") {
                                                HomeScreen(
                                                    userName = authState.currentUser?.name ?: "Friend",
                                                    featuredRhymes = RhymeRepository.allRhymes.take(6),
                                                    dailyRhyme = RhymeRepository.allRhymes.firstOrNull(),
                                                    recentRhymes = recentRhymes,
                                                    onSearchClick = { navController.navigate("search") },
                                                    onRhymeClick = { rhyme ->
                                                        scope.launch {
                                                            db.historyDao().recordView(HistoryEntity(userId, rhyme.id))
                                                        }
                                                        navController.navigate("rhyme/${rhyme.id}")
                                                    },
                                                    onCategoryClick = { navController.navigate("categories") },
                                                    onLearnClick = { navController.navigate("learn") },
                                                    onQuizClick = { navController.navigate("quiz") }
                                                )
                                            }
                                            composable("categories") {
                                                CategoriesScreen(
                                                    onRhymeClick = { rhyme ->
                                                        scope.launch {
                                                            db.historyDao().recordView(HistoryEntity(userId, rhyme.id))
                                                        }
                                                        navController.navigate("rhyme/${rhyme.id}")
                                                    }
                                                )
                                            }
                                            composable("learn") {
                                                LearningModeScreen(
                                                    onOpenQuiz = { navController.navigate("quiz") }
                                                )
                                            }
                                            composable("quiz") {
                                                QuizScreen(
                                                    onQuizCompleted = { cat, score, total ->
                                                        scope.launch {
                                                            db.quizProgressDao().insertResult(
                                                                QuizProgressEntity(
                                                                    userId = userId,
                                                                    category = cat,
                                                                    score = score,
                                                                    totalQuestions = total
                                                                )
                                                            )
                                                        }
                                                    }
                                                )
                                            }
                                            composable("heritage") {
                                                CultureHeritageScreen(
                                                    onRhymeClick = { rhyme ->
                                                        navController.navigate("rhyme/${rhyme.id}")
                                                    }
                                                )
                                            }
                                            composable("favorites") {
                                                FavoritesScreen(
                                                    favoriteRhymes = favoriteRhymes,
                                                    onRhymeClick = { rhyme ->
                                                        navController.navigate("rhyme/${rhyme.id}")
                                                    },
                                                    onRemoveFavorite = { rhyme ->
                                                        scope.launch {
                                                            db.favoriteDao().removeFavorite(userId, rhyme.id)
                                                        }
                                                    }
                                                )
                                            }
                                            composable("search") {
                                                SearchScreen(
                                                    onBack = { navController.popBackStack() },
                                                    onRhymeClick = { rhyme ->
                                                        navController.navigate("rhyme/${rhyme.id}")
                                                    }
                                                )
                                            }
                                            composable("profile") {
                                                ProfileSettingsScreen(
                                                    userName = authState.currentUser?.name ?: "Friend",
                                                    userEmail = authState.currentUser?.email ?: "",
                                                    favoritesCount = favoriteRhymes.size,
                                                    historyCount = recentRhymes.size,
                                                    achievementsCount = quizResults.size,
                                                    settings = activeSettings,
                                                    onUpdateSettings = { updated ->
                                                        scope.launch {
                                                            db.userSettingsDao().saveSettings(updated.copy(userId = userId))
                                                        }
                                                    },
                                                    onOpenFavorites = { navController.navigate("favorites") },
                                                    onSignOut = authViewModel::signOut
                                                )
                                            }
                                            composable("rhyme/{id}") { backStackEntry ->
                                                val id = backStackEntry.arguments?.getString("id") ?: ""
                                                val rhyme = RhymeRepository.getById(id)
                                                if (rhyme != null) {
                                                    val isFav = favIds.contains(rhyme.id)
                                                    RhymeDetailScreen(
                                                        rhyme = rhyme,
                                                        isFavorite = isFav,
                                                        isPlaying = isPlaying,
                                                        audioProgress = audioProgress,
                                                        initialFontScale = activeSettings.fontScale,
                                                        onBack = {
                                                            audioPlayer.stop()
                                                            navController.popBackStack()
                                                        },
                                                        onToggleFavorite = {
                                                            scope.launch {
                                                                if (isFav) {
                                                                    db.favoriteDao().removeFavorite(userId, rhyme.id)
                                                                } else {
                                                                    db.favoriteDao().addFavorite(FavoriteEntity(userId, rhyme.id))
                                                                }
                                                            }
                                                        },
                                                        onPlayPause = {
                                                            if (isPlaying) audioPlayer.pause() else audioPlayer.play(rhyme.audioFreqHz)
                                                        },
                                                        onStopAudio = { audioPlayer.stop() },
                                                        onRelatedClick = { rel ->
                                                            audioPlayer.stop()
                                                            navController.navigate("rhyme/${rel.id}")
                                                        }
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
