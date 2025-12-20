package com.techiehub.navigation3demo

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import com.techiehub.navigation3demo.navigation.NavigationRoot
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        NavigationRoot()
    }
}