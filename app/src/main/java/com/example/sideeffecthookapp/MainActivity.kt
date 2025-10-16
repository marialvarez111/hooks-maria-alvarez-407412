package com.example.sideeffecthookapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sideeffecthookapp.ui.theme.SideEffectHookAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SideEffectHookAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    SideEffectDemo()
                }
            }
        }
    }
}

@Composable
fun SideEffectDemo() {
    var counter by remember { mutableStateOf(0) }

    // rememberUpdatedState mantiene siempre la versión más reciente del contador
    val latestCount by rememberUpdatedState(counter)

    // SideEffect se ejecuta en cada recomposición, pero usa el valor actualizado
    SideEffect {
        Log.d("SideEffect", "Valor más reciente del contador: $latestCount")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Contador con SideEffect", fontSize = 22.sp)
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "$counter", fontSize = 40.sp)
        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = { counter++ }) {
            Text("Incrementar")
        }
    }
}
