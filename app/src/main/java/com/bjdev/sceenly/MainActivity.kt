package com.bjdev.sceenly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bjdev.sceenly.core.ui.theme.SceenlyTheme
import com.bjdev.sceenly.features.tmdb.presentation.screens.GetTrendingMoviesScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SceenlyTheme {
                GetTrendingMoviesScreen()
            }
        }
    }
}

