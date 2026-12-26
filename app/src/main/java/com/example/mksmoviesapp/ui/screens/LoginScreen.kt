package com.example.mksmoviesapp.ui.screens


import android.Manifest
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import com.example.mksmoviesapp.R
import com.example.mksmoviesapp.ui.component.GradientTextField
import com.example.mksmoviesapp.utils.Screen
import com.example.mksmoviesapp.viewModel.MainViewModel


@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: MainViewModel
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    val permissionsToRequest = arrayOf(
        Manifest.permission.CAMERA,
        Manifest.permission.RECORD_AUDIO,
        Manifest.permission.READ_EXTERNAL_STORAGE,
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION
    )
    var permissionsGranted by remember {
        mutableStateOf(
            permissionsToRequest.all {
                ContextCompat.checkSelfPermission(context, it) == PackageManager.PERMISSION_GRANTED
            }
        )
    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissionsMap ->
        permissionsGranted = permissionsMap.values.all { it }
    }

    LaunchedEffect( Unit) {
       launcher.launch(permissionsToRequest)
    }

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
                text = "Log in",
                style = TextStyle(
                    color = Color.White,
                    fontSize = 50.sp,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(128.dp))
            GradientTextField(
                appValue = viewModel.userNameLogin,
                labelValue = "userName",
                placeholder = "Enter user name"
            )
            Text(
                text = viewModel.userNameLoginError.value,
                style = TextStyle(
                    color = Color.Red,
                )
            )
            GradientTextField(
                appValue =viewModel.userPasswordLogin,
                labelValue = "UserPassword",
                placeholder = "Enter user password"

            )
            Text(
                text = viewModel.userPasswordLoginError.value,
                style = TextStyle(
                    color = Color.Red,
                )
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Forget your password?",
                style = TextStyle(
                    color = Color.White,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {

                    }
            )
            Spacer(modifier = Modifier.height(64.dp))
            Button(
                onClick = {
                    val storedName = viewModel.getUserName()
                    val storedPassword = viewModel.getUserPassword()

                    if (viewModel.inputsValidationForLogin()) {
                        if (viewModel.userNameLogin.value==storedName && viewModel.userPasswordLogin.value==storedPassword){
                            navController.navigate(route = Screen.DashBordScreen.route)
                        }else{
                            Toast.makeText(context, "Invalid username or password",
                                Toast.LENGTH_LONG).show()
                        }
                    }
                },
                modifier = Modifier
                    .height(60.dp)
                    .fillMaxWidth()
                    .background(
                        color = colorResource(R.color.purple_500),
                        shape = RoundedCornerShape(50.dp)
                    ),
                border = BorderStroke(
                    width = 4.dp,
                    brush = Brush.linearGradient(
                        colors = listOf(
                            colorResource(R.color.purple_200),
                            colorResource(R.color.blue)
                        )
                    )
                )
            ) {
                Text(
                    text = "Login",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(18.dp))
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Text(
                    text = "Don't have an account?",
                    fontSize = 16.sp,
                    color = Color.White
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Sign Up",
                    fontSize = 16.sp,
                    color = Color.Green,
                    modifier = Modifier.clickable {
                        navController.navigate(route = Screen.SignUpScreen.route)
                    }
                )
            }
        }
    }
}







@Composable
fun MultiplePermissionsScreen() {
    val context = LocalContext.current
    val permissionsToRequest = arrayOf(
        Manifest.permission.CAMERA,
        Manifest.permission.RECORD_AUDIO,
        Manifest.permission.READ_EXTERNAL_STORAGE
    )

    var permissionsGranted by remember {
        mutableStateOf(
            permissionsToRequest.all {
                ContextCompat.checkSelfPermission(context, it) == PackageManager.PERMISSION_GRANTED
            }
        )
    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissionsMap ->
        permissionsGranted = permissionsMap.values.all { it }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (permissionsGranted) {
            Text("All permissions granted ✅")
        } else {
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                launcher.launch(permissionsToRequest)
            }) {
                Text("Grant Permissions")
            }
        }
    }
}

