package com.example.hanyucard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.hanyucard.ui.HanyuCardViewModel
import com.example.hanyucard.ui.components.AddWordDialog
import com.example.hanyucard.ui.screens.FlashcardScreen
import com.example.hanyucard.ui.screens.GamesScreen
import com.example.hanyucard.ui.screens.HomeScreen
import com.example.hanyucard.ui.theme.HanyuCardTheme
import com.example.hanyucard.util.TtsManager

class MainActivity : ComponentActivity() {
    private lateinit var ttsManager: TtsManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ttsManager = TtsManager(this)

        setContent {
            val vm: HanyuCardViewModel = viewModel()
            val progress by vm.progress.collectAsState()
            val studySource by vm.studySource.collectAsState()
            val navController = rememberNavController()
            val backStack by navController.currentBackStackEntryAsState()
            val currentRoute = backStack?.destination?.route ?: "home"
            var showAddDialog by remember { mutableStateOf(false) }

            HanyuCardTheme(darkTheme = progress.darkMode) {
                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = currentRoute == "home",
                                onClick = {
                                    navController.navigate("home") {
                                        popUpTo("home") { inclusive = false }
                                        launchSingleTop = true
                                    }
                                },
                                icon = { Icon(Icons.Rounded.Home, contentDescription = null) },
                                label = { Text("Trang chủ") }
                            )
                            NavigationBarItem(
                                selected = currentRoute == "flashcard",
                                onClick = {
                                    navController.navigate("flashcard") {
                                        launchSingleTop = true
                                    }
                                },
                                icon = { Icon(Icons.Rounded.Style, contentDescription = null) },
                                label = { Text("Flashcard") }
                            )
                            NavigationBarItem(
                                selected = currentRoute == "games",
                                onClick = {
                                    navController.navigate("games") {
                                        launchSingleTop = true
                                    }
                                },
                                icon = { Icon(Icons.Rounded.SportsEsports, contentDescription = null) },
                                label = { Text("Đấu Trường") }
                            )
                        }
                    }
                ) { padding ->
                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.padding(padding)
                    ) {
                        composable("home") {
                            HomeScreen(
                                allWords = vm.allWords,
                                progress = progress,
                                onToggleDarkMode = vm::toggleDarkMode,
                                onOpenStudy = { source ->
                                    vm.selectStudySource(source)
                                    navController.navigate("flashcard")
                                },
                                onSpeak = ttsManager::speakNormal,
                                onToggleFavorite = vm::toggleFavorite,
                                onOpenAddDialog = { showAddDialog = true }
                            )
                        }
                        composable("flashcard") {
                            FlashcardScreen(
                                source = studySource,
                                words = vm.wordsFor(studySource),
                                progress = progress,
                                onSpeakSlow = ttsManager::speakSlow,
                                onSpeakNormal = ttsManager::speakNormal,
                                onFlipLearn = vm::onFlipLearn,
                                onMarkMastered = vm::markMastered,
                                onMarkUnlearned = vm::markUnlearned,
                                onToggleFavorite = vm::toggleFavorite,
                                onBackHome = { navController.popBackStack("home", inclusive = false) }
                            )
                        }
                        composable("games") {
                            GamesScreen(
                                allWords = vm.allWords,
                                darkTheme = progress.darkMode,
                                onSpeak = ttsManager::speakNormal,
                                onAwardXp = vm::awardXp
                            )
                        }
                    }

                    if (showAddDialog) {
                        AddWordDialog(
                            onDismiss = { showAddDialog = false },
                            onSave = { topicId, hanzi, pinyin, meaning, exH, exP, exV ->
                                vm.addCustomWord(topicId, hanzi, pinyin, meaning, exH, exP, exV)
                                showAddDialog = false
                            }
                        )
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        ttsManager.shutdown()
        super.onDestroy()
    }
}
