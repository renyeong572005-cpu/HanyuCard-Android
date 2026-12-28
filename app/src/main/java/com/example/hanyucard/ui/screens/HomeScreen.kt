package com.example.hanyucard.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hanyucard.model.AppProgressState
import com.example.hanyucard.model.MascotMood
import com.example.hanyucard.model.StudySource
import com.example.hanyucard.model.TopicId
import com.example.hanyucard.model.VocabWord
import com.example.hanyucard.model.computeLevel
import com.example.hanyucard.ui.components.BaoBaoMascot
import com.example.hanyucard.ui.components.ToneColoredPinyin

@Composable
fun HomeScreen(
    allWords: List<VocabWord>,
    progress: AppProgressState,
    onToggleDarkMode: () -> Unit,
    onOpenStudy: (StudySource) -> Unit,
    onSpeak: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onOpenAddDialog: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    val level = remember(progress.xp) { computeLevel(progress.xp) }
    val masteredCount = allWords.count { it.id in progress.masteredIds }
    val favoriteCount = allWords.count { it.id in progress.favoriteIds }
    val unlearnedCount = (allWords.size - masteredCount).coerceAtLeast(0)
    val overallProgress = if (allWords.isEmpty()) 0f else masteredCount.toFloat() / allWords.size

    val mascotMood = if (progress.reviewedToday) MascotMood.NEUTRAL else MascotMood.SLEEPY
    val mascotMessage = com.example.hanyucard.util.FunnyQuotes.homeMessage(mascotMood, progress.streak)

    val searchResults = remember(allWords, searchQuery) {
        val q = searchQuery.trim().lowercase()
        if (q.isEmpty()) emptyList()
        else allWords.filter {
            it.hanzi.contains(q) ||
                it.pinyin.lowercase().contains(q) ||
                it.meaningVi.lowercase().contains(q)
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        floatingActionButton = {
            FloatingActionButton(
                onClick = onOpenAddDialog,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Rounded.Add, contentDescription = "Thêm từ vựng mới")
            }
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 88.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(span = { GridItemSpan(2) }) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "HanyuCard RPG 🐼🏮",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Tích EXP ⚡ thăng cấp cùng Bào Bào!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onToggleDarkMode) {
                        Icon(
                            imageVector = if (progress.darkMode) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                            contentDescription = "Đổi chế độ Sáng/Tối",
                            tint = if (progress.darkMode) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Bào Bào Mascot & RPG Profile Card
            item(span = { GridItemSpan(2) }) {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        BaoBaoMascot(mood = mascotMood, message = mascotMessage, size = 56.dp)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(level.name, style = MaterialTheme.typography.titleMedium)
                            Text(
                                text = if (level.nextLevelXp != null) "${progress.xp}/${level.nextLevelXp} EXP" else "${progress.xp} EXP",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        LinearProgressIndicator(
                            progress = { level.progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = MaterialTheme.colorScheme.secondary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            StatItem(Icons.Rounded.LocalFireDepartment, "${progress.streak} ngày", "Chuỗi học", MaterialTheme.colorScheme.primary)
                            StatItem(Icons.Rounded.Star, "${progress.xp}", "Tổng EXP", MaterialTheme.colorScheme.secondary)
                            StatItem(Icons.Rounded.CheckCircle, "$masteredCount/${allWords.size}", "Đã thuộc", MaterialTheme.colorScheme.tertiary)
                        }
                        LinearProgressIndicator(
                            progress = { overallProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(5.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = MaterialTheme.colorScheme.tertiary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    }
                }
            }

            item(span = { GridItemSpan(2) }) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Tìm chữ Hán, Pinyin hoặc nghĩa...") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item(span = { GridItemSpan(2) }) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { onOpenStudy(StudySource.Favorites) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Rounded.Star, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.secondary)
                        Spacer(Modifier.size(6.dp))
                        Text("Yêu thích ($favoriteCount)")
                    }
                    OutlinedButton(
                        onClick = { onOpenStudy(StudySource.Unlearned) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.size(6.dp))
                        Text("Chưa thuộc ($unlearnedCount)")
                    }
                }
            }

            if (searchQuery.isNotBlank()) {
                items(searchResults, key = { it.id }, span = { GridItemSpan(2) }) { word ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = word.hanzi,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(end = 12.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(word.meaningVi, style = MaterialTheme.typography.titleMedium)
                                ToneColoredPinyin(word.pinyin, darkTheme = progress.darkMode, fontSize = 13.sp)
                            }
                            IconButton(onClick = { onSpeak(word.hanzi) }) {
                                Icon(Icons.Rounded.VolumeUp, contentDescription = "Nghe phát âm")
                            }
                            IconButton(onClick = { onToggleFavorite(word.id) }) {
                                Icon(
                                    Icons.Rounded.Star,
                                    contentDescription = "Yêu thích",
                                    tint = if (word.id in progress.favoriteIds) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            } else {
                item(span = { GridItemSpan(2) }) {
                    Text(
                        text = "Chủ đề từ vựng (${allWords.size} từ)",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                }

                items(TopicId.entries, key = { it.name }) { topic ->
                    val words = allWords.filter { it.topicId == topic }
                    val done = words.count { it.id in progress.masteredIds }
                    val pct = if (words.isEmpty()) 0f else done.toFloat() / words.size
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenStudy(StudySource.Topic(topic)) }
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = topic.subtitleHanzi,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(topic.accentHex)
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(topic.titleVi, style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = "$done/${words.size} đã thuộc",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(10.dp))
                            LinearProgressIndicator(
                                progress = { pct },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(5.dp)
                                    .clip(RoundedCornerShape(3.dp)),
                                color = Color(topic.accentHex),
                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    label: String,
    tint: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp), tint = tint)
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
