package com.example.mksmoviesapp.ui.screens

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Help
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.mksmoviesapp.application.MyApplication
import com.example.mksmoviesapp.database.MyListItem
import com.example.mksmoviesapp.model.MoviesList
import com.example.mksmoviesapp.model.PopularPersonList
import com.example.mksmoviesapp.model.TvShowsList
import com.example.mksmoviesapp.ui.component.AppBottomBar
import com.example.mksmoviesapp.ui.component.AppTopBar
import com.example.mksmoviesapp.ui.graph.AppBottomBarNavigation
import com.example.mksmoviesapp.utils.Screen
import com.example.mksmoviesapp.viewModel.MainViewModel
import kotlinx.coroutines.launch

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun DashBordScreen(viewModel: MainViewModel, dashboardNavController: NavHostController) {
    val navControllerD = rememberNavController()
    val context = LocalContext.current

    var expanded by remember { mutableStateOf(false) }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val snackBarHostState = remember { SnackbarHostState() }
    var itemLabel by remember { mutableStateOf("Item ghjgghgkj") }


    ModalNavigationDrawer(

        drawerContent = {
            ModalDrawerSheet {
                Column(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "MKSMoviesApp",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleLarge
                    )
                    HorizontalDivider()

                    Text(
                        "Section 1",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleMedium
                    )
                    NavigationDrawerItem(
                        label = { Text("FavoriteWatchingList") },
                        selected = false,
                        onClick = {
                            Log.d("DRAWER", "Item 1 clicked")
                            dashboardNavController.navigate(route = Screen.FavoriteWatchingList.route)

                            scope.launch { drawerState.close() }
                        }
                    )
                    NavigationDrawerItem(
                        label = { Text("Item 2") },
                        selected = false,
                        onClick = { /* Handle click */
                            scope.launch { drawerState.close() }
                        }
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    Text(
                        "Section 2",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleMedium
                    )
                    NavigationDrawerItem(
                        label = { Text("Settings") },
                        selected = false,
                        icon = { Icon(Icons.Outlined.Settings, contentDescription = null) },
                        badge = { Text("20") },
                        onClick = { /* Handle click */
                            scope.launch { drawerState.close() }
                        }
                    )
                    NavigationDrawerItem(
                        label = { Text("Help and feedback") },
                        selected = false,
                        icon = {
                            Icon(
                                Icons.AutoMirrored.Outlined.Help,
                                contentDescription = null
                            )
                        },
                        onClick = { /* Handle click */
                            scope.launch { drawerState.close() }
                        }
                    )
                    Spacer(Modifier.height(12.dp))
                }
            }
        },
        drawerState = drawerState,
        ) {
        Scaffold(
            topBar = {
                AppTopBar(
                    onMenuClick = {
                        scope.launch {
                            if (drawerState.isClosed) {
                                drawerState.open()
                            } else {
                                drawerState.close()
                            }
                        }
                    }
                )
            },
            bottomBar = { AppBottomBar(navControllerD) }
//            floatingActionButton = { AppFloatingActionButton() },
//            snackbarHost = { SnackbarHost(hostState = snackBarHostState) }

        ) { innerPadding ->
            AppBottomBarNavigation(navControllerD, viewModel, dashboardNavController)


        }
    }

}

@Composable
fun MainPopularMoviesLayout(
    popularMoviesRes: List<MoviesList>,
    isLoading: Boolean,
    onMovieClick: (MoviesList) -> Unit

) {
    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        ShowPopularMovies(popularMoviesRes = popularMoviesRes, onMovieClick)
    }
}

@Composable
fun WatchingContinueMoviesLayout(watchingContinueMoviesRes: List<MoviesList>, isLoading: Boolean) {
    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        WatchingContinueMovies(watchingContinueMoviesRes = watchingContinueMoviesRes)
    }
}
//@Composable
//fun PagerScreenListMoviesLayout(pagerScreenListMoviesRes: List<MoviesList>, isLoading: Boolean) {
//    if (isLoading) {
//        Box(
//            modifier = Modifier.fillMaxSize(),
//            contentAlignment = Alignment.Center
//        ) {
//            CircularProgressIndicator()
//        }
//    } else {
//        PagerScreenListUi(pagerScreenListMoviesRes = pagerScreenListMoviesRes)
//    }
//}

@Composable
fun WatchingContinueMovies(watchingContinueMoviesRes: List<MoviesList>) {

    LazyRow(
        modifier = Modifier
    ) {
        watchingContinueMoviesRes?.let { watchingContinueMovies ->
            items(watchingContinueMovies) {
                WatchingContinueUi(watchingContinueMovies = it)
            }
        }
    }
}
//@Composable
//fun PagerScreenListMovies(pagerScreenListMoviesRes: List<MoviesList>) {
//
////    LazyRow (
////        modifier = Modifier
////    ) {
////        pagerScreenListMoviesRes?.let { pagerScreenListMovies ->
////            items(pagerScreenListMovies) {
//                PagerScreenListUi(pagerScreenListMoviesRes)
////            }
////        }
////    }
//}

@Composable
fun WatchingContinueUi(watchingContinueMovies: MoviesList) {
    ElevatedCard(
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp,
            pressedElevation = 2.dp,
        ),
        modifier = Modifier
            .padding(5.dp)
            .background(Color.Black)
            .size(width = 185.dp, height = 130.dp),
        shape = RoundedCornerShape(3.dp)
    ) {
        AsyncImage(
            model = "https://image.tmdb.org/t/p/w500" + watchingContinueMovies.backdrop_path,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun PagerScreenListUi(modifier: Modifier = Modifier, pagerScreenListMovies: MoviesList) {


}

@Composable
fun MainPopularTvShowsLayout(
    popularTvShowsRes: List<TvShowsList>,
    isLoading: Boolean,
    onTvShowsClick: (TvShowsList) -> Unit
) {
    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }

    } else {
        ShowPopularTvShows(popularTvShowsRes = popularTvShowsRes, onTvShowsClick)
    }


}

@Composable
fun MainPopularPersonLayout(
    popularPersonRes: List<PopularPersonList>,
    isLoading: Boolean,
    onPersonsClick: (PopularPersonList) -> Unit
) {
    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }

    } else {
        ShowPopularPerson(popularPersonRes = popularPersonRes,onPersonsClick)
    }
}


@Composable
fun ShowPopularTvShows(
    popularTvShowsRes: List<TvShowsList>,
    onTvShowsClick: (TvShowsList) -> Unit
) {
    FlowRow(
        maxItemsInEachRow = 4,
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        popularTvShowsRes?.forEach { tvShows ->

            PopularTvShowsUi(tvShows = tvShows, onClick = { onTvShowsClick(tvShows) })


        }

    }
}

@Composable
fun ShowPopularPerson(
    popularPersonRes: List<PopularPersonList>,
                      onPersonsClick: (PopularPersonList) -> Unit) {
    FlowRow(
        maxItemsInEachRow = 4,
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        popularPersonRes?.forEach { person ->

            PopularPersonUi(personList = person,onClick ={onPersonsClick(person)})


        }

    }
}

@Composable
fun PopularPersonUi(modifier: Modifier = Modifier, personList: PopularPersonList,onClick: () -> Unit) {
    ElevatedCard(
        onClick=onClick,
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp,
            pressedElevation = 2.dp,
        ),
        modifier = Modifier
            .padding(5.dp)
            .background(Color.Black)
            .size(width = 115.dp, height = 160.dp),
        shape = RoundedCornerShape(3.dp)
    ) {
        AsyncImage(
            model = "https://image.tmdb.org/t/p/w500" + personList.profile_path,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),       // Makes image span the whole card
            contentScale = ContentScale.Crop

        )
    }
}

@Composable
fun PopularTvShowsUi(modifier: Modifier = Modifier, tvShows: TvShowsList, onClick: () -> Unit) {
    ElevatedCard(
        onClick = onClick,
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp,
            pressedElevation = 2.dp,
        ),
        modifier = Modifier
            .padding(5.dp)
            .background(Color.Black)
            .size(width = 115.dp, height = 160.dp),
        shape = RoundedCornerShape(3.dp)
    ) {
        AsyncImage(
            model = "https://image.tmdb.org/t/p/w500" + tvShows.backdrop_path,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),       // Makes image span the whole card
            contentScale = ContentScale.Crop

        )
    }

}

@Composable
fun ShowPopularMovies(popularMoviesRes: List<MoviesList>?, onMovieClick: (MoviesList) -> Unit) {
//    Log.d("popular_movies_data", Gson().toJson(popularMoviesRes))

    FlowRow(
        maxItemsInEachRow = 4,
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        popularMoviesRes?.forEach { movies ->

            PopularMoviesUi(movies = movies, onClick = { onMovieClick(movies) })

        }
    }
}


@Composable
fun PopularMoviesUi(modifier: Modifier = Modifier, movies: MoviesList, onClick: () -> Unit) {
    ElevatedCard(
        onClick = onClick,
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp,
            pressedElevation = 2.dp,
        ),
        modifier = Modifier
            .padding(5.dp)
            .background(Color.Black)
            .size(width = 115.dp, height = 160.dp),
        shape = RoundedCornerShape(3.dp)
    ) {
        AsyncImage(
            model = "https://image.tmdb.org/t/p/w500" + movies.backdrop_path,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),       // Makes image span the whole card
            contentScale = ContentScale.Crop

        )
    }

}






