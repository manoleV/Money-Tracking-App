package com.example.moneyvibe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.moneyvibe.ui.HomeScreen
import com.example.moneyvibe.ui.theme.MoneyVibeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MoneyVibeTheme {
                HomeScreen()
            }
        }
    }
}
