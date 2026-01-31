package com.bjdev.sceenly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bjdev.sceenly.core.di.AppContainer
import com.bjdev.sceenly.core.ui.theme.SceenlyTheme
import com.bjdev.sceenly.features.tmdb.di.TMDBModule
import com.bjdev.sceenly.features.tmdb.presentation.screens.GetTrendingMoviesScreen

class MainActivity : ComponentActivity() {
    lateinit var appContainer: AppContainer
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appContainer = AppContainer(this)
        val tMDBModule = TMDBModule(appContainer)
        enableEdgeToEdge()
        setContent {
            SceenlyTheme {
                GetTrendingMoviesScreen(tMDBModule.provideGetTrendingMoviesViewModelFactory())
            }
        }
    }
}

