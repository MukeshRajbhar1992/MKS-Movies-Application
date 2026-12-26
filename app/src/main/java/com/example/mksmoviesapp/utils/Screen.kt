package com.example.mksmoviesapp.utils

sealed class Screen(val route : String,title: String) {
    object SplashScreenField:Screen("Splash_Screen","")
    object InfoScreenField:Screen("Info_Screen_Field","")
    object LoginScreen:Screen("Login_Screen","")
    object SignUpScreen:Screen("SignUp_Screen","")
    object DashBordScreen:Screen("DashBord_Screen","")
    object MoviesExpandableScreen: Screen("MoviesExpandable","")
    object TvShowsExpandableScreen: Screen("TvShowsExpandable","")
    object PersonExpandableScreen: Screen("PersonExpandable","")
    object MoviesDetailScreen: Screen("MoviesDetailScreen","")
    object FavoriteWatchingList: Screen("FavoriteWatchingList","")

    object TvShowsDetailScreen: Screen("TvShowsDetailScreen","")
    object PersonsDetailScreen: Screen("PersonsDetailScreen","")

    object HomeScreen:Screen("home","Home")
    object MoviesScreen: Screen("Movies","Movies")
    object ShowsScreen: Screen("Shows","Shows")
    object VDesiScreen: Screen("VDesi","VDesi")
    object NewNowScreen: Screen("NewNow","New Now")


}




