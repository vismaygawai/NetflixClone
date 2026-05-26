package com.vismay.common.loading

import androidx.compose.animation.core.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import com.vismay.common.items.ShimmerGridItem
import com.vismay.common.items.ShimmerRowItem
import com.vismay.common.theme.ShimmerColorShades

@Composable
fun ShimmerAnimation(isRowShimmer: Boolean = true) {

    val transition = rememberInfiniteTransition()
    val translateAnim by transition.animateFloat(

        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(


            tween(durationMillis = 1200, easing = FastOutSlowInEasing),
            RepeatMode.Reverse
        )
    )


    val brush = Brush.linearGradient(
        colors = ShimmerColorShades,
        start = Offset(10f, 10f),
        end = Offset(translateAnim, translateAnim)
    )

    if (isRowShimmer) {
        ShimmerRowItem(brush = brush)
    } else {
        ShimmerGridItem(brush = brush)
    }
}