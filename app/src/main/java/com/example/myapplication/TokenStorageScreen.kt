package com.example.myapplication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text

@Composable
fun TokenStorageScreen(
    title: String,
    onSave: (String) -> Unit,
    onRead: () -> String,
    extraInfo: () -> String
) {
    var token by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = title, style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = token,
            onValueChange = { token = it },
            label = { Text("Введите токен") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(onClick = { onSave(token) }) {
            Text("Сохранить")
        }

        Button(onClick = { result = onRead() }) {
            Text("Прочитать")
        }

        Button(onClick = { result = extraInfo() }) {
            Text("Показать путь/данные")
        }

        Text("Результат: $result")
    }
}
