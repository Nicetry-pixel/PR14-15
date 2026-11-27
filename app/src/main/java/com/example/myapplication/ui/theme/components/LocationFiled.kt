package com.example.myapplication.ui.theme.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.PrimaryBlack
import com.example.myapplication.ui.theme.ShadowColor
import com.example.myapplication.ui.theme.TextSecondary
import com.example.myapplication.R

@Composable
fun LocationFiled(
    title: String = "Shipping address",
    address: String = "25 rue Robert Latouche, Nice, 06200, Côte D’azur, France",
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(8.dp),
                ambientColor = ShadowColor,
                spotColor = ShadowColor
            )
            .clickable { onClick() },
        shape = RoundedCornerShape(8.dp),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Text(
                text = title,
                fontFamily = FontFamily(Font(R.font.nunito_sans_semibold)),
                fontWeight = FontWeight.Bold, // 700
                fontSize = 18.sp,
                lineHeight = 18.sp,
                letterSpacing = 0.sp,
                color = PrimaryBlack
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = address,
                fontFamily = FontFamily(Font(R.font.nunito_sans_semibold)),
                fontWeight = FontWeight.Normal, // 400
                fontSize = 14.sp,
                lineHeight = 25.sp,
                letterSpacing = 0.sp,
                color = TextSecondary
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LocationFiledPreview() {
    LocationFiled(modifier = Modifier.padding(20.dp))
}