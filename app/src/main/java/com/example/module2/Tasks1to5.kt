package com.example.module2

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/* ЗАДАНИЕ 1 */
@Composable
fun Hello(name: String?, modifier: Modifier = Modifier) {
    Text(
        text = if (name != null) "Привет, $name!" else "Имя не задано",
        modifier = modifier
    )
}

@Preview(showBackground = true, name = "Hello с именем")
@Composable
fun HelloNamePreview() {
    Hello("Хусрав")
}

@Preview(showBackground = true, name = "Hello с null")
@Composable
fun HelloNullPreview() {
    Hello(null)
}

/* ЗАДАНИЕ 2 */
// Три макета предпросмотра с системным UI
@Preview(
    name = "portrait", showSystemUi = true,
    device = "spec:width=411dp,height=891dp"
)
@Preview(
    name = "landscape", showSystemUi = true,
    device = "spec:width=891dp,height=411dp"
)
@Preview(
    name = "round", showSystemUi = true, showBackground = true,
    backgroundColor = 0xFFFFFF00,
    device = "spec:width=200dp,height=200dp,isRound=true"
)
@Composable
fun HelloPreview() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Hello(name = "Хусрав")
    }
}


/* ЗАДАНИЕ 3 */
// Строка jetpack_description должна быть в res/values/strings.xml

// Вариант 1: зелёный, 16sp, курсив, по центру
@Composable
fun TextVariant1() {
    Text(
        text = stringResource(R.string.jetpack_description),
        color = Color.Green,
        fontSize = 16.sp,
        fontStyle = FontStyle.Italic,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
}

// Вариант 2: одна строка + многоточие
@Composable
fun TextVariant2() {
    Text(
        text = stringResource(R.string.jetpack_description),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
    )
}

// Вариант 3: отступ первой строки 48sp, 24sp, чёрный, зелёный фон, подчёркнутый
@Composable
fun TextVariant3() {
    Text(
        text = stringResource(R.string.jetpack_description),
        fontSize = 24.sp,
        color = Color.Black,
        textDecoration = TextDecoration.Underline,
        style = TextStyle(textIndent = TextIndent(firstLine = 48.sp)),
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Green)
    )
}

@Preview(showBackground = true, name = "Вариант 1")
@Composable
fun TextVariant1Preview() { TextVariant1() }

@Preview(showBackground = true, name = "Вариант 2")
@Composable
fun TextVariant2Preview() { TextVariant2() }

@Preview(showBackground = true, name = "Вариант 3")
@Composable
fun TextVariant3Preview() { TextVariant3() }

/* ЗАДАНИЕ 4 */
@Composable
fun StyledButton() {
    Button(
        onClick = { },
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 36.dp, start = 16.dp, end = 16.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, Color.Gray),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.LightGray,
            contentColor = Color.Black
        )
    ) {
        Text("Нажми на меня")
    }
}

@Preview(name = "ButtonPreview - portrait", showSystemUi = true)
@Composable
fun ButtonPreview() { StyledButton() }

/* ЗАДАНИЕ 5 */
@Composable
fun InitialsContainer() {
    Box(
        modifier = Modifier
            .padding(top = 36.dp)
            .fillMaxWidth()
            .height(100.dp)
            .background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .padding(vertical = 16.dp)   // вертикальные отступы 16dp
                .fillMaxHeight()             // круг на всю доступную высоту
                .aspectRatio(1f)             // ширина = высота
                .clip(CircleShape)
                .background(Color(0xFFFF5722)),
            contentAlignment = Alignment.Center
        ) {
            Text("АБ")
        }
    }
}

@Preview(name = "Task5Preview - portrait", showSystemUi = true)
@Composable
fun Task5Preview() { InitialsContainer() }
