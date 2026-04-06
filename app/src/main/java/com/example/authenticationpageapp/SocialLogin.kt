package com.example.authenticationpageapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp


@Composable
fun SocialLoginRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // --- GOOGLE BUTTON ---
        IconButton(
            onClick = { /* TODO: Google Auth Logic */ },
            modifier = Modifier.padding(horizontal = 20.dp).width(50.dp).height(50.dp)
        ) {
            Icon(
                // IMPORTANT: Ensure "google_icon" exists in your res/drawable folder
                painter = painterResource(id = R.drawable.google_icon),
                contentDescription = "Google Login",
                tint = Color.Unspecified // Unspecified keeps the logo's original colors
            )
        }

        // --- FACEBOOK BUTTON ---
        IconButton(
            onClick = { /* TODO: Facebook Auth Logic */ },
            modifier = Modifier.width(50.dp).height(50.dp)
        ) {
            Icon(
                // IMPORTANT: Ensure "ic_facebook" exists in your res/drawable folder
                painter = painterResource(id = R.drawable.facebook_icon_800),
                contentDescription = "Facebook Login",
                tint = Color.Unspecified
            )
        }

        // --- X (TWITTER) BUTTON ---
        IconButton(
            onClick = { /* TODO: X Auth Logic */ },
            modifier = Modifier.padding(horizontal = 20.dp).width(50.dp).height(50.dp)
                .background(color=Color.Transparent,shape = CircleShape)
        ) {
            Icon(
                // IMPORTANT: Ensure "ic_x_logo" exists in your res/drawable folder
                painter = painterResource(id = R.drawable.x_logo_800),
                contentDescription = "X Login",
                tint = Color.Unspecified // Usually X is a solid black logo
            )
        }
    }
}