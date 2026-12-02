package com.trainify.app.ui.leaderboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.trainify.app.ui.theme.*

@Composable
fun LeaderboardScreen() {
    val members = listOf(
        LeaderboardMember("Adnan", 2450, 1),
        LeaderboardMember("John Doe", 2300, 2),
        LeaderboardMember("Sarah Smith", 2150, 3),
        LeaderboardMember("Mike Ross", 1900, 4),
        LeaderboardMember("Harvey Specter", 1850, 5),
        LeaderboardMember("Rachel Zane", 1700, 6)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.statusBarsPadding())
        Text(
            text = "Leaderboard",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(vertical = 20.dp)
        )

        // Top 3 Highlight
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        ) {
            TopMemberItem(members[1], height = 120.dp) // Rank 2
            TopMemberItem(members[0], height = 150.dp, isWinner = true) // Rank 1
            TopMemberItem(members[2], height = 110.dp) // Rank 3
        }

        Spacer(modifier = Modifier.height(32.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
            itemsIndexed(members.drop(3)) { index, member ->
                LeaderboardRow(member)
            }
        }
    }
}

data class LeaderboardMember(val name: String, val points: Int, val rank: Int)

@Composable
fun TopMemberItem(member: LeaderboardMember, height: androidx.compose.ui.unit.Dp, isWinner: Boolean = false) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(if (isWinner) 80.dp else 64.dp)
                .clip(CircleShape)
                .background(if (isWinner) PrimaryRed else CardBackground)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(member.name, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Text("${member.points} pts", fontSize = 12.sp, color = TextSecondary)
        Spacer(modifier = Modifier.height(12.dp))
        Box(
            modifier = Modifier
                .width(if (isWinner) 70.dp else 60.dp)
                .height(height)
                .background(
                    brush = if (isWinner) Brush.verticalGradient(listOf(PrimaryRed, AccentPink))
                            else Brush.verticalGradient(listOf(CardBackground, Color.Black)),
                    shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)
                ),
            contentAlignment = Alignment.TopCenter
        ) {
            Text(
                text = "#${member.rank}",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Composable
fun LeaderboardRow(member: LeaderboardMember) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = member.rank.toString(),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextSecondary,
                modifier = Modifier.width(30.dp)
            )
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color.DarkGray)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = member.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "${member.points} pts",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryRed
            )
        }
    }
}
