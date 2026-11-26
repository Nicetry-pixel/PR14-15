package com.example.myapplication.ui.theme.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R

@Composable
fun TodoSwitchRow(
    title: String,
    checked: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(4.dp),
                ambientColor = Color(0xFF8A959E).copy(alpha = 0.20f),
                spotColor = Color(0xFF8A959E).copy(alpha = 0.20f)
            )
            .background(color = Color.White, shape = RoundedCornerShape(4.dp))
            .padding(start = 14.76.dp, end = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            color = Color(0xFF242424),
            fontSize = 16.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight(600),
            fontFamily = FontFamily(Font(R.font.nunito_sans_semibold)),
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.padding(3.dp))
        Switch(
            checked = checked,
            onCheckedChange = {  },
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Color(0xFF27AE60),
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Color(0xFFE0E0E0)
            )
        )
    }
}

@Preview
@Composable
private fun TodoSwitchRowPreview(){
    TodoSwitchRow(title = "Dimka", checked = true)
}