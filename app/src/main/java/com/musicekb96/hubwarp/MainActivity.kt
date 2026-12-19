package com.musicekb96.hubwarp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private data class WarpProfile(val name: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                HubWarpScreen()
            }
        }
    }
}

@Composable
private fun HubWarpScreen() {
    // Empty until real profile creation and persistence are implemented.
    val profiles = emptyList<WarpProfile>()

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("HUB WARP", style = MaterialTheme.typography.headlineMedium)

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("VPN: отключён", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(4.dp))
                    Text("VPN-подключение пока не реализовано.")
                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = { /* VPN connection will be implemented separately. */ },
                        enabled = false
                    ) {
                        Text("Подключить")
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Профили", style = MaterialTheme.typography.titleLarge)
                Button(
                    onClick = { /* Profile generator will be implemented separately. */ },
                    enabled = false
                ) {
                    Text("Создать")
                }
            }

            if (profiles.isEmpty()) {
                Text("Профилей пока нет. Генератор WARP-профилей ещё не реализован.")
            } else {
                profiles.forEach { profile ->
                    Text(profile.name)
                }
            }

            Spacer(Modifier.height(4.dp))
            Text(
                "Генерация профилей, расширенные настройки и VPN-туннель пока не реализованы.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
