package com.example.mksmoviesapp.ui.screens

import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.mksmoviesapp.R
import com.example.mksmoviesapp.model.PopularPersonList
import com.example.mksmoviesapp.utils.NetworkResult
import com.example.mksmoviesapp.viewModel.MainViewModel
import com.google.gson.Gson
import kotlinx.coroutines.launch

@Composable
fun PersonsDetailScreen(popularPersons: PopularPersonList?, viewModel: MainViewModel) {
    val isLoading = rememberSaveable { mutableStateOf(false) }
    val popularPersonResponse by viewModel.popularPersonResponse.observeAsState()
    var personList by remember { mutableStateOf<List<PopularPersonList>>(emptyList()) }
    var currentPopularPerson by remember(popularPersons) { mutableStateOf(popularPersons) }
    var expanded by rememberSaveable { mutableStateOf(false) }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val isInMyList by remember(popularPersons?.id) { viewModel.isPersonInMyList(popularPersons?.id) }
        .observeAsState(false)

    DisposableEffect(key1 = Unit) {
        viewModel.getPopularPersons()
        onDispose {
            viewModel.popularPersonResponse.value = null
        }
    }

    LaunchedEffect(key1 = popularPersonResponse) {
        popularPersonResponse?.let { apiResult ->
            when (apiResult) {
                is NetworkResult.Success -> {
                    isLoading.value = false
                    if (!apiResult.networkData.isNullOrEmpty()) {
                        personList = apiResult.networkData
                        Log.d("popular_movies_data", Gson().toJson(personList))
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

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 40.dp, start = 5.dp, end = 5.dp)
        ) {
            popularPersons?.let {
                ElevatedCard(
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 2.dp,
                        pressedElevation = 2.dp,
                    ),
                    shape = RoundedCornerShape(5.dp)
                ) {
                    AsyncImage(
                        model = "https://image.tmdb.org/t/p/w500" + it.profile_path,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp),
                        contentScale = ContentScale.Crop
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { expanded = !expanded }
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            it.name ?: "",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White
                        )
                        Text("Release Date " + it.gender, color = Color.White)
                    }
                    IconButton(onClick = { expanded = !expanded }) {
                        Icon(
                            imageVector = if (expanded) Icons.Filled.KeyboardArrowUp
                            else Icons.Filled.KeyboardArrowDown,
                            contentDescription = if (expanded) "Collapse" else "Expand",
                            tint = Color.White
                        )
                    }
                }

                AnimatedVisibility(
                    visible = expanded,
                    enter = expandVertically() + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                ) {
                    Text(
                        it.name ?: "No overview available",
                        fontSize = 14.sp,
                        color = Color.White,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp)),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        IconButton(onClick = {
                            viewModel.togglePersonMyList(it, isInMyList)
                        }) {
                            Icon(Icons.Filled.Add, null, tint = Color.White)
                        }
                        Text("My List", color = Color.White)
                    }
                    Column {
                        IconButton(onClick = { }) {
                            Icon(
                                ImageVector.vectorResource(R.drawable.outline_download_2_24),
                                null, tint = Color.White
                            )
                        }
                        Text("Download", color = Color.White)
                    }
                    Column {
                        IconButton(onClick = { }) {
                            Icon(
                                ImageVector.vectorResource(R.drawable.outline_share_24),
                                null, tint = Color.White
                            )
                        }
                        Text("Share", color = Color.White)
                    }
                }

                HorizontalDivider(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.Gray
                )
            }

            // Popular movies list, below the divider
            LazyColumn(state = listState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(bottom = 140.dp)
            ) {
                item {
                    MainPopularPersonLayout(
                        popularPersonRes = personList,
                        isLoading=isLoading.value,
                        onPersonsClick = { clicked ->
                            currentPopularPerson = clicked
                            viewModel.selectedPopularPersons = clicked
                            expanded = false
                            scope.launch { listState.animateScrollToItem(0) }

//                            navController.navigate(route = Screen.MoviesDetailScreen.route)
                        }
                    )
                }
            }
        }
    }


}