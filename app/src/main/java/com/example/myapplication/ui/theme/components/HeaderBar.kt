package com.example.myapplication.ui.theme.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import com.example.myapplication.ui.theme.PrimaryBlack

@Composable
fun HeaderBar(
    title: String = "Profile",
    onSearchClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Icon(
            painter = painterResource(id = R.drawable.ic_search),
            contentDescription = "Search",
            tint = PrimaryBlack,
            modifier = Modifier
                .size(20.dp)
                .clickable { onSearchClick() }
        )

        Text(
            text = title,
            fontFamily = FontFamily(Font(R.font.merriweather)),
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = PrimaryBlack,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f)
        )

        Icon(
            painter = painterResource(id = R.drawable.ic_logout),
            contentDescription = "Exit",
            tint = PrimaryBlack,
            modifier = Modifier
                .size(20.dp)
                .clickable { onLogoutClick() }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HeaderBarPreview() {
    HeaderBar(title = "Profile")
}