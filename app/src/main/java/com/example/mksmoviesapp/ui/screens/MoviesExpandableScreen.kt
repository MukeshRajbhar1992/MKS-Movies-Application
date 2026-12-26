package com.example.mksmoviesapp.ui.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.mksmoviesapp.model.MoviesList
import com.example.mksmoviesapp.utils.NetworkResult
import com.example.mksmoviesapp.utils.Screen
import com.example.mksmoviesapp.viewModel.MainViewModel
import com.google.gson.Gson

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoviesExpandableScreen(viewModel: MainViewModel,navController: NavController) {

    val isLoading = rememberSaveable { mutableStateOf(false) }
    val popularMoviesResponse by viewModel.popularMoviesResponse.observeAsState()
    var moviesList by remember { mutableStateOf<List<MoviesList>>(emptyList()) }

    DisposableEffect(key1 = Unit) {
        viewModel.getPopularMovies()
        onDispose {
            viewModel.popularMoviesResponse.value = null
        }
    }

    LaunchedEffect(key1 = popularMoviesResponse) {
        popularMoviesResponse?.let { apiResult ->
            when (apiResult) {
                is NetworkResult.Success -> {
                    isLoading.value = false
                    if (!apiResult.networkData.isNullOrEmpty()) {
                        moviesList = apiResult.networkData
                        Log.d("popular_movies_data", Gson().toJson(moviesList))
                    }
                }

                is NetworkResult.Error -> {
                    isLoading.value = false
                }

                is NetworkResult.Loading -> {
                    isLoading.value = true
                }
            }
        }
    }


    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                title = {
                    Text("Popular Movies")
                },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigate(route = Screen.DashBordScreen.route)

                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .wrapContentSize(Alignment.Center)
                .background(Color.Black)
                .padding(bottom = 140.dp)
        ) {
            item {

                MainPopularMoviesLayout(
                    popularMoviesRes = moviesList,
                    isLoading = isLoading.value,
                    onMovieClick = { movie ->
                        viewModel.selectedMovie = movie
                        navController.navigate(route = Screen.MoviesDetailScreen.route)
                    }
                )

            }
        }
    }
}