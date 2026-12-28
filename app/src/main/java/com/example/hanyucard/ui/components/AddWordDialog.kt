package com.example.hanyucard.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.hanyucard.model.TopicId

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddWordDialog(
    onDismiss: () -> Unit,
    onSave: (
        topicId: TopicId,
        hanzi: String,
        pinyin: String,
        meaningVi: String,
        exampleHanzi: String,
        examplePinyin: String,
        exampleVi: String
    ) -> Unit
) {
    var topicId by remember { mutableStateOf(TopicId.GREETINGS) }
    var expanded by remember { mutableStateOf(false) }
    var hanzi by remember { mutableStateOf("") }
    var pinyin by remember { mutableStateOf("") }
    var meaningVi by remember { mutableStateOf("") }
    var exampleHanzi by remember { mutableStateOf("") }
    var examplePinyin by remember { mutableStateOf("") }
    var exampleVi by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Thêm từ vựng mới") },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (errorText.isNotEmpty()) {
                    Text(
                        text = errorText,
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.labelMedium
                    )
                }

                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }
                ) {
                    OutlinedTextField(
                        value = "${topicId.titleVi} (${topicId.subtitleHanzi})",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Chủ đề") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        TopicId.entries.forEach { t ->
                            DropdownMenuItem(
                                text = { Text("${t.titleVi} (${t.subtitleHanzi})") },
                                onClick = {
                                    topicId = t
                                    expanded = false
                                }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = hanzi,
                    onValueChange = { hanzi = it; errorText = "" },
                    label = { Text("Chữ Hán *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = pinyin,
                    onValueChange = { pinyin = it; errorText = "" },
                    label = { Text("Pinyin *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = meaningVi,
                    onValueChange = { meaningVi = it; errorText = "" },
                    label = { Text("Nghĩa tiếng Việt *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = exampleHanzi,
                    onValueChange = { exampleHanzi = it },
                    label = { Text("Câu ví dụ chữ Hán") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = examplePinyin,
                    onValueChange = { examplePinyin = it },
                    label = { Text("Pinyin câu ví dụ") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = exampleVi,
                    onValueChange = { exampleVi = it },
                    label = { Text("Nghĩa câu ví dụ") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Hủy") }
        },
        confirmButton = {
            Button(onClick = {
                when {
                    hanzi.isBlank() -> errorText = "Vui lòng nhập chữ Hán."
                    pinyin.isBlank() -> errorText = "Vui lòng nhập Pinyin."
                    meaningVi.isBlank() -> errorText = "Vui lòng nhập nghĩa tiếng Việt."
                    else -> onSave(topicId, hanzi, pinyin, meaningVi, exampleHanzi, examplePinyin, exampleVi)
                }
            }) {
                Text("Lưu từ vựng")
            }
        }
    )
}
