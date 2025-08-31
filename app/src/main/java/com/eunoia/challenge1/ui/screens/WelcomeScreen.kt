package com.eunoia.challenge1.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eunoia.challenge1.R
import com.eunoia.challenge1.ui.theme.Challenge1Theme
import com.eunoia.challenge1.ui.theme.Poppins

@Composable
fun WelcomeScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp), // padding general para que no se pegue a los bordes.
        horizontalAlignment = Alignment.CenterHorizontally,

        ) {
        Image(
            painter = painterResource(id = R.drawable.welcome_image),
            contentDescription = "Una persona trabajando en su laptop",
            modifier = Modifier.fillMaxSize(0.6f).align(Alignment.CenterHorizontally).height(180.dp) // ocupa el 90% del espacio vertical.
        )

        Text(
            text = "Discover  Your\nDream Job Here",
            fontSize = 35.sp,
            fontWeight = FontWeight.SemiBold, // Para hacerlo negrita
            lineHeight = 45.sp,//para serpar la primera oracion de la de abajo
            textAlign = TextAlign.Center, // Para centrar el texto
            modifier = Modifier.padding(top = 24.dp).fillMaxWidth(), //  un poco de espacio arriba.
            color = colorResource(id = R.color.blueText) // el color que cree de figma

        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = "Explore all the existing job roles based on your interest and study major",
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            style = androidx.compose.ui.text.TextStyle(
                fontFamily = Poppins,               //
                fontWeight = FontWeight.Normal,     // 400
                fontSize = 14.sp,
                lineHeight = 14.sp,                 // 100%
                letterSpacing = 0.sp,
                textAlign = TextAlign.Center,
                color = colorResource(id = R.color.greySubt)
            ),
            maxLines = 2,
            softWrap = true
        )

        // Un espacio vacío para empujar los botones hacia abajo.
        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Botón de "Login"
            Button(
                onClick = { /* TODO: me falta hacer la acción del botón Login */ },
                modifier = Modifier
                    .width(160.dp)   // ancho fijo
                    .height(60.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.blueText),
                    contentColor = colorResource(id = R.color.white)

                ),
                contentPadding = PaddingValues(20.dp,15.dp),
                shape = RoundedCornerShape(10.dp)

            )


            {
                Text("Login",fontWeight= FontWeight.SemiBold)


            }
            Spacer(modifier = Modifier.width(16.dp))

            // Botón de "Register"
            TextButton(
                onClick = { /* TODO: acción del botón Register */ },
                modifier = Modifier.weight(1f)
            ) {
                Text("Register",fontWeight= FontWeight.SemiBold, color = colorResource(id=R.color.black))
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true) // showSystemUi = muestra status bar y nav bar
@Composable
fun WelcomeScreenPreview() {
    Challenge1Theme {
        WelcomeScreen() //
    }
}