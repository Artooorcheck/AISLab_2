package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val unsafeRepo = UnsafeTokenRepository(this)
        val secureRepo = SecureTokenRepository(this)

        setContent {

            var screen by remember { mutableStateOf("unsafe") }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .padding(vertical = 32.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {

                    Button(onClick = { screen = "unsafe" }) {
                        Text("Небезопасно")
                    }

                    Button(onClick = { screen = "secure" }) {
                        Text("Безопасно")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                when (screen) {

                    "unsafe" -> TokenStorageScreen(
                        title = "Небезопасное хранение",
                        onSave = { unsafeRepo.saveToken(it) },
                        onRead = { unsafeRepo.readToken() },
                        extraInfo = { unsafeRepo.getPrefsPath(this@MainActivity) }
                    )

                    "secure" -> TokenStorageScreen(
                        title = "Безопасное хранение",
                        onSave = { secureRepo.saveToken(it) },
                        onRead = { secureRepo.readToken() },
                        extraInfo = {
                            "Путь: ${secureRepo.getPrefsPath(this@MainActivity)}\nЗашифрованный текст: ${secureRepo.readEncryptedRaw()}"
                        }
                    )
                }
            }
        }
    }
}