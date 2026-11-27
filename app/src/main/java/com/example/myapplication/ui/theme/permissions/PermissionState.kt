package com.example.myapplication.ui.theme.permissions

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

@Stable
class PermissionState(
    initialCameraGranted: Boolean = false,
    initialLocationGranted: Boolean = false,
    private val onRequestCamera: () -> Unit,
    private val onRequestLocation: () -> Unit
) {
    var isCameraGranted by mutableStateOf(initialCameraGranted)
        internal set

    var isLocationGranted by mutableStateOf(initialLocationGranted)
        internal set

    fun requestCameraPermission() {
        onRequestCamera()
    }

    fun requestLocationPermission() {
        onRequestLocation()
    }
}