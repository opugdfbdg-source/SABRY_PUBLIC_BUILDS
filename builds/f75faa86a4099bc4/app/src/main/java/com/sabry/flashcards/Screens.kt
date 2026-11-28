package com.sabry.flashcards

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

@Composable
fun AppBottomBar(current: String, onNavigate: (String) -> Unit) {
    NavigationBar {
        NavigationBarItem(selected = current == "home", onClick = { onNavigate("home") },
            icon = { Icon(Icons.Filled.Home, contentDescription = L.home) }, label = { Text(L.home) })
        NavigationBarItem(selected = current == "stats", onClick = { onNavigate("stats") },
            icon = { Icon(Icons.Filled.BarChart, contentDescription = L.stats) }, label = { Text(L.stats) })
        NavigationBarItem(selected = current == "settings", onClick = { onNavigate("settings") },
            icon = { Icon(Icons.Filled.Settings, contentDescription = L.settings) }, label = { Text(L.settings) })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(vm: AppViewModel, onOpen: (Long) -> Unit, onNavigate: (String) -> Unit) {
    val list by vm.items.collectAsState()
    val q by vm.query.collectAsState()
    Scaffold(
        topBar = { TopAppBar(title = { Text(L.list) }) },
        bottomBar = { AppBottomBar("home", onNavigate) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { onOpen(0L) },
                icon = { Icon(Icons.Filled.Add, contentDescription = null) },
                text = { Text(L.add) }
            )
        }
    ) { pad ->
        Column(Modifier.padding(pad)) {
            OutlinedTextField(
                value = q, onValueChange = { vm.query.value = it },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                placeholder = { Text(L.search) }, singleLine = true
            )
            if (list.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(L.empty, style = MaterialTheme.typography.bodyLarge)
                }
            } else {
                LazyColumn(contentPadding = PaddingValues(16.dp, 8.dp, 16.dp, 96.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(list, key = { it.id }) { it ->
                        ElevatedCard(Modifier.fillMaxWidth().clickable { onOpen(it.id) }) {
                            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(it.question.toString(), style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Spacer(Modifier.height(4.dp))
                                    Text(it.answer.toString(), style = MaterialTheme.typography.bodyMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                    Spacer(Modifier.height(4.dp))
                                    Text(it.group, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen(vm: AppViewModel, id: Long, onBack: () -> Unit) {
    var s_question by remember { mutableStateOf("") }
    var s_answer by remember { mutableStateOf("") }
    var s_group by remember { mutableStateOf("") }
    var current by remember { mutableStateOf<Flashcard?>(null) }
    var tried by remember { mutableStateOf(false) }
    var confirm by remember { mutableStateOf(false) }
    val cats by vm.categories.collectAsState()
    LaunchedEffect(id) {
        if (id != 0L) vm.load(id)?.let { current = it; s_question = it.question.toString(); s_answer = it.answer.toString(); s_group = it.group.toString() }
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (id == 0L) L.newTitle else L.editTitle) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = L.cancel) } },
                actions = {
                    if (current != null) IconButton(onClick = { confirm = true }) { Icon(Icons.Filled.Delete, contentDescription = L.delete) }
                }
            )
        }
    ) { pad ->
        Column(Modifier.padding(pad).padding(16.dp).fillMaxSize().verticalScroll(rememberScrollState())) {
            OutlinedTextField(
                value = s_question, onValueChange = { s_question = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("السؤال") },
                singleLine = false,
                minLines = 3,
                
                isError = tried && (s_question.isBlank() || false),
                supportingText = { if (tried && s_question.isBlank()) Text(L.required) else if (tried && false) Text(L.invalid) }
            )
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = s_answer, onValueChange = { s_answer = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("الجواب") },
                singleLine = false,
                minLines = 3,
                
                isError = tried && (s_answer.isBlank() || false),
                supportingText = { if (tried && s_answer.isBlank()) Text(L.required) else if (tried && false) Text(L.invalid) }
            )
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = s_group, onValueChange = { s_group = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("المجموعة") },
                singleLine = true,
                
                
                isError = tried && (false || false),
                supportingText = { if (tried && false) Text(L.required) else if (tried && false) Text(L.invalid) }
            )
            if (cats.isNotEmpty()) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
                    items(cats) { c -> if (c.name.isNotBlank()) AssistChip(onClick = { s_group = c.name }, label = { Text(c.name) }) }
                }
            }
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = {
                    tried = true
                    if (s_question.isNotBlank() && s_answer.isNotBlank() && true) {
                        val base = current ?: Flashcard()
                        vm.save(base.copy(question = s_question.trim(), answer = s_answer.trim(), group = s_group.trim()))
                        onBack()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) { Text(L.save) }
        }
    }
    if (confirm) AlertDialog(
        onDismissRequest = { confirm = false },
        title = { Text(L.deleteQ) },
        confirmButton = { TextButton(onClick = { current?.let { vm.delete(it) }; confirm = false; onBack() }) { Text(L.delete) } },
        dismissButton = { TextButton(onClick = { confirm = false }) { Text(L.cancel) } }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatsScreen(vm: AppViewModel, onNavigate: (String) -> Unit) {
    val cats by vm.categories.collectAsState()
    val maxV = (cats.maxOfOrNull { it.total } ?: 1.0).coerceAtLeast(0.0001)
    Scaffold(
        topBar = { TopAppBar(title = { Text(L.stats) }) },
        bottomBar = { AppBottomBar("stats", onNavigate) }
    ) { pad ->
        if (cats.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(pad), contentAlignment = Alignment.Center) { Text(L.noStats) }
        } else {
            LazyColumn(Modifier.padding(pad), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                item {
                    ElevatedCard(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text(L.total, style = MaterialTheme.typography.labelLarge)
                            Text("%,.2f".format(cats.sumOf { it.total }), style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
                items(cats) { c ->
                    Column {
                        Row(Modifier.fillMaxWidth()) {
                            Text(if (c.name.isBlank()) "-" else c.name, Modifier.weight(1f), style = MaterialTheme.typography.titleSmall)
                            Text("%,.2f".format(c.total), style = MaterialTheme.typography.titleSmall)
                        }
                        Spacer(Modifier.height(6.dp))
                        Box(Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp)).background(MaterialTheme.colorScheme.surfaceVariant)) {
                            Box(Modifier.fillMaxWidth((c.total / maxV).toFloat().coerceIn(0.02f, 1f)).height(10.dp).clip(RoundedCornerShape(5.dp)).background(MaterialTheme.colorScheme.primary))
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(vm: AppViewModel, systemDark: Boolean, onNavigate: (String) -> Unit) {
    val dark by vm.dark.collectAsState()
    Scaffold(
        topBar = { TopAppBar(title = { Text(L.settings) }) },
        bottomBar = { AppBottomBar("settings", onNavigate) }
    ) { pad ->
        Column(Modifier.padding(pad).padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(L.dark, Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
                Switch(checked = dark ?: systemDark, onCheckedChange = { vm.setDark(it) })
            }
            Spacer(Modifier.height(16.dp))
            Text(L.about, style = MaterialTheme.typography.bodySmall)
        }
    }
}
