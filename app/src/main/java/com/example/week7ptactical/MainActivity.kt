package com.example.week7ptactical

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.week7ptactical.ui.DogViewModel
import com.example.week7ptactical.ui.UserScreen
import com.example.week7ptactical.ui.theme.Week7PtacticalTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Week7PtacticalTheme {
                val viewModel: DogViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsState()
                UserScreen(
                    uiState = uiState,
                    onRefresh = { viewModel.refreshPhotos() } // 👈 Call refresh function
                )
            }
        }
    }
}
