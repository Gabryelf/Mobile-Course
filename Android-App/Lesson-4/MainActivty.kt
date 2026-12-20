package com.example.learningapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.clickable
import com.example.learningapplication.ui.theme.LearningApplicationTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    App(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun App(modifier: Modifier = Modifier) {
    var currentScreen by remember { mutableStateOf("list") }
    var selectedTask by remember { mutableStateOf("") }

    when (currentScreen) {
        "list" -> TodoList(
            modifier = modifier,
            onOpenTask = { title ->
                selectedTask = title
                currentScreen = "detail"
            }
        )
        "detail" -> TaskDetail(
            modifier = modifier,
            title = selectedTask,
            onBack = { currentScreen = "list" }
        )
    }
}

@Composable
fun TodoList(
    onOpenTask: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var items by remember { mutableStateOf(listOf("Купить хлеб", "Сделать лабу")) }
    var newText by remember { mutableStateOf("") }

    Column(
        modifier = modifier.fillMaxSize().padding(24.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = newText,
                onValueChange = { newText = it },
                modifier = Modifier.weight(1f),
                label = { Text("Новая задача") }
            )
            Button(
                onClick = {
                    items = items + newText
                    newText = ""
                },
                enabled = newText.isNotBlank()
            ) {
                Text("Добавить")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn {
            items(items) { task ->
                Text(
                    text = task,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenTask(task) }
                        .padding(vertical = 8.dp),
                    fontSize = 18.sp
                )
            }
        }
    }
}

@Composable
fun TaskDetail(
    title: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Задача: $title", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onBack) {
            Text("Назад к списку")
        }
    }
}

