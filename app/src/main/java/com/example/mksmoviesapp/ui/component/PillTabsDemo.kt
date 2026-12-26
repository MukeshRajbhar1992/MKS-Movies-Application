package com.example.mksmoviesapp.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.mksmoviesapp.ui.screens.HomeScreen
import com.example.mksmoviesapp.ui.screens.MoviesExpandableScreen
import com.example.mksmoviesapp.ui.screens.MoviesScreen
import com.example.mksmoviesapp.ui.screens.NewNowScreen
import com.example.mksmoviesapp.ui.screens.ShowsScreen
import com.example.mksmoviesapp.ui.screens.VDesiScreen
import com.example.mksmoviesapp.utils.Screen
import com.example.mksmoviesapp.viewModel.MainViewModel


@Composable
fun PillTabsDemo(navControllerP: NavHostController= rememberNavController() ,viewModel: MainViewModel,dashboardNavController: NavHostController) {
    var state by rememberSaveable { mutableIntStateOf(0) }
    val navBackStackEntry by navControllerP.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route


    val tabScreens = listOf(
        Screen.HomeScreen,
        Screen.ShowsScreen,
        Screen.MoviesScreen,
        Screen.VDesiScreen,
        Screen.NewNowScreen
    )

    val selectedColor = Color(0xFF2196F3)

    val unselectedColor = Color(0xFF1C1C1C)
    val backgroundColor = Color(0xFF0E0E0E)

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Black)
                .padding(top = 10.dp, bottom = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(horizontal = 12.dp)
        ) {
            itemsIndexed(tabScreens) { screenIndex, screen ->
                val isSelected = currentRoute == screen.route

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(if (isSelected) selectedColor else unselectedColor)
                        .clickable {
                            navControllerP.navigate(screen.route) {
                                launchSingleTop = true
                            }
                        }
                        .padding(horizontal = 18.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = screen.route,
                        color = Color.White,
                        fontSize = 14.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                    )
                }
            }
        }

//        Text(
//            modifier = Modifier
//                .align(Alignment.CenterHorizontally)
//                .padding(top = 16.dp),
//            text = "Tab ${state + 1} selected: ${titles[state]}",
//            style = MaterialTheme.typography.bodyLarge
//        )

        NavHost(
            navController = navControllerP,
            startDestination = Screen.HomeScreen.route,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)   // <-- this is the critical fix
        ) {
            composable(route = Screen.HomeScreen.route) { HomeScreen(navControllerP,viewModel,dashboardNavController) }
            composable(route = Screen.MoviesScreen.route) { MoviesScreen() }
            composable(route = Screen.ShowsScreen.route) { ShowsScreen() }
            composable(route = Screen.VDesiScreen.route) { VDesiScreen() }
            composable(route = Screen.NewNowScreen.route) { NewNowScreen() }

        }
    }
}