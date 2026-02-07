package com.ava.kmpculator

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ava.kmpculator.ui.components.CalculatorBody
import com.ava.kmpculator.ui.theme.ComposeculatorTheme

@Composable
@Preview
fun App() {
    ComposeculatorTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            CalculatorBody(Modifier.padding(innerPadding))
        }
    }
}