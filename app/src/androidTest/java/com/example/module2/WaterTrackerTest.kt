package com.example.module2

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

/* ЗАДАНИЕ 9 */
class WaterTrackerTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private fun addWater(times: Int) {
        repeat(times) {
            composeTestRule.onNodeWithText("+250 мл").performClick()
        }
    }

    // 1) Кнопка добавления жидкости есть и работает
    @Test
    fun addButton_increasesWaterBy250() {
        composeTestRule.setContent { WaterTracker() }

        composeTestRule.onNodeWithText("+250 мл").assertExists()
        composeTestRule.onNodeWithText("0 мл").assertExists()

        composeTestRule.onNodeWithText("+250 мл").performClick()
        composeTestRule.onNodeWithText("250 мл").assertExists()

        composeTestRule.onNodeWithText("+250 мл").performClick()
        composeTestRule.onNodeWithText("500 мл").assertExists()
    }

    // 2) Кнопка «Завершить день» есть и сбрасывает счётчик
    @Test
    fun finishDayButton_resetsWaterCount() {
        composeTestRule.setContent { WaterTracker() }

        composeTestRule.onNodeWithText("Завершить день").assertExists()

        addWater(2)
        composeTestRule.onNodeWithText("500 мл").assertExists()

        composeTestRule.onNodeWithText("Завершить день").performClick()
        composeTestRule.onNodeWithText("0 мл").assertExists()
    }

    // 3) Текст со счётчиком дней подряд
    @Test
    fun streakText_isCorrect() {
        composeTestRule.setContent { WaterTracker() }

        composeTestRule.onNodeWithText("Дней подряд (1500 мл и больше): 0").assertExists()

        addWater(6)
        composeTestRule.onNodeWithText("Завершить день").performClick()
        composeTestRule.onNodeWithText("Дней подряд (1500 мл и больше): 1").assertExists()

        addWater(6)
        composeTestRule.onNodeWithText("Завершить день").performClick()
        composeTestRule.onNodeWithText("Дней подряд (1500 мл и больше): 2").assertExists()

        addWater(2)
        composeTestRule.onNodeWithText("Завершить день").performClick()
        composeTestRule.onNodeWithText("Дней подряд (1500 мл и больше): 0").assertExists()
    }
}
