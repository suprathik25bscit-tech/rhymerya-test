package com.rhymerya.heritage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rhymerya.heritage.data.model.IllustrationTheme
import com.rhymerya.heritage.data.model.Rhyme
import com.rhymerya.heritage.data.model.RhymeCategory
import com.rhymerya.heritage.ui.screens.AuthScreen
import com.rhymerya.heritage.ui.screens.HomeScreen
import com.rhymerya.heritage.ui.screens.SplashScreen
import com.rhymerya.heritage.ui.theme.RhymeryaTheme
import com.rhymerya.heritage.ui.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RhymeryaTheme {
                var showSplash by remember { mutableStateOf(true) }
                val authViewModel: AuthViewModel = viewModel()
                val authState by authViewModel.uiState.collectAsState()

                val sampleRhymes = remember {
                    listOf(
                        Rhyme(
                            id = "twinkle",
                            title = "Twinkle, Twinkle, Little Star",
                            language = "English",
                            category = RhymeCategory.ENGLISH_NURSERY,
                            lyrics = "Twinkle, twinkle, little star,\nHow I wonder what you are!",
                            meaning = "A gentle wonder-filled song about the night sky.",
                            origin = "Jane Taylor, 1806 (Public Domain)",
                            culturalImportance = "One of the most beloved lullabies introducing astronomy and wonder.",
                            keywords = listOf("star", "sky", "night"),
                            sourceReference = "The Star (1806), Jane Taylor",
                            illustration = IllustrationTheme.STARS
                        )
                    )
                }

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
                                var selectedTab by remember { mutableIntStateOf(0) }
                                val navItems = listOf(
                                    "Home" to Icons.Default.Home,
                                    "Categories" to Icons.Default.Category,
                                    "Learn" to Icons.Default.School,
                                    "Heritage" to Icons.Default.MenuBook,
                                    "Profile" to Icons.Default.Person
                                )
                                Scaffold(
                                    modifier = Modifier.fillMaxSize(),
                                    bottomBar = {
                                        NavigationBar {
                                            navItems.forEachIndexed { index, (label, icon) ->
                                                NavigationBarItem(
                                                    selected = selectedTab == index,
                                                    onClick = { selectedTab = index },
                                                    icon = { Icon(icon, contentDescription = label) },
                                                    label = { Text(label) }
                                                )
                                            }
                                        }
                                    }
                                ) { innerPadding ->
                                    Box(modifier = Modifier.padding(innerPadding)) {
                                        when (selectedTab) {
                                            0 -> HomeScreen(
                                                userName = authState.currentUser?.name ?: "Friend",
                                                featuredRhymes = sampleRhymes,
                                                dailyRhyme = sampleRhymes.firstOrNull(),
                                                recentRhymes = sampleRhymes,
                                                onSearchClick = {},
                                                onRhymeClick = {},
                                                onCategoryClick = { selectedTab = 1 },
                                                onLearnClick = { selectedTab = 2 },
                                                onQuizClick = { selectedTab = 2 }
                                            )
                                            4 -> Box(
                                                modifier = Modifier.fillMaxSize(),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Button(onClick = authViewModel::signOut) {
                                                    Text("Sign Out (${authState.currentUser?.name})")
                                                }
                                            }
                                            else -> Box(
                                                modifier = Modifier.fillMaxSize(),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(navItems[selectedTab].first)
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
