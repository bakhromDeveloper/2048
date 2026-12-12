package uz.bakhrom.game2048.utils

import uz.bakhrom.game2048.R

/** Tile look by value: background, text colour and text size. */
class BackgroundUtil {
    private val backgroundMap = hashMapOf(
        0 to R.drawable.empty_corner,
        2 to R.drawable.bg_corner2,
        4 to R.drawable.bg_corner4,
        8 to R.drawable.bg_corner8,
        16 to R.drawable.bg_corner16,
        32 to R.drawable.bg_corner32,
        64 to R.drawable.bg_corner64,
        128 to R.drawable.bg_corner128,
        256 to R.drawable.bg_corner256,
        512 to R.drawable.bg_corner512,
        1024 to R.drawable.bg_corner1024,
        2048 to R.drawable.bg_corner2048,
        4096 to R.drawable.bg_corner4096,
        8192 to R.drawable.bg_corner8192,
        16384 to R.drawable.bg_corner16384
    )

    // Light tiles get dark digits.
    private val darkText = setOf(256, 512, 1024, 2048, 4096, 16384)

    fun colorByCount(amount: Int): Int = backgroundMap[amount] ?: R.drawable.empty_corner

    fun textColorByCount(amount: Int): Int = if (amount in darkText) R.color.qoraroq else R.color.white

    fun textSizeByCount(amount: Int): Float = when {
        amount >= 10000 -> 20f
        amount >= 1000 -> 26f
        amount >= 100 -> 30f
        else -> 34f
    }
}
