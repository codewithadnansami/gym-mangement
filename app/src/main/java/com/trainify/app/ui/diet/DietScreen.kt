package com.trainify.app.ui.diet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.trainify.app.ui.theme.Background
import com.trainify.app.ui.theme.CardBackground
import com.trainify.app.ui.theme.PrimaryRed
import com.trainify.app.ui.theme.TextSecondary

@Composable
fun DietScreen() {
    var selectedGoal by remember { mutableStateOf("Weight Loss") }
    val goals = listOf("Weight Loss", "Muscle Gain", "Maintenance")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.statusBarsPadding())
        Text(
            text = "Nutrition Plan",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(vertical = 20.dp)
        )

        // Goal Selector
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            goals.forEach { goal ->
                FilterChip(
                    selected = selectedGoal == goal,
                    onClick = { selectedGoal = goal },
                    label = { Text(goal) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PrimaryRed,
                        selectedLabelColor = Color.White,
                        labelColor = TextSecondary,
                        containerColor = CardBackground
                    ),
                    border = null
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        val meals = listOf(
            MealItem("Breakfast", "Oatmeal with berries", "420 kcal", "08:00 AM"),
            MealItem("Lunch", "Grilled Chicken Salad", "550 kcal", "01:00 PM"),
            MealItem("Snack", "Greek Yogurt", "150 kcal", "04:30 PM"),
            MealItem("Dinner", "Salmon with Quinoa", "600 kcal", "08:00 PM")
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
            items(meals) { meal ->
                MealCard(meal)
            }
        }
    }
}

data class MealItem(val name: String, val desc: String, val calories: String, val time: String)

@Composable
fun MealCard(meal: MealItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Row(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(meal.name, fontSize = 14.sp, color = PrimaryRed, fontWeight = FontWeight.Bold)
                Text(meal.desc, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Spacer(modifier = Modifier.height(4.dp))
                Text(meal.time, fontSize = 12.sp, color = TextSecondary)
            }
            Text(meal.calories, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
}
