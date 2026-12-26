package com.example.mksmoviesapp.ui.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.mksmoviesapp.database.MyListItem
import com.example.mksmoviesapp.model.MoviesList
import com.example.mksmoviesapp.model.PopularPersonList
import com.example.mksmoviesapp.model.TvShowsList
import com.example.mksmoviesapp.utils.AppConstants
import com.example.mksmoviesapp.utils.Screen
import com.example.mksmoviesapp.viewModel.MainViewModel

@Composable
fun FavoriteWatchingList(
    moviesAndTVShows: MyListItem?,
    viewModel: MainViewModel,
    navController: NavHostController,
){
    val myList by viewModel.myList.observeAsState(emptyList())
    var moviestAvshows by remember { mutableStateOf<List<MyListItem>>(emptyList()) }
    val listState = rememberLazyListState()
    val isLoading = rememberSaveable { mutableStateOf(false) }
//    var currentMovie by remember(moviesAndTVShows) { mutableStateOf(moviesAndTVShows) }
    var expanded by rememberSaveable { mutableStateOf(false) }



    if (myList.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Your list is empty")
        }
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(color = Color.Black),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            MovieFlowRow(
                popularMoviesRes = myList,
                onItemClick = { item ->
                    viewModel.selectedMovieAndTVShows = item
                    when (item.type.lowercase()) {
                        "movie" -> {
                            viewModel.selectedMovie = item.toMoviesList()
                            navController.navigate(route = Screen.MoviesDetailScreen.route)
                        }
                        "tv" -> {
                            viewModel.selectedTvShows = item.toTvShowsList()
                            navController.navigate(route = Screen.TvShowsDetailScreen.route)
                        }
                        "person" -> {
                            viewModel.selectedPopularPersons = item.toPopularPersonList()
                            navController.navigate(route = Screen.PersonsDetailScreen.route)
                        }
                    }
                }
            )
        }
    }




}


@Composable
fun MyListRow(item: MyListItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = AppConstants.imageUrl(item.backdropPath, size = "w185"),
                contentDescription = item.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(width = 70.dp, height = 100.dp)
                    .clip(RoundedCornerShape(8.dp))
            )

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.title ?: "",
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = if (item.type == "movie") "Movie" else "TV Show",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}


@Composable
fun FavoriteMoviesAndTVShowsLayout(
    moviesAndTVShowRes: List<MyListItem>,
    isLoading: Boolean,
    onMovieClick: (MyListItem) -> Unit

) {
    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        FavoriteMoviesAndTVShows(moviesAndTVShowRes = moviesAndTVShowRes, onMovieClick)
    }
}
@Composable
fun FavoriteMoviesAndTVShows(moviesAndTVShowRes: List<MyListItem>?, onMovieClick: (MyListItem) -> Unit) {
//    Log.d("popular_movies_data", Gson().toJson(popularMoviesRes))

    FlowRow(
        maxItemsInEachRow = 4,
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        moviesAndTVShowRes?.forEach { movies ->

            moviesAndTVShowsUi(moviesAndTVShowsData = movies, onClick = { onMovieClick(movies) })

        }
    }
}

@Composable
fun moviesAndTVShowsUi(modifier: Modifier = Modifier, moviesAndTVShowsData: MyListItem, onClick: () -> Unit) {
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
//        Log.d("fav", "size=${moviestAvshows.size}, loading=${isLoading.value}")
        AsyncImage(
            model = AppConstants.imageUrl(moviesAndTVShowsData.backdropPath),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),       // Makes image span the whole card
            contentScale = ContentScale.Crop

        )
    }

}



@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MovieFlowRow(
    popularMoviesRes: List<MyListItem>?,
    onItemClick: (MyListItem) -> Unit
) {
    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        maxItemsInEachRow = 3,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        popularMoviesRes?.forEach { movie ->
            key("${movie.type} . ${movie.id}") {
                MyGridItem(
                    item = movie,
                    onClick = { onItemClick(movie) },
                    modifier = Modifier.weight(1f)   // equal width for every item
                )
            }
        }
    }
}


@Composable
fun MyGridItem(
    item: MyListItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        AsyncImage(
            model = AppConstants.imageUrl(item.backdropPath, size = "w342"),
            contentDescription = item.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(2f / 3f)
                .clip(RoundedCornerShape(8.dp))
                .clickable(onClick = onClick)
        )

//        Spacer(Modifier.height(4.dp))
//
//        Text(
//            text = item.title ?: "",
//            style = MaterialTheme.typography.bodySmall,
//            maxLines = 2,
//            overflow = TextOverflow.Ellipsis
//        )
    }
}

private fun MyListItem.toMoviesList(): MoviesList = MoviesList(
    adult = false,
    backdrop_path = backdropPath.orEmpty(),
    genre_ids = emptyList(),
    id = id,
    original_language = "",
    original_title = title.orEmpty(),
    overview = overview.orEmpty(),
    popularity = 0.0,
    poster_path = backdropPath.orEmpty(),
    release_date = releaseDate.orEmpty(),
    softcore = false,
    title = title.orEmpty(),
    video = false,
    vote_average = 0.0,
    vote_count = 0
)

private fun MyListItem.toTvShowsList(): TvShowsList = TvShowsList(
    adult = false,
    backdrop_path = backdropPath.orEmpty(),
    first_air_date = releaseDate.orEmpty(),
    genre_ids = emptyList(),
    id = id,
    name = title.orEmpty(),
    origin_country = emptyList(),
    original_language = "",
    original_name = title.orEmpty(),
    overview = overview.orEmpty(),
    popularity = 0.0,
    poster_path = backdropPath.orEmpty(),
    softcore = false,
    vote_average = 0.0,
    vote_count = 0
)

private fun MyListItem.toPopularPersonList(): PopularPersonList = PopularPersonList(
    adult = false,
    gender = 0,
    id = id,
    known_for = emptyList(),
    known_for_department = "",
    name = title.orEmpty(),
    original_name = title.orEmpty(),
    popularity = 0.0,
    profile_path = backdropPath.orEmpty()
)