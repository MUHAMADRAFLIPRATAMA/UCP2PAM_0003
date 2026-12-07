package com.example.ternakrafli

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakrafli.navigation.TernakNavHost
import com.example.ternakrafli.ui.theme.TernakrafliTheme
import com.example.ternakrafli.viewmodel.TernakViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TernakrafliTheme { TernakNavHost(viewModel<TernakViewModel>()) }
        }
    }
}
