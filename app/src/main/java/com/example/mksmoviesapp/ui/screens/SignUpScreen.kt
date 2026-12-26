package com.example.mksmoviesapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.mksmoviesapp.ui.component.GradientTextField
import com.example.mksmoviesapp.utils.Screen
import com.example.mksmoviesapp.viewModel.MainViewModel


@Composable
fun SignUpScreen(
    navController: NavController,
    viewModel: MainViewModel
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(Color(0xFF7D5260), Color(0xFF2575FC))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 32.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(100.dp))
            Text(
                text = "Sign Up",
                style = TextStyle(
                    color = Color.White,
                    fontSize = 50.sp,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
            )
            GradientTextField(
                appValue = viewModel.userNameSignUp,
//                appErrorMSG = viewModel.userNameError,
                labelValue = "UserName",
                placeholder = "Enter user name"
            )
            Text(
                text = viewModel.userNameSignUpError.value,
                style = TextStyle(
                    color = Color.Red,
                )
            )
//            Spacer(modifier = Modifier.height(10.dp))
            GradientTextField(
                appValue = viewModel.userPasswordSignUp,
//                appErrorMSG = viewModel.userPasswordError,
                labelValue = "userPassword",
                placeholder = "Enter user password"
            )
            Text(
                text = viewModel.userPasswordSignUpError.value,
                style = TextStyle(
                    color = Color.Red,
                )
            )
//            Spacer(modifier = Modifier.height(10.dp))

            GradientTextField(
                appValue = viewModel.userConfirmPasswordSignUp,
//                appErrorMSG = viewModel.userConfirmPasswordError,
                labelValue = "userConfirmPassword",
                placeholder = "Enter user cmPassword",
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = viewModel.userConfirmPasswordSignUpError.value,
                style = TextStyle(
                    color = Color.Red,
                )
            )
//            Spacer(modifier = Modifier.height(10.dp))
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(64.dp)
            )
            Button(
                onClick = {
                    if (viewModel.inputsValidationForSignUp()) {
                        viewModel.setUserName(viewModel.userNameSignUp.value)
                        viewModel.setUserPassword(viewModel.userPasswordSignUp.value)
                        viewModel.setUserConfirmPassword(viewModel.userConfirmPasswordSignUp.value)
                        navController.navigate(route = Screen.LoginScreen.route)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .background(
                        color = colorResource(com.example.mksmoviesapp.R.color.purple_500),
                        shape = RoundedCornerShape(50.dp)
                    ),
                border = BorderStroke(
                    width = 4.dp,
                    brush = Brush.linearGradient(
                        colors = listOf(
                            colorResource(com.example.mksmoviesapp.R.color.purple_200),
                            colorResource(com.example.mksmoviesapp.R.color.blue)
                        )
                    )
                )
            ) {
                Text(
                    text = "Sing up",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            )
            Text(
                text = "Already have an account?",
                fontSize = 16.sp,
                color = Color.White,
                modifier = Modifier.clickable {
                    navController.navigate(route = Screen.LoginScreen.route)

                }
            )
        }
    }
}