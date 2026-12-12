package com.aameer.vpn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AameerVPN()
        }
    }
}

@Composable
fun AameerVPN() {
    var mode by remember { mutableStateOf("Gaming") }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("AAMEER VPN",
                    style = MaterialTheme.typography.headlineLarge)

                Text("Your Connection, Your Control")

                Spacer(modifier = Modifier.height(35.dp))

                Text("Select Mode")

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(onClick = { mode = "Gaming" }) {
                        Text("Gaming")
                    }
                    Button(onClick = { mode = "Normal" }) {
                        Text("Normal")
                    }
                }

                Spacer(modifier = Modifier.height(25.dp))

                Text("Selected: $mode")

                Text("Server: Not configured")

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {},
                    enabled = false
                ) {
                    Text("CONNECT")
                }

                Text("VPN server setup pending")
            }
        }
    }
}
