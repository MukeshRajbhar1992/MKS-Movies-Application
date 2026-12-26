package com.example.mksmoviesapp.ui.screens

import android.util.Log
import androidx.compose.foundation.background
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
import com.example.mksmoviesapp.model.TvShowsList
import com.example.mksmoviesapp.utils.NetworkResult
import com.example.mksmoviesapp.utils.Screen
import com.example.mksmoviesapp.viewModel.MainViewModel
import com.google.gson.Gson

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TvShowsExpandableScreen(viewModel: MainViewModel,navController: NavController){

    val isLoading = rememberSaveable { mutableStateOf(false) }
    val popularTvShowsResponse by viewModel.popularTvShowsResponse.observeAsState()
    var tvShowsList by remember { mutableStateOf<List<TvShowsList>>(emptyList()) }

    DisposableEffect(key1 = Unit) {
        viewModel.getPopularTvShows()
        onDispose {
            viewModel.popularTvShowsResponse.value = null
        }
    }

    LaunchedEffect(key1 = popularTvShowsResponse) {
        popularTvShowsResponse?.let { apiResult ->
            when (apiResult) {
                is NetworkResult.Success -> {
                    isLoading.value = false
                    if (!apiResult.networkData.isNullOrEmpty()) {
                        tvShowsList = apiResult.networkData
                        Log.d("popular_movies_data", Gson().toJson(tvShowsList))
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
                    Text("Popular TvShows")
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
                MainPopularTvShowsLayout(
                    popularTvShowsRes = tvShowsList,
                    isLoading=isLoading.value,
                    onTvShowsClick = { tvShows->
                        viewModel.selectedTvShows =tvShows
                        navController.navigate(route = Screen.TvShowsDetailScreen.route)


                    }

                )

            }
        }
    }




}