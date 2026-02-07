package com.ava.kmpculator.viewmodels

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlin.reflect.KClass

@Composable
actual fun <T : ViewModel> kmpViewModel(
    modelClass: KClass<T>,
    factory: () -> T): T {
    return viewModel(
        modelClass = modelClass,
        factory = object: ViewModelProvider.Factory {
        override fun <VM : ViewModel> create(modelClass: Class<VM>): VM {
            return factory() as VM
        }
    })
}