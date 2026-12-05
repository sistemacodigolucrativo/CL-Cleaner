package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.KernelXApp
import com.example.ui.KernelXViewModel
import com.example.ui.theme.KernelXTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: KernelXViewModel = viewModel()
            val preferences by viewModel.preferences.collectAsStateWithLifecycle()

            KernelXTheme(darkTheme = preferences.darkModeEnabled) {
                KernelXApp(viewModel = viewModel)
            }
        }
    }
}
