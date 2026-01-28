package com.example.week2exercise2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.week2exercise2.ui.theme.Week2Exercise2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Week2Exercise2Theme(dynamicColor = false) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    MessagingScreen()
                }
            }
        }
    }
}

@Composable
fun MessagingScreen() {
    var currentText by rememberSaveable { mutableStateOf("") }
    val messages = remember { mutableStateListOf<String>() }

    Box(modifier = Modifier.fillMaxSize()) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 88.dp),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(messages) { index, msg ->
                MessageBubbleRow(message = msg, index = index)
            }
        }

        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 8.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = currentText,
                    onValueChange = { currentText = it },
                    label = { Text("Message") },
                    singleLine = true,
                    modifier = Modifier
                        .weight(2f)
                        .fillMaxWidth()
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        val trimmed = currentText.trim()
                        if (trimmed.isNotEmpty()) {
                            messages.add(trimmed)
                            currentText = ""
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Send")
                }
            }
        }
    }
}

@Composable
fun MessageBubbleRow(message: String, index: Int) {
    val isRight = index % 2 == 1

    val bubbleColor =
        if (isRight) MaterialTheme.colorScheme.primary
        else MaterialTheme.colorScheme.surface

    val textColor =
        if (isRight) MaterialTheme.colorScheme.onPrimary
        else MaterialTheme.colorScheme.onSurface

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isRight) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            color = bubbleColor,
            shadowElevation = 5.dp,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.padding(
                start = if (isRight) 30.dp else 0.dp,
                end = if (isRight) 0.dp else 30.dp
            )
        ) {
            Text(
                text = message,
                color = textColor,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
            )
        }
    }
}