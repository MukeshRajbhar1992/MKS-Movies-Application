package com.example.mksmoviesapp.utils

sealed class ScreenD(val route : String) {

    object LocalScreen : ScreenD("Local")
    object VideoScreen : ScreenD("Video")
    object FatafatScreen : ScreenD("Fata fat",)
    object CrazyDealsScreen : ScreenD("Crazy Deals")
}
sealed class ScreenP(val route : String) {

    object HomeScreen : ScreenP("Home_screen")
    object MoviesScreen : ScreenP("Movies_screen")
    object ShowsScreen : ScreenP("Shows_screen")
    object VDesiScreen : ScreenP("VDesi_screen")
    object NewNowScreen : ScreenP("NewNow_Screen")

}