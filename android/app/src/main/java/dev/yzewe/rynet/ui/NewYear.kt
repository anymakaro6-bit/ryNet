package dev.yzewe.rynet.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// Новогодняя тема: цвета, шарики на кнопках и ёлочка

internal val OrnamentRed = Color(0xFFD32F2F)
internal val OrnamentGreen = Color(0xFF2E7D32)
internal val OrnamentGold = Color(0xFFFFD54F)

/**
 * Делает кнопку похожей на ёлочный шарик:
 * блик сверху слева, золотая шапочка и ниточка, на которой он "висит".
 */
fun Modifier.ornament(hang: Boolean = true): Modifier = this.drawWithContent {
    drawContent()
    val r = size.minDimension / 2f
    // блик
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color.White.copy(alpha = 0.40f), Color.Transparent),
            center = Offset(size.width * 0.34f, size.height * 0.30f),
            radius = r * 0.55f
        ),
        radius = r,
        center = center
    )
    if (hang) {
        val capW = size.width * 0.26f
        val capH = size.height * 0.11f
        val capTop = center.y - r - capH * 0.6f
        // ниточка
        drawLine(
            color = OrnamentGold,
            start = Offset(center.x, capTop),
            end = Offset(center.x, capTop - size.height * 0.16f),
            strokeWidth = 1.5.dp.toPx()
        )
        // шапочка
        drawRoundRect(
            color = OrnamentGold,
            topLeft = Offset(center.x - capW / 2f, capTop),
            size = Size(capW, capH),
            cornerRadius = CornerRadius(capH / 3f, capH / 3f)
        )
    }
}

/** Ёлочка со звездой и шариками. */
@Composable
fun FirTree(modifier: Modifier = Modifier, width: Dp = 96.dp) {
    Canvas(modifier.size(width, width * 1.25f)) {
        val w = size.width
        val h = size.height
        // ствол
        drawRect(Color(0xFF5D4037), Offset(w * 0.44f, h * 0.88f), Size(w * 0.12f, h * 0.12f))
        // три яруса, снизу вверх
        val tiers = listOf(
            Triple(0.50f, 0.88f, 0.48f),
            Triple(0.28f, 0.64f, 0.38f),
            Triple(0.08f, 0.40f, 0.28f)
        )
        tiers.forEachIndexed { i, t ->
            val path = Path().apply {
                moveTo(w * 0.5f, h * t.first)
                lineTo(w * (0.5f + t.third), h * t.second)
                lineTo(w * (0.5f - t.third), h * t.second)
                close()
            }
            drawPath(path, if (i % 2 == 0) Color(0xFF2E7D32) else Color(0xFF388E3C))
        }
        // шарики на ёлке
        val balls = listOf(
            Triple(0.32f, 0.80f, OrnamentRed),
            Triple(0.66f, 0.74f, OrnamentGold),
            Triple(0.50f, 0.58f, Color(0xFF42A5F5)),
            Triple(0.38f, 0.50f, OrnamentGold),
            Triple(0.62f, 0.46f, OrnamentRed),
            Triple(0.50f, 0.28f, Color(0xFF42A5F5))
        )
        balls.forEach { b ->
            drawCircle(b.third, radius = w * 0.045f, center = Offset(w * b.first, h * b.second))
        }
        // звезда
        drawCircle(OrnamentGold, radius = w * 0.06f, center = Offset(w * 0.5f, h * 0.07f))
    }
}
