package com.vismay.nowplaying.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.vismay.common.items.NavigationItem
import com.vismay.nowplaying.ui.NowPlayingRoute


fun NavGraphBuilder.nowPlayingScreen() {
    composable(route = NavigationItem.NowPlaying.route) {
        NowPlayingRoute()
    }
}