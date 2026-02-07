package com.ava.kmpculator.viewmodels

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import kotlin.reflect.KClass

@Composable
actual fun <T : ViewModel> kmpViewModel(
    modelClass: KClass<T>,
    factory: () -> T): T {
    return remember { factory() }
}