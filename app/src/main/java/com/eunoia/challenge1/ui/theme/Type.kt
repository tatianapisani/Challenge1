package com.eunoia.challenge1.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.eunoia.challenge1.R

// 1) Definí la familia Poppins con los pesos que copiaste
val Poppins = FontFamily(
    Font(R.font.poppins_regular, FontWeight.Normal),   // 400
    Font(R.font.poppins_semibold, FontWeight.SemiBold) // 600

)

// 2) Tipografía global de la app usando Poppins
val AppTypography = Typography(
    // Ejemplos base; podés sumar más estilos si querés
    bodyMedium = TextStyle(            // para párrafos
        fontFamily = Poppins,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp
    ),
    titleLarge = TextStyle(            // para títulos grandes (como tu “Discover…”)
        fontFamily = Poppins,
        fontWeight = FontWeight.SemiBold,
        fontSize = 35.sp,
        lineHeight = 38.sp,
        letterSpacing = 0.sp
    ),
    labelLarge = TextStyle(            // para botones (“Login”)
        fontFamily = Poppins,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.sp
    )
)
