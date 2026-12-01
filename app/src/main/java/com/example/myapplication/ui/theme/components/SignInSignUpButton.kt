package com.example.myapplication.ui.theme.components

import android.graphics.Color
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import com.example.myapplication.ui.theme.PrimaryBlack
import com.example.myapplication.ui.theme.TextWhite

@Composable
fun SignInSignUpButton(
    text: String = "Log in",
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = PrimaryBlack,
            contentColor = TextWhite
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp),
        modifier = modifier
            .width(285.dp)
            .height(50.dp)
    ) {
        Text(
            text = text,
            fontFamily = FontFamily(Font(R.font.nunito_sans_semibold)),
            fontWeight = FontWeight.SemiBold,
            fontSize = 18.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SignInSignUpPreview() {
    SignInSignUpButton(text = "Log in")
}