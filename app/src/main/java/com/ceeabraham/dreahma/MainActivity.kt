package com.ceeabraham.dreahma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.ceeabraham.dreahma.ui.navigation.DrEahmaApp
import com.ceeabraham.dreahma.ui.screens.SplashScreen
import com.ceeabraham.dreahma.ui.theme.DrEahmaTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DrEahmaTheme {
                DrEahmaRoot()
            }
        }
    }
}

@Composable
private fun DrEahmaRoot() {
    var showSplash by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        delay(1_500)
        showSplash = false
    }

    if (showSplash) {
        BackHandler { }
        SplashScreen()
    } else {
        DrEahmaApp()
    }
}
