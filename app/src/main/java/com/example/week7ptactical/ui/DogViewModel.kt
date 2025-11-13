package com.example.week7ptactical.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.week7ptactical.network.DogApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DogViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        getDogPhotos()
    }

    private fun getDogPhotos() {
        viewModelScope.launch {
            Log.d("DogViewModel", "Starting network request...")
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                val photos = DogApi.retrofitService.getPhotos()
                Log.d("DogViewModel", "Network request successful. Photos received: ${photos.message.size}")
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        images = photos.message,
                        error = null
                    )
                }
            } catch (t: Throwable) {
                Log.e("DogViewModel", "Network request failed", t)
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        images = emptyList(),
                        error = t.message ?: "Unknown error"
                    )
                }
            }
        }
    }
    fun refreshPhotos() {
        getDogPhotos()
    }

}
