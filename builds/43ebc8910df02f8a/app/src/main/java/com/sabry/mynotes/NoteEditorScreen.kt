package com.sabry.mynotes

import androidx.lifecycle.ViewModel

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
fun NoteEditorScreen(
    note: Note?,
    onSave: (String, String, String) -> Unit,
    onCancel: () -> Unit
) {
    var title by remember { mutableStateOf(note?.title ?: "") }
    var content by remember { mutableStateOf(note?.content ?: "") }
    var category by remember { mutableStateOf(note?.category ?: Categories[0]) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    AppScreen(
        title = if (note == null) "ملاحظة جديدة" else "تعديل الملاحظة",
        onBack = onCancel,
        actions = {
            if (note != null) {
                IconButton(onClick = { showDeleteConfirm = true }) {
                    Icon(Icons.Outlined.Delete, contentDescription = "حذف")
                }
            }
            IconButton(onClick = {
                if (title.isNotBlank()) {
                    onSave(title, content, category)
                }
            }) {
                Icon(Icons.Outlined.Save, contentDescription = "حفظ")
            }
        }
    ) {
        Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("العنوان") },
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                singleLine = true
            )

            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                label = { Text("المحتوى") },
                modifier = Modifier.weight(1f).fillMaxWidth(),
                minLines = 5
            )

            Spacer(modifier = Modifier.height(16.dp))

            ChipRow(
                options = Categories,
                selected = Categories.indexOf(category),
                onSelect = { index -> category = Categories[index] }
            )

            Spacer(modifier = Modifier.height(16.dp))

            BigButton(
                text = "حفظ",
                onClick = {
                    if (title.isNotBlank()) {
                        onSave(title, content, category)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
        }

        if (showDeleteConfirm) {
            ConfirmDialog(
                title = "تأكيد الحذف",
                confirm = "حذف",
                cancel = "إلغاء",
                onConfirm = {
                    onSave("", "", "") // Save empty to trigger delete logic in ViewModel/Router
                    showDeleteConfirm = false
                },
                onDismiss = { showDeleteConfirm = false }
            )
        }
    }
}
