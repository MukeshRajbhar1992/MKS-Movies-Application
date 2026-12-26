package com.example.mksmoviesapp.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.mksmoviesapp.model.TabBarItem
import com.example.mksmoviesapp.utils.Constants
import com.example.mksmoviesapp.utils.ScreenD
import kotlin.collections.forEachIndexed

@Composable
fun AppBottomBar( navControllerD: NavController) {
//    var selectedTabIndex by rememberSaveable {
//        mutableIntStateOf(0)
//    }

    val selectedColor = Color(0xFF2196F3)

    val unselectedColor = Color(0xFF1C1C1C)
    val backgroundColor = Color(0xFF0E0E0E)
    var selectedTabIndex by rememberSaveable {
        mutableIntStateOf(
            Constants.tabBarItems.indexOfFirst { it.tabDetail == ScreenD.VideoScreen.route }
        )
    }


    NavigationBar (
        containerColor = backgroundColor,   // ✅ applies to the whole bottom bar
//        contentColor = unselectedColor
    ){
        // looping over each tab to generate the views and navigation for each item
       Constants. tabBarItems.forEachIndexed { index, tabBarItem ->
            NavigationBarItem(
                selected = selectedTabIndex == index,
                onClick = {

                    selectedTabIndex = index
                    navControllerD.navigate(tabBarItem.tabDetail)
                },
                icon = {
                    Icon(
                        imageVector = tabBarItem.icon,
                        tint =if (selectedTabIndex == index ) {selectedColor} else {Color.White},
                        contentDescription = ""
                    )
                },
                label = {
                    Text(
                        tabBarItem.tabDetail,
                        fontWeight = if (selectedTabIndex == index ) FontWeight.Bold else FontWeight.Normal,
                        color = if  (selectedTabIndex == index ) selectedColor else Color.White

                        )

                        },
//                colors = NavigationBarItemDefaults.colors(
////                    selectedIconColor = selectedColor,
////                    selectedTextColor = selectedColor,
////                    unselectedIconColor = unselectedColor,
////                    unselectedTextColor = unselectedColor,
//                    indicatorColor = backgroundColor // matches bar bg so no visible "pill" box
//                )

            )
        }
    }
}



//    BottomAppBar(
//        containerColor = Color.Transparent.copy(alpha = 0.1f)
//
//    ) {
//
//        Row(modifier = Modifier.fillMaxSize(),
//            horizontalArrangement = Arrangement.SpaceAround,
//            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
//            IconButton(
//                onClick = { /*TODO*/ },
//                colors = IconButtonDefaults.iconButtonColors(
//                    containerColor = Color.Transparent.copy(alpha = 0.4f),
//                    contentColor = Color.White
//                ),
//                modifier = Modifier.size(48.dp)
//            ) {
//                Icon(
//                    imageVector = Icons.Default.Home,
//                    contentDescription = "Home",
//                    modifier = Modifier.size(30.dp)
//                )
//            }
//
//            IconButton(
//                onClick = { /*TODO*/ },
//                colors = IconButtonDefaults.iconButtonColors(
//                    containerColor = Color.Transparent.copy(alpha = 0.4f),
//                    contentColor = Color.White
//                ),
//                modifier = Modifier.size(48.dp)
//            ) {
//                Icon(
//                    imageVector = Icons.Default.Search,
//                    contentDescription = "Search",
//                    modifier = Modifier.size(30.dp)
//                )
//            }
//            IconButton(
//                onClick = { /*TODO*/ },
//                colors = IconButtonDefaults.iconButtonColors(
//                    containerColor = Color.Transparent.copy(alpha = 0.4f),
//                    contentColor = Color.White
//                ),
//                modifier = Modifier.size(48.dp)
//            ) {
//                Icon(
//                    imageVector = Icons.Default.Notifications,
//                    contentDescription = "Search",
//                    modifier = Modifier.size(30.dp)
//                )
//            }
//            IconButton(
//                onClick = { /*TODO*/ },
//                colors = IconButtonDefaults.iconButtonColors(
//                    containerColor = Color.Transparent.copy(alpha = 0.4f),
//                    contentColor = Color.White
//                ),
//                modifier = Modifier.size(48.dp)
//            ) {
//                Icon(
//                    imageVector = Icons.Default.Person,
//                    contentDescription = "Person",
//                    modifier = Modifier.size(30.dp)
//                )
//            }
//        }
//
//
//        // other example
////        val hazeState = remember { HazeState() }
////        var selectedTabIndex by remember { mutableIntStateOf(1) }
////        Box(
////            modifier = Modifier
////                .padding(vertical = 24.dp, horizontal = 64.dp)
////                .fillMaxWidth()
////                .height(64.dp)
////                .hazeChild(state = hazeState, shape = CircleShape)
////                .border(
////                    width = Dp.Hairline,
////                    brush = Brush.verticalGradient(
////                        colors = listOf(
////                            Color.White.copy(alpha = .8f),
////                            Color.White.copy(alpha = .2f),
////                        ),
////                    ),
////                    shape = CircleShape
////                )
////        ) {
////            BottomBarTabs(
////                tabs,
////                selectedTab = selectedTabIndex,
////                onTabSelected = {
////                    selectedTabIndex = tabs.indexOf(it)
////                }
////            )
////        }
//    }

