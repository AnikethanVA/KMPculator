package com.ava.kmpculator.viewmodels

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import kotlin.reflect.KClass

@Composable
expect fun <T: ViewModel> kmpViewModel(
    modelClass: KClass<T>,
    factory: () -> T
): T