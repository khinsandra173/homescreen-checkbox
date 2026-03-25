package com.example.HomeCheckbox

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp() {
    MaterialTheme {
        HomeScreen()
    }
}

@Composable
fun HomeScreen() {
    var isChecked by remember { mutableStateOf(false) }

    Column {
        Text(text = "🏠 Home Screen")
        Text(text = "Welcome to my app")
    }

    Row {
        Checkbox(
            checked = isChecked,
            onCheckedChange = { isChecked = it }
        )
        Text(text = "Check me")
    }

}


