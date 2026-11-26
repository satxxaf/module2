package com.example.module2

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

/* ЗАДАНИЕ 8 */
private val primaryColor = Color(0xFF415F91)
private val secondaryColor = Color(0xFF565F71)

@Composable
fun WaterTracker() {
    var waterCount by rememberSaveable { mutableIntStateOf(0) }   // выпито за день, мл
    var streakDays by rememberSaveable { mutableIntStateOf(0) }   // дней подряд >= 1500 мл

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )
        Spacer(modifier = Modifier.height(48.dp))
        Text(
            text = "$waterCount мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
            onClick = { waterCount += 250 }
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
            onClick = {
                if (waterCount >= 1500) streakDays++ else streakDays = 0
                waterCount = 0
            }
        ) {
            Text(text = "Завершить день", fontSize = 18.sp, color = Color.White)
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Дней подряд (1500 мл и больше): $streakDays",
            fontSize = 18.sp,
            color = secondaryColor
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun WaterTrackerPreview() { WaterTracker() }

/* ЗАДАНИЕ 10 */
data class Cart(val products: List<Product>)

data class Product(
    val id: Int,
    val name: String,
    val price: Int
)

@Composable
fun ShoppingCartScreen() {
    val context = LocalContext.current
    var products by remember {
        mutableStateOf(
            listOf(
                Product(0, "Товар #1", 100),
                Product(1, "Товар #2", 150),
                Product(2, "Товар #3", 56)
            )
        )
    }
    // Сумма ВЫЧИСЛЯЕТСЯ из состояния, а не накапливается в поле Activity
    val totalSum = products.sumOf { it.price }

    Column(modifier = Modifier.padding(top = 36.dp, start = 8.dp, end = 8.dp, bottom = 8.dp)) {
        products.forEach { product ->
            Text(text = "${product.name} - ${product.price} рублей")
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = "Товаров на сумму: $totalSum рублей")

        AddProductSection(
            onAdd = {
                val newList = products + Product(
                    id = products.size,
                    name = "Товар #${products.size + 1}",
                    price = Random.nextInt(0, 100)
                )
                products = newList
                // Toast — только в обработчике нажатия, а не во время композиции
                if (newList.sumOf { it.price } > 500) {
                    Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
                }
            }
        )
        RemoveProductSection(
            visible = products.isNotEmpty(),
            onRemove = { products = products.dropLast(1) }
        )
    }
}

@Composable
fun AddProductSection(onAdd: () -> Unit) {
    Button(onClick = onAdd) { Text(text = "Добавить товар") }
}

@Composable
fun RemoveProductSection(visible: Boolean, onRemove: () -> Unit) {
    if (visible) {
        Button(onClick = onRemove) { Text(text = "Удалить товар") }
    }
}

@Preview(showSystemUi = true)
@Composable
fun ShoppingCartPreview() { ShoppingCartScreen() }
