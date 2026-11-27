package com.example.myapplication.ui.theme.permissions

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

@Composable
fun rememberPermissionStateHelper(
    onCameraGranted: () -> Unit = {},
    onLocationGranted: () -> Unit = {}
): PermissionState {
    val context = LocalContext.current

    fun checkPermission(permission: String): Boolean {
        return ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED
    }

    lateinit var state: PermissionState

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        state.isCameraGranted = isGranted
        if (isGranted) onCameraGranted()
    }

    val locationLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        state.isLocationGranted = granted
        if (granted) onLocationGranted()
    }

    state = remember {
        PermissionState(
            initialCameraGranted = checkPermission(Manifest.permission.CAMERA),
            initialLocationGranted = checkPermission(Manifest.permission.ACCESS_FINE_LOCATION) ||
                    checkPermission(Manifest.permission.ACCESS_COARSE_LOCATION),
            onRequestCamera = {
                cameraLauncher.launch(Manifest.permission.CAMERA)
            },
            onRequestLocation = {
                locationLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }
        )
    }

    return state
}