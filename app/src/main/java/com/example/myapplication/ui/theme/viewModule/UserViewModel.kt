package com.example.myapplication.ui.theme.viewModule

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Bitmap
import android.location.Geocoder
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.module.Hair
import com.example.myapplication.data.module.User
import com.example.myapplication.data.service.RetrofitClient
import com.example.myapplication.data.service.TokenDataStore
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Locale

class UserViewModel : ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user.asStateFlow()

    private val _userEmail = MutableStateFlow("bruno203@gmail.com")
    val userEmail: StateFlow<String> = _userEmail.asStateFlow()

    private val _avatarBitmap = MutableStateFlow<Bitmap?>(null)
    val avatarBitmap: StateFlow<Bitmap?> = _avatarBitmap.asStateFlow()

    private val _fullName = MutableStateFlow("")
    val fullName: StateFlow<String> = _fullName.asStateFlow()

    private val _locationAddress = MutableStateFlow(
        "25 rue Robert Latouche, Nice, 06200, Côte D’azur, France"
    )
    val locationAddress: StateFlow<String> = _locationAddress.asStateFlow()

    fun loadUser(userId: Int = 1) {
        viewModelScope.launch {
            try {
                val loadedUser = RetrofitClient.apiuser.getUser(userId)
                _user.value = loadedUser
                Log.d("UserViewModel", "Загружен: ${loadedUser.firstName} ${loadedUser.lastName}")
            } catch (ex: Exception) {
                Log.e("UserViewModel", "Ошибка загрузки пользователя: ${ex.message}")
            }
        }
    }

    fun setEmail(email: String) {
        if (email.isNotBlank()) {
            _userEmail.value = email
        }
    }

    fun updateAvatar(bitmap: Bitmap?) {
        if (bitmap != null) {
            _avatarBitmap.value = bitmap
        }
    }

    fun loadCurrentUser() {
        viewModelScope.launch {
            val savedUser = TokenDataStore.getUserData()
            if (savedUser != null) {
                val (firstName, lastName, email) = savedUser
                _fullName.value = "$firstName $lastName".trim()
                _userEmail.value = email
            }
        }
    }

    @SuppressLint("MissingPermission")
    fun fetchCurrentLocation(context: Context) {
        val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
        fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
            .addOnSuccessListener { location ->
                if (location != null) {
                    try {
                        val geocoder = Geocoder(context, Locale.getDefault())
                        @Suppress("DEPRECATION")
                        val addresses = geocoder.getFromLocation(location.latitude, location.longitude, 1)
                        val formattedAddress = addresses?.firstOrNull()?.getAddressLine(0)
                        _locationAddress.value = formattedAddress
                            ?: "Lat: ${location.latitude}, Lon: ${location.longitude}"
                    } catch (e: Exception) {
                        _locationAddress.value = "Lat: ${location.latitude}, Lon: ${location.longitude}"
                    }
                }
            }
            .addOnFailureListener { ex ->
                Log.e("UserViewModel", "Ошибка геолокации: ${ex.message}")
            }
    }

    fun putUsers(userId: Int) {
        viewModelScope.launch {
            try {
                val geteduser = RetrofitClient.apiuser.getUser(userId)
                val newuser = geteduser.copy(
                    15,
                    "Ирина",
                    "Воронова",
                    29,
                    hair = Hair("темные", "кудрявые")
                )
                val updateuser = RetrofitClient.apiuser.putUser(userId, newuser)
                Log.d(
                    "GetUsers", "|Id: ${geteduser.id}\n" +
                            "|Имя: ${geteduser.firstName}\n" +
                            "|Фамилия: ${geteduser.lastName}\n" +
                            "|Возраст: ${geteduser.age}\n" +
                            "|Цвет волос: ${geteduser.hair.color}\n" +
                            "|Тип волос: ${geteduser.hair.type}."
                )
                Log.d(
                    "UpdatedUser", "|Id: ${updateuser.id}\n" +
                            "|Имя: ${updateuser.firstName}\n" +
                            "|Фамилия: ${updateuser.lastName}\n" +
                            "|Возраст: ${updateuser.age}\n" +
                            "|Цвет волос: ${updateuser.hair.color}\n" +
                            "|Тип волос: ${updateuser.hair.type}."
                )
            } catch (ex: Exception) {
                Log.d("UserViewModel", "Error: ${ex.message}")
            }
        }
    }
}