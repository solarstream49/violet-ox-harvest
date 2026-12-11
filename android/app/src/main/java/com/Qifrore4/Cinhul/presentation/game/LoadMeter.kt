package com.Qifrore4.Cinhul.presentation.game

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import com.Qifrore4.Cinhul.core.theme.Accent
import com.Qifrore4.Cinhul.core.theme.SurfaceAlt

@Composable
fun LoadMeter(
    load: Int,
    capacity: Int,
    description: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.semantics { stateDescription = description },
        horizontalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        for (index in 0 until capacity) {
            val filled = index < load
            val tint by animateColorAsState(
                targetValue = if (filled) Accent else SurfaceAlt,
                label = "loadSegment"
            )
            Box(
                modifier = Modifier
                    .width(11.dp)
                    .height(5.dp)
                    .background(tint, RoundedCornerShape(2.dp))
            )
        }
    }
}
