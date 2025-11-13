package com.example.week7ptactical.ui

data class UiState(
    val isLoading: Boolean = false,
    val images: List<String> = emptyList(),
    val error: String? = null
)
