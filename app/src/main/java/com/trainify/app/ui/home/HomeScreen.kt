package com.trainify.app.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.trainify.app.ui.theme.*
import com.trainify.app.viewmodel.UserViewModel

@Composable
fun HomeScreen(
    viewModel: UserViewModel = hiltViewModel()
) {
    val user by viewModel.currentUser.collectAsState()

    Scaffold(
        containerColor = Background,
        topBar = {
            HomeTopBar(userName = user?.name ?: "Athlete")
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(20.dp))
                ProgressSection()
                Spacer(modifier = Modifier.height(24.dp))
                DailyPlanCard()
                Spacer(modifier = Modifier.height(24.dp))
                SectionHeader("Workout Shortcuts")
                Spacer(modifier = Modifier.height(16.dp))
            }
            
            item {
                WorkoutShortcuts()
                Spacer(modifier = Modifier.height(100.dp)) // Padding for bottom nav
            }
        }
    }
}

@Composable
fun HomeTopBar(userName: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Hello $userName",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = "Let's crush your goals!",
                fontSize = 14.sp,
                color = TextSecondary
            )
        }
        IconButton(
            onClick = { },
            modifier = Modifier.background(CardBackground, RoundedCornerShape(12.dp))
        ) {
            Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = Color.White)
        }
    }
}

@Composable
fun ProgressSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(80.dp)) {
                CircularProgressIndicator(
                    progress = 0.7f,
                    modifier = Modifier.fillMaxSize(),
                    strokeWidth = 8.dp,
                    color = PrimaryRed,
                    trackColor = Color.DarkGray
                )
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("70%", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
            Spacer(modifier = Modifier.width(20.dp))
            Column {
                Text("Calories Burnt", fontSize = 14.sp, color = TextSecondary)
                Text("1,240 kcal", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Steps: 8,432 / 10,000", fontSize = 12.sp, color = AccentPink)
            }
        }
    }
}

@Composable
fun DailyPlanCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .background(
                brush = Brush.linearGradient(listOf(PrimaryRed, AccentPink)),
                shape = RoundedCornerShape(24.dp)
            )
            .padding(20.dp)
    ) {
        Column {
            Text("Today's Plan", fontSize = 16.sp, color = Color.White.copy(alpha = 0.8f))
            Text("Legs & Glutes Day", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Start Workout", color = PrimaryRed, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Spacer(modifier = Modifier.weight(1f))
        Text("See All", fontSize = 14.sp, color = PrimaryRed, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun WorkoutShortcuts() {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        items(5) {
            Card(
                modifier = Modifier.size(140.dp, 180.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = CardBackground)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .background(Color.DarkGray, RoundedCornerShape(16.dp))
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Chest Press", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("12 mins", fontSize = 12.sp, color = TextSecondary)
                }
            }
        }
    }
}
