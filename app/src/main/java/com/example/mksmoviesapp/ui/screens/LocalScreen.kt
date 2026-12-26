package com.example.mksmoviesapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VideoStable
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun LocalScreen(
//    navController: NavHostController,
//    viewModel: MainViewModel
){
//    val isLoading = rememberSaveable { mutableStateOf(false) }
//    val popularMoviesResponse by viewModel.popularMoviesResponse.observeAsState()
//    var moviesList by remember { mutableStateOf<List<MoviesList>>(emptyList()) }

//    var expanded by remember { mutableStateOf(false) }
//    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
//    val scope = rememberCoroutineScope()
//    val snackBarHostState = remember { SnackbarHostState() }

//    DisposableEffect(key1 = Unit) {
//        viewModel.getPopularMovies()
//        onDispose {
//            viewModel.popularMoviesResponse.value = null
//        }
//    }
//    LaunchedEffect(key1 = popularMoviesResponse) {
//        popularMoviesResponse?.let { apiResult ->
//            when (apiResult) {
//                is NetworkResult.Success -> {
//                    isLoading.value = false
//                    if (!apiResult.networkData.isNullOrEmpty()) {
//                        moviesList = apiResult.networkData
//                        Log.d("popular_movies_data", Gson().toJson(moviesList))
//                    }
//                }
//                is NetworkResult.Error -> {
//                    isLoading.value = false
//                }
//                is NetworkResult.Loading -> {
//                    isLoading.value = true
//                }
//            }
//        }
//    }
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color.Black)
//    ) {
//        MainLayout(popularMoviesRes = moviesList, isLoading = isLoading.value)
//    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Icon(
            imageVector = Icons.Default.VideoStable,
            contentDescription = "Profile",
            tint = Color(0xFF0F9D58)
        )
        Text(text = "LocalScreen", color = Color.Black)
    }

}