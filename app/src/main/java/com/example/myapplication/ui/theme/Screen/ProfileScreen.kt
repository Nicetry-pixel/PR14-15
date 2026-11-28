package com.example.myapplication.ui.theme.Screen

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import com.example.myapplication.R
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.theme.PrimaryBlack
import com.example.myapplication.ui.theme.TextSecondary
import com.example.myapplication.ui.theme.components.HeaderBar
import com.example.myapplication.ui.theme.components.IconProfile
import com.example.myapplication.ui.theme.components.LocationFiled
import com.example.myapplication.ui.theme.permissions.rememberPermissionStateHelper
import com.example.myapplication.ui.theme.viewModule.UserViewModel
import java.util.Locale

@Composable
fun ProfileScreen(
    userId: Int = 1,
    onLogoutClick: () -> Unit = {},
    userViewModel: UserViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val user by userViewModel.user.collectAsStateWithLifecycle()
    val fullName by userViewModel.fullName.collectAsStateWithLifecycle()
    val email by userViewModel.userEmail.collectAsStateWithLifecycle()
    val avatarBitmap by userViewModel.avatarBitmap.collectAsStateWithLifecycle()
    val addressText by userViewModel.locationAddress.collectAsStateWithLifecycle()

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            userViewModel.updateAvatar(bitmap)
        }
    }

    val permissionState = rememberPermissionStateHelper(
        onCameraGranted = {
            cameraLauncher.launch(null)
        },
        onLocationGranted = {
            userViewModel.fetchCurrentLocation(context)
        }
    )

    LaunchedEffect(userId) {
        userViewModel.loadCurrentUser()
        userViewModel.loadUser(userId)
        if (permissionState.isLocationGranted) {
           userViewModel.fetchCurrentLocation(context)
        } else {
            permissionState.requestLocationPermission()
        }
    }

//    val fullName = if (user != null) {
//        "${user!!.firstName} ${user!!.lastName}"
//    } else {
//        "Bruno Pham"
//    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        HeaderBar(
            title = "Profile",
            onLogoutClick = onLogoutClick
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconProfile(
                avatarBitmap = avatarBitmap,
                onProfileIconClick = {
                    if (permissionState.isCameraGranted) {
                        cameraLauncher.launch(null)
                    } else {
                        permissionState.requestCameraPermission()
                    }
                }
            )

            Spacer(modifier = Modifier.width(20.dp))

            Column {
                Text(
                    text = fullName.ifEmpty { "Загрузка..." },
                    fontFamily = FontFamily(Font(R.font.nunito_sans_semibold)),
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    lineHeight = 20.sp,
                    color = PrimaryBlack
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = email,
                    fontFamily = FontFamily(Font(R.font.nunito_sans_regular)),
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp,
                    lineHeight = 15.sp,
                    color = TextSecondary
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        LocationFiled(
            title = "Shipping address",
            address = addressText,
            onClick = {
                if (permissionState.isLocationGranted) {
                    userViewModel.fetchCurrentLocation(context)
                } else {
                    permissionState.requestLocationPermission()
                }
            },
            modifier = Modifier.padding(horizontal = 21.dp)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ProfileScreenPreview() {
    ProfileScreen()
}