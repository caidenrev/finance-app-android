package com.example.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.Spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun NeobrutalCard(
    modifier: Modifier = Modifier,
    backgroundColor: Color = Color.White,
    shadowOffset: Dp = 6.dp,
    shape: CornerBasedShape = RoundedCornerShape(8.dp),
    borderWidth: Dp = 3.dp,
    borderColor: Color = Color.Black,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    // Smooth physics-based scaling of offset when pressed
    val translationX by animateDpAsState(
        targetValue = if (isPressed) (shadowOffset - 2.dp) else 0.dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "translationX"
    )
    val translationY by animateDpAsState(
        targetValue = if (isPressed) (shadowOffset - 2.dp) else 0.dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "translationY"
    )

    Box(
        modifier = modifier
            .then(
                if (onClick != null) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = null, // Disable default material ripple to prioritize physical translate
                        onClick = onClick
                    )
                } else {
                    Modifier
                }
            )
    ) {
        // Shadow card - drawn offset at bottom-right
        Box(
            modifier = Modifier
                .matchParentSize()
                .offset(x = shadowOffset, y = shadowOffset)
                .background(Color.Black, shape)
                .border(borderWidth, Color.Black, shape)
        )

        // Main card - moves toward the shadow on click
        Box(
            modifier = Modifier
                .offset(x = translationX, y = translationY)
                .fillMaxWidth()
                .background(backgroundColor, shape)
                .border(borderWidth, borderColor, shape),
            content = content
        )
    }
}
