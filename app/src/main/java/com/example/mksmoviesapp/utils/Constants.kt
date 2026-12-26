package com.example.mksmoviesapp.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAlert
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Search
import com.example.mksmoviesapp.model.TabBarItem

object Constants {
    val tabBarItems = listOf(
        TabBarItem(Icons.Default.Home, ScreenD.LocalScreen.route),
        TabBarItem(Icons.Default.Search, ScreenD.VideoScreen.route),
        TabBarItem(Icons.Default.AddAlert, ScreenD.FatafatScreen.route),
        TabBarItem(Icons.Default.People, ScreenD.CrazyDealsScreen.route),
    )
}