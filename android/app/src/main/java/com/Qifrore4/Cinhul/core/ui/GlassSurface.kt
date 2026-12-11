package com.Qifrore4.Cinhul.core.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.Qifrore4.Cinhul.core.theme.Hairline
import com.Qifrore4.Cinhul.core.theme.Primary
import com.Qifrore4.Cinhul.core.theme.SurfaceRaised

@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape = RectangleShape,
    fill: Color = SurfaceRaised,
    border: Color = Hairline,
    borderWidth: Dp = 1.dp,
    elevation: Dp = 12.dp,
    glow: Color = Primary,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier.shadow(
            elevation = elevation,
            shape = shape,
            clip = false,
            ambientColor = glow,
            spotColor = glow
        ),
        shape = shape,
        color = fill,
        border = BorderStroke(borderWidth, border)
    ) {
        Box { content() }
    }
}
