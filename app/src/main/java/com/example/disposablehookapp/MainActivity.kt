package com.example.disposablehookapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import com.example.disposablehookapp.ui.theme.DisposableHookAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DisposableHookAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TimerComposable()
                }
            }
        }
    }
}

@Composable
fun TimerComposable() {
    var seconds by remember { mutableStateOf(0) }
    var running by remember { mutableStateOf(true) }

    // Hook: mantiene la referencia más reciente del valor de 'running'
    val currentRunning by rememberUpdatedState(running)

    // Hook: corrutina que usa la referencia actualizada
    LaunchedEffect(Unit) {
        while (true) {
            if (currentRunning) {
                delay(1000L)
                seconds++
            }
        }
    }

    // Hook: limpieza al destruir el composable
    DisposableEffect(Unit) {
        Log.d("DisposableEffect", "Componente creado")
        onDispose {
            Log.d("DisposableEffect", "Componente destruido")
        }
    }

    // UI
    androidx.compose.foundation.layout.Column(
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
        modifier = androidx.compose.ui.Modifier.fillMaxSize()
    ) {
        Text(
            text = "Segundos: $seconds",
            fontSize = 32.sp
        )
        androidx.compose.material3.Button(onClick = { running = !running }) {
            Text(if (running) "Pausar" else "Reanudar")
        }
    }
}
