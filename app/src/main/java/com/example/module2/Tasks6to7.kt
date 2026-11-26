package com.example.module2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/* ЗАДАНИЕ 6 */
// Нужен файл res/drawable/circle.xml

// 1. Круг исходного размера в правом верхнем углу, чёрный фон 240x120
@Composable
fun CircleTopEnd() {
    Box(
        modifier = Modifier
            .padding(top = 36.dp)
            .size(width = 240.dp, height = 120.dp)
            .background(Color.Black)
    ) {
        Image(
            painter = painterResource(R.drawable.circle),
            contentDescription = null,
            modifier = Modifier.align(Alignment.TopEnd)
        )
    }
}

// 2. Синий фон, круг по центру, растянут по размерам, фиолетовый (colorFilter)
@Composable
fun CircleStretched() {
    Box(
        modifier = Modifier
            .padding(top = 36.dp)
            .size(width = 240.dp, height = 120.dp)
            .background(Color.Blue),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.circle),
            contentDescription = null,
            modifier = Modifier.fillMaxSize().padding(8.dp),
            contentScale = ContentScale.FillBounds,
            colorFilter = ColorFilter.tint(Color(0xFF9C27B0)),
            alpha = 0.8f
        )
    }
}

@Preview(name = "Task6-1 portrait", showSystemUi = true)
@Composable
fun CircleTopEndPreview() { CircleTopEnd() }

@Preview(name = "Task6-2 portrait", showSystemUi = true)
@Composable
fun CircleStretchedPreview() { CircleStretched() }

/* ЗАДАНИЕ 7 */
data class Contact(
    val firstName: String,
    val middleName: String,
    val lastName: String,
    val phone: String,
    val address: String
)

val contacts = listOf(
    Contact("Евгений", "Андреевич", "Лукашин", "+7 495 495 95 95",
        "г. Москва, 3-я улица Строителей, д. 25, кв. 12"),
    Contact("Василий", "Егорович", "Кузякин", "—",
        "Ивановская область, дер. Крутово, д. 4"),
    Contact("Людмила", "Прокофьевна", "Калугина", "+7 495 788 78 78",
        "г. Москва, Большая Никитская, д. 43, кв. 290")
)

// Общие 5 строк контакта
@Composable
fun ContactTexts(contact: Contact, center: Boolean = false) {
    val align = if (center) TextAlign.Center else TextAlign.Start
    Text("Имя: ${contact.firstName}", textAlign = align)
    Text("Отчество: ${contact.middleName}", textAlign = align)
    Text("Фамилия: ${contact.lastName}", textAlign = align)
    Text("Мобильный телефон: ${contact.phone}", textAlign = align)
    Text("Адрес: ${contact.address}", textAlign = align)
}

// 7.1 Один контакт в Column
@Composable
fun ContactColumn(contact: Contact) {
    Column(modifier = Modifier.fillMaxWidth().padding(top = 36.dp, start = 8.dp, end = 8.dp, bottom = 8.dp)) {
        ContactTexts(contact)
    }
}

// 7.2 Список контактов (Column с серыми карточками)
@Composable
fun ContactList() {
    Column(modifier = Modifier.fillMaxWidth().padding(top = 36.dp, start = 8.dp, end = 8.dp, bottom = 8.dp)) {
        contacts.forEach { contact ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .background(Color.LightGray)
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ContactTexts(contact, center = true)
            }
        }
    }
}

// 7.3 Контейнер Row: текст слева, иконка справа
@Composable
fun ContactRow(contact: Contact) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 36.dp, start = 8.dp, end = 8.dp, bottom = 8.dp)
            .background(Color.LightGray)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ContactTexts(contact, center = true)
        }
        Icon(
            imageVector = Icons.Filled.Star,
            contentDescription = "Избранное",
            tint = Color(0xFFFFC107)
        )
    }
}

@Preview(name = "ContactColumnPreview - portrait", showSystemUi = true)
@Composable
fun ContactColumnPreview() { ContactColumn(contacts[0]) }

@Preview(name = "ListPreview - portrait", showSystemUi = true)
@Composable
fun ContactListPreview() { ContactList() }

@Preview(name = "ContactRowPreview - portrait", showSystemUi = true)
@Composable
fun ContactRowPreview() { ContactRow(contacts[0]) }
