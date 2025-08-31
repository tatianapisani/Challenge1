package com.eunoia.challenge1.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eunoia.challenge1.R
import com.eunoia.challenge1.ui.theme.Challenge1Theme
@Composable
fun RegisterScreen(modifier: Modifier = Modifier) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var pass2 by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(0.3f))

        Text(
            text = "Create Account",
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            color = colorResource(id = R.color.blueText)
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Create an account so you can explore all the existing jobs",
            fontSize = 14.sp,
            lineHeight = 14.sp,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(32.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = { Text("Email", color = colorResource(id = R.color.greySubt)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = colorResource(id = R.color.fondo),
                unfocusedContainerColor = colorResource(id = R.color.fondo)
            )
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            placeholder = { Text("Password", color = colorResource(id = R.color.greySubt)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = colorResource(id = R.color.fondo),
                unfocusedContainerColor = colorResource(id = R.color.fondo)
            )
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = pass2,
            onValueChange = { pass2 = it },
            placeholder = { Text("Confirm Password", color = colorResource(id = R.color.greySubt)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = colorResource(id = R.color.fondo),
                unfocusedContainerColor = colorResource(id = R.color.fondo)
            )
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = { /* TODO: sign up */ },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.blueText)
            ),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(
                text = "Sign up",
                color = colorResource(id = R.color.white),
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Already have an account",
            color = colorResource(id = R.color.greySubt),
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            modifier = Modifier.clickable { /* TODO: ir a Login */ }
        )

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Or continue with",
            color = colorResource(id = R.color.blueText),
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SocialIcon(R.drawable.ic_google)
            SocialIcon(R.drawable.ic_facebook)
            SocialIcon(R.drawable.ic_apple)
        }

        Spacer(Modifier.weight(0.5f))
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RegisterScreenPreview() {
    Challenge1Theme { RegisterScreen() }
}
