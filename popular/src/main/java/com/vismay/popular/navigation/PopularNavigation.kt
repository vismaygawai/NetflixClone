package com.vismay.popular.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.vismay.common.items.NavigationItem
import com.vismay.popular.ui.PopularRoute

fun NavGraphBuilder.popularScreen() {
    composable(route = NavigationItem.Popular.route) {
        PopularRoute()
    }
}