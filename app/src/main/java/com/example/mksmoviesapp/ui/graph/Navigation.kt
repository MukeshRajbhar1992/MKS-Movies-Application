package com.example.mksmoviesapp.ui.graph

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mksmoviesapp.ui.screens.CrazyDealsScreen
import com.example.mksmoviesapp.ui.screens.DashBordScreen
import com.example.mksmoviesapp.ui.screens.FatafatScreen
import com.example.mksmoviesapp.ui.screens.FavoriteWatchingList
import com.example.mksmoviesapp.ui.screens.InfoScreenField
import com.example.mksmoviesapp.ui.screens.LocalScreen
import com.example.mksmoviesapp.ui.screens.LoginScreen
import com.example.mksmoviesapp.ui.screens.MoviesDetailScreen
import com.example.mksmoviesapp.ui.screens.MoviesExpandableScreen
import com.example.mksmoviesapp.ui.screens.PersonExpandableScreen
import com.example.mksmoviesapp.ui.screens.PersonsDetailScreen
import com.example.mksmoviesapp.ui.screens.SignUpScreen
import com.example.mksmoviesapp.ui.screens.SplashScreenField
import com.example.mksmoviesapp.ui.screens.TvShowsDetailScreen
import com.example.mksmoviesapp.ui.screens.TvShowsExpandableScreen
import com.example.mksmoviesapp.ui.screens.VideoScreen
import com.example.mksmoviesapp.utils.Screen
import com.example.mksmoviesapp.utils.ScreenD
import com.example.mksmoviesapp.viewModel.MainViewModel

@Composable
fun AppNavigation(
    viewModel: MainViewModel = viewModel()
) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.SplashScreenField.route
    ) {
        composable(route = Screen.SplashScreenField.route) {
            SplashScreenField(navController = navController)
        }
        composable(route = Screen.InfoScreenField.route) {
            InfoScreenField(navController = navController)
        }
        composable(route = Screen.LoginScreen.route) {
            LoginScreen(navController = navController, viewModel)
        }
        composable(route = Screen.SignUpScreen.route) {
            SignUpScreen(navController = navController, viewModel)
        }
        composable(route = Screen.DashBordScreen.route) {
            DashBordScreen(viewModel,navController)
        }
        composable(route = Screen.MoviesExpandableScreen.route) {
            MoviesExpandableScreen(viewModel,navController)
        }

        composable(route = Screen.TvShowsExpandableScreen.route) {
            TvShowsExpandableScreen(viewModel,navController)
        }
        composable(route = Screen.PersonExpandableScreen.route) {
            PersonExpandableScreen(viewModel,navController)
        }
        composable(route = Screen.MoviesDetailScreen.route) {
            MoviesDetailScreen(viewModel.selectedMovie,viewModel)
        }
        composable(route = Screen.FavoriteWatchingList.route) {
            FavoriteWatchingList(viewModel.selectedMovieAndTVShows, viewModel, navController)
        }
        composable(route = Screen.TvShowsDetailScreen.route) {
            TvShowsDetailScreen(viewModel.selectedTvShows,viewModel)
        }
        composable(route = Screen.PersonsDetailScreen.route) {
            PersonsDetailScreen(viewModel.selectedPopularPersons,viewModel)
        }

    }
}

@Composable
fun AppBottomBarNavigation(navControllerD: NavHostController,viewModel: MainViewModel,dashboardNavController: NavHostController) {

    NavHost(
        navController = navControllerD,
        startDestination = ScreenD.VideoScreen.route
    ) {
        /*Navigation Bar Screens*/
        composable(ScreenD.VideoScreen.route) {
            VideoScreen(viewModel,dashboardNavController)
        }
        composable(ScreenD.LocalScreen.route) {
            LocalScreen()
        }

        composable(ScreenD.FatafatScreen.route) {
            FatafatScreen()
        }

        composable(ScreenD.CrazyDealsScreen.route) {
            CrazyDealsScreen()
        }
    }
}


fun hideBottomNavigation(currentRoute: String?): Boolean {
    return when (currentRoute) {
        Screen.SplashScreenField.route, Screen.InfoScreenField.route, Screen.LoginScreen.route, Screen.SignUpScreen.route -> {
            false
        }

        else -> {
            true
        }
    }
}
