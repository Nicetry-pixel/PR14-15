package com.example.myapplication.ui.theme.Screen

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import com.example.myapplication.R
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.data.module.LoginQuest
import com.example.myapplication.ui.theme.Gray4
import com.example.myapplication.ui.theme.PrimaryBlack
import com.example.myapplication.ui.theme.TextSecondary
import com.example.myapplication.ui.theme.TextWhite
import com.example.myapplication.ui.theme.components.ActiveInput
import com.example.myapplication.ui.theme.components.PersonalInfo
import com.example.myapplication.ui.theme.components.SignInSignUp
import com.example.myapplication.ui.theme.viewModule.LoginUiState
import com.example.myapplication.ui.theme.viewModule.LoginViewModule

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit = {},
    loginViewModel: LoginViewModule = viewModel()
) {
    var email by remember { mutableStateOf("bruno203@gmail.com") }
    var password by remember { mutableStateOf("") }

    val uiState by loginViewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(uiState) {
        when (val state = uiState) {
            is LoginUiState.Success -> {
                onLoginSuccess()
            }
            is LoginUiState.Error -> {
                Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
            }
            else -> Unit
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TextWhite)
            .padding(horizontal = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(65.dp))

        // Шапка: линии и логотип
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(1.dp)
                    .background(Gray4, RoundedCornerShape(2.dp))
            )
            Spacer(modifier = Modifier.width(20.dp))
            Surface(
                modifier = Modifier.size(64.dp),
                shape = CircleShape,
                border = BorderStroke(1.dp, PrimaryBlack),
                color = TextWhite
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(id = R.drawable.group),
                        contentDescription = "Logo",
                        tint = PrimaryBlack,
                        modifier = Modifier.size(width = 34.38.dp, height = 43.08.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.width(20.dp))
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(1.dp)
                    .background(Gray4, RoundedCornerShape(2.dp))
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Заголовок "Hello ! WELCOME BACK"
        Text(
            text = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        fontFamily = FontFamily(Font(R.font.merriweather)),
                        fontWeight = FontWeight.Normal,
                        fontSize = 30.sp,
                        letterSpacing = 0.sp,
                        color = TextSecondary
                    )
                ) {
                    append("Hello !\n")
                }
                withStyle(
                    style = SpanStyle(
                        fontFamily = FontFamily(Font(R.font.merriweather)),
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        letterSpacing = 1.2.sp,
                        color = PrimaryBlack
                    )
                ) {
                    append("WELCOME BACK")
                }
            },
            lineHeight = 45.sp,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(25.dp))

        // Поле Email
        PersonalInfo(
            label = "Email",
            value = email,
            onValueChange = {
                email = it
                loginViewModel.clearError()
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Поле Password
        ActiveInput(
            label = "Password",
            value = password,
            onValueChange = {
                password = it
                loginViewModel.clearError()
            },
            modifier = Modifier.fillMaxWidth()
        )

        // Сообщение об ошибке
        if (uiState is LoginUiState.Error) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = (uiState as LoginUiState.Error).message,
                color = Color(0xFFEB5757),
                fontFamily = FontFamily(Font(R.font.nunito_sans_semibold)),
                fontSize = 13.sp,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Кнопка Log in или индикатор загрузки
        if (uiState is LoginUiState.Loading) {
            CircularProgressIndicator(color = PrimaryBlack)
        } else {
            SignInSignUp(
                text = "Log in",
                onClick = {
                    if (email.isBlank() || password.isBlank()) {
                        Toast.makeText(context, "Заполните Email и пароль", Toast.LENGTH_SHORT).show()
                    } else {
                        val request = LoginQuest(
                            identity = email.trim(),
                            password = password
                        )
                        loginViewModel.loginTodo(request)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 15.dp)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen()
}