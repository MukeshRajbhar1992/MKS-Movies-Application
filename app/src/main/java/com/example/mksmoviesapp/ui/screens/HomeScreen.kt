package com.example.mksmoviesapp.ui.screens

import android.annotation.SuppressLint
import android.app.Activity
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.mksmoviesapp.R
import com.example.mksmoviesapp.model.MoviesList
import com.example.mksmoviesapp.model.PopularPersonList
import com.example.mksmoviesapp.model.TvShowsList
import com.example.mksmoviesapp.utils.NetworkResult
import com.example.mksmoviesapp.utils.Screen
import com.example.mksmoviesapp.viewModel.MainViewModel
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.gson.Gson
import kotlinx.coroutines.delay

@SuppressLint("ShowToast")
@Composable
fun HomeScreen(navControllerP: NavHostController,viewModel: MainViewModel,dashboardNavController: NavHostController) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    val isLoading = rememberSaveable { mutableStateOf(false) }
    val popularMoviesResponse by viewModel.popularMoviesResponse.observeAsState()
    var moviesList by remember { mutableStateOf<List<MoviesList>>(emptyList()) }
    val popularTvShowsResponse by viewModel.popularTvShowsResponse.observeAsState()
    val popularPersonResponse by viewModel.popularPersonResponse.observeAsState()
    var tvShowsList by remember { mutableStateOf<List<TvShowsList>>(emptyList()) }
    var personList by remember { mutableStateOf<List<PopularPersonList>>(emptyList()) }


    val view = LocalView.current
    if (!view.isInEditMode) {
        val window = (view.context as Activity).window
        SideEffect {
            window.navigationBarColor = android.graphics.Color.parseColor("#0E0E0E")
        }
    }

    DisposableEffect(key1 = Unit) {
        viewModel.getPopularMovies()
        viewModel.getPopularTvShows()
        viewModel.getPopularPersons()
        onDispose {
            viewModel.popularMoviesResponse.value = null
            viewModel.popularTvShowsResponse.value = null
            viewModel.popularPersonResponse.value = null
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

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
            .background(Color.Black)
            .padding(bottom = 140.dp)
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .border(width = 0.1.dp, color = Color.DarkGray, shape = RectangleShape)
            ) {
                BannerAdView()
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {
                PagerScreenListMoviesLayout()
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween

            ) {
                Text(
                    text = "Watching Continue",
                    style = TextStyle(
                        color = Color.White,
                        fontSize = 16.sp,
                        textAlign = TextAlign.Left
                    )
                )
//                Icon(
//                    imageVector = Icons.Filled.ChevronRight,
//                    contentDescription = "My icon",
//                    tint = Color.White,
//                    modifier = Modifier
//                        .clickable(
//                            interactionSource = remember { MutableInteractionSource() },
//                            indication = ripple(bounded = false, radius = 20.dp)
//                        ) {
//
//
//                        }
//                )

            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {
                WatchingContinueMoviesLayout(
                    watchingContinueMoviesRes = moviesList,
                    isLoading = isLoading.value
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween

            ) {
                Text(
                    text = "Popular Movies",
                    style = TextStyle(
                        color = Color.White,
                        fontSize = 16.sp,
                        textAlign = TextAlign.Left
                    )
                )
                Icon(
                    imageVector = Icons.Filled.ChevronRight,
                    contentDescription = "My icon",
                    tint = Color.White,
                    modifier = Modifier
                        .padding(end = 10.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = ripple(bounded = false, radius = 20.dp)
                        ) {
                            dashboardNavController.navigate(route = Screen.MoviesExpandableScreen.route)

                        }
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(520.dp)
            ) {
                MainPopularMoviesLayout(
                    popularMoviesRes = moviesList,
                    isLoading = isLoading.value,
                    onMovieClick = { movie ->
                        viewModel.selectedMovie = movie
                        dashboardNavController.navigate(route = Screen.MoviesDetailScreen.route)
                    }
                    )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween

            ) {
                Text(
                    text = "Popular TvShows",
                    style = TextStyle(
                        color = Color.White,
                        fontSize = 16.sp,
                        textAlign = TextAlign.Left
                    )
                )
                Icon(
                    imageVector = Icons.Filled.ChevronRight,
                    contentDescription = "My icon",
                    tint = Color.White,
                    modifier = Modifier
                        .padding(end = 10.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = ripple(bounded = false, radius = 20.dp)
                        ) {
                            dashboardNavController.navigate(route = Screen.TvShowsExpandableScreen.route)
                        }

                )

            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(520.dp)
            ) {
                MainPopularTvShowsLayout(
                    popularTvShowsRes = tvShowsList,
                    isLoading = isLoading.value,
                    onTvShowsClick = { tvShows->
                        viewModel.selectedTvShows = tvShows
                        dashboardNavController.navigate(route = Screen.TvShowsDetailScreen.route)

                    }

                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween

            ) {
                Text(
                    text = "Popular Person",
                    style = TextStyle(
                        color = Color.White,
                        fontSize = 16.sp,
                        textAlign = TextAlign.Left
                    )
                )
                Icon(
                    imageVector = Icons.Filled.ChevronRight,
                    contentDescription = "My icon",
                    tint = Color.White,
                    modifier = Modifier
                        .padding(end = 10.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = ripple(bounded = false, radius = 20.dp)
                        ) {
                            dashboardNavController.navigate(route = Screen.PersonExpandableScreen.route)
                        }

                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(520.dp)
            ) {

                MainPopularPersonLayout(
                    popularPersonRes = personList,
                    isLoading = isLoading.value,
                    onPersonsClick = { person->
                        viewModel.selectedPopularPersons = person
                        dashboardNavController.navigate(route = Screen.PersonsDetailScreen.route)


                    }
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .border(width = 0.1.dp, color = Color.White, shape = RectangleShape)
            ) {

            }
        }


    }
}

@Composable
fun PagerScreenListMoviesLayout() {
    val images = listOf(
        R.drawable.download,
        R.drawable.download1,
        R.drawable.download2,
        R.drawable.download4,
        R.drawable.download5,
        R.drawable.download5,
        R.drawable.download7,
    )
    val pagerState = rememberPagerState(pageCount = { images.size })


    // Auto-slide effect
    LaunchedEffect(pagerState) {
        while (true) {
            delay(3000) // 3 seconds per slide, adjust as you like
            val nextPage = (pagerState.currentPage + 1) % pagerState.pageCount
            pagerState.animateScrollToPage(nextPage)
        }
    }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
//                .weight(1f)
                .padding(top = 20.dp, start = 2.dp, end = 2.dp)
                .fillMaxSize()
                .padding(horizontal = 2.dp)
        ) { page ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                Image(
                    painter = painterResource(id = images[page]),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth()
                )
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = Color.White
                ) {
                    Text(
                        text = "$page",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }

//        Row(
//            modifier = Modifier
//                .wrapContentHeight()
//                .fillMaxWidth()
//                .padding(vertical = 16.dp),
//            horizontalArrangement = Arrangement.Center
//        ) {
//            repeat(pagerState.pageCount) { iteration ->
//                val isSelected = pagerState.currentPage == iteration
//                val color = if (isSelected) Color.DarkGray else Color.LightGray
//                val size = if (isSelected) 8.dp else 6.dp
//
//                Box(
//                    modifier = Modifier
//                        .padding(3.dp)
//                        .clip(CircleShape)
//                        .background(color)
//                        .size(size)
//                )
//            }
//        }
    }
}

@Composable
fun BannerAdView() {
    val lifecycleOwner = LocalLifecycleOwner.current

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .fillMaxWidth()
            .background(Color.White),
        verticalArrangement = Arrangement.Center
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Google Admob Banner Ads in Android",
            textAlign = TextAlign.Center,
            color = Color.Green,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(30.dp))

        AndroidView(
            factory = { context ->
                AdView(context).apply {
                    setAdSize(AdSize.BANNER)
                    // Google's official TEST banner ad unit ID — safe to use, always fills
                    adUnitId = "ca-app-pub-3940256099942544/9214589741"
                    loadAd(AdRequest.Builder().build())
                }
            },
            update = { adView ->
                val observer = LifecycleEventObserver { _, event ->
                    when (event) {
                        Lifecycle.Event.ON_RESUME -> adView.resume()
                        Lifecycle.Event.ON_PAUSE -> adView.pause()
                        Lifecycle.Event.ON_DESTROY -> adView.destroy()
                        else -> {}
                    }
                }
                lifecycleOwner.lifecycle.addObserver(observer)
            }
        )
    }
}






