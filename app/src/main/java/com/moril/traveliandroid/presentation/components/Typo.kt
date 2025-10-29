package com.moril.traveliandroid.presentation.components
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

@Composable
fun Typo(
    text: String,
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 16.sp,
    fontWeight: FontWeight? = null,
    color: Color = Color.Black,
    textAlign: TextAlign = TextAlign.Start,
    maxLines: Int = Int.MAX_VALUE,
    lineHeight: TextUnit = TextUnit.Unspecified
) {
    Text(
        text = text,
        fontSize = fontSize,
        fontWeight = fontWeight,
        color = color,
        modifier = modifier,
        textAlign = textAlign,
        maxLines = maxLines,
        lineHeight = lineHeight
    )
}

// Variantes predefinidas para diferentes tipos de texto
@Composable
fun HeadingLarge(
    text: String,
    modifier: Modifier = Modifier.fillMaxWidth(),
    color: Color = Color.Black,
    textAlign: TextAlign = TextAlign.Start
) {
    Typo(
        text = text,
        modifier = modifier,
        fontSize = 32.sp,
        fontWeight = FontWeight.Bold,
        color = color,
        textAlign = textAlign
    )
}

@Composable
fun HeadingMedium(
    text: String,
    modifier: Modifier = Modifier.fillMaxWidth(),
    color: Color = Color.Black,
    textAlign: TextAlign = TextAlign.Start
) {
    Typo(
        text = text,
        modifier = modifier,
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = color,
        textAlign = textAlign
    )
}

@Composable
fun HeadingSmall(
    text: String,
    modifier: Modifier = Modifier.fillMaxWidth(),
    color: Color = Color.Black,
    textAlign: TextAlign = TextAlign.Start
) {
    Typo(
        text = text,
        modifier = modifier,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = color,
        textAlign = textAlign
    )
}

@Composable
fun BodyLarge(
    text: String,
    modifier: Modifier = Modifier.fillMaxWidth(),
    color: Color = Color.Black,
    textAlign: TextAlign = TextAlign.Start,
    lineHeight: TextUnit = 24.sp,
    fontWeight: FontWeight = FontWeight.Normal
) {
    Typo(
        text = text,
        modifier = modifier,
        fontSize = 16.sp,
        fontWeight = fontWeight,
        color = color,
        textAlign = textAlign,
        lineHeight = lineHeight
    )
}

@Composable
fun BodyMedium(
    text: String,
    modifier: Modifier = Modifier.fillMaxWidth(),
    color: Color = Color.Gray,
    textAlign: TextAlign = TextAlign.Start,
    lineHeight: TextUnit = 20.sp
) {
    Typo(
        text = text,
        modifier = modifier,
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
        color = color,
        textAlign = textAlign,
        lineHeight = lineHeight
    )
}

@Composable
fun Caption(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Gray,
    textAlign: TextAlign = TextAlign.Start
) {
    Typo(
        text = text,
        modifier = modifier,
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal,
        color = color,
        textAlign = textAlign
    )
}
