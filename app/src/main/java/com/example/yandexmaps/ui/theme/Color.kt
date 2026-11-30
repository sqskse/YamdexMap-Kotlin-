package com.example.yandexmaps.ui.theme

import android.graphics.Color

object MapColors {
    val routeLine = Color.rgb(0xFF, 0x44, 0x33)
    val labelText = Color.BLACK
    val labelBackground = Color.WHITE
    val labelBorder = Color.LTGRAY
}
fun Int.mix(other: Int, ratio: Float): Int {
    val t = ratio.coerceIn(0f, 1f)
    return Color.rgb(
        lerp(Color.red(this), Color.red(other), t),
        lerp(Color.green(this), Color.green(other), t),
        lerp(Color.blue(this), Color.blue(other), t),
    )
}
fun Int.withAlpha(alpha: Int): Int = Color.argb(
    alpha.coerceIn(0, 255),
    Color.red(this),
    Color.green(this),
    Color.blue(this),
)

private fun lerp(from: Int, to: Int, ratio: Float): Int =
    (from + (to - from) * ratio).toInt().coerceIn(0, 255)
