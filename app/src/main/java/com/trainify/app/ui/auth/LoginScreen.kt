package com.trainify.app.ui.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.trainify.app.data.models.User
import com.trainify.app.ui.components.GymButton
import com.trainify.app.ui.components.GymTextField
import com.trainify.app.ui.theme.PrimaryRed
import com.trainify.app.ui.theme.TextSecondary
import com.trainify.app.viewmodel.AuthState
import com.trainify.app.viewmodel.AuthViewModel

@Composable
fun LoginScreen(
    onLoginSuccess: (User) -> Unit,
    onNavigateToRegister: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val authState by viewModel.authState.collectAsState()

    LaunchedEffect(authState) {
        if (authState is AuthState.Success) {
            onLoginSuccess((authState as AuthState.Success).user)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Welcome Back",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = "Sign in to continue",
            fontSize = 16.sp,
            color = TextSecondary,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        GymTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email"
        )
        Spacer(modifier = Modifier.height(16.dp))
        GymTextField(
            value = password,
            onValueChange = { password = it },
            label = "Password",
            isPassword = true
        )
        
        Spacer(modifier = Modifier.height(32.dp))

        GymButton(
            text = "Login",
            onClick = { viewModel.login(email, password) },
            isLoading = authState is AuthState.Loading
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            Text(text = "Don't have an account? ", color = TextSecondary)
            Text(
                text = "Register",
                color = PrimaryRed,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onNavigateToRegister() }
            )
        }

        if (authState is AuthState.Error) {
            Text(
                text = (authState as AuthState.Error).message,
                color = PrimaryRed,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}
