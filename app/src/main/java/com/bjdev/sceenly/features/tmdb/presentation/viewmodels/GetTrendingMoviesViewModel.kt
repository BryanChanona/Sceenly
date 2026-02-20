package com.bjdev.sceenly.features.tmdb.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bjdev.sceenly.features.tmdb.domain.usecases.GetTrendingMoviesUseCase
import com.bjdev.sceenly.features.tmdb.presentation.screens.TMDBUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GetTrendingMoviesViewModel @Inject constructor(
    private val getTrendingMoviesUseCase: GetTrendingMoviesUseCase
): ViewModel() {

    val _uiState = MutableStateFlow(TMDBUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData(){
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val result = getTrendingMoviesUseCase()

            _uiState.update {currentState ->
                result.fold(
                   onSuccess ={list->
                       currentState.copy(isLoading = false, data = list)
                   },
                    onFailure = {error->
                        currentState.copy(isLoading = false, error = error.message)
                    }
                )


                    }


        }

    }


}