package com.vismay.upcoming.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.vismay.common.items.NavigationItem
import com.vismay.upcoming.ui.UpcomingRoute

fun NavGraphBuilder.upcomingScreen() {
    composable(route = NavigationItem.Upcoming.route) {
        UpcomingRoute()
    }
}