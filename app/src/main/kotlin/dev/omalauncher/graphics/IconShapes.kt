package dev.omalauncher.graphics

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.RadialGradient
import android.graphics.Shader
import android.graphics.drawable.AdaptiveIconDrawable
import android.graphics.drawable.Drawable
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.vector.PathParser
import androidx.core.graphics.createBitmap

object IconShapes {
    const val SYSTEM = "system"
    const val CAT_EARS = "cat ears"
    private const val BLACK_HOLE = "black hole"
    private const val TERMINAL = "terminal"

    private class Outline(
        val name: String,
        private val data: String,
        val scale: Float,
        val down: Float,
    ) {
        private val path by lazy { PathParser().parsePathString(data).toPath().asAndroidPath() }

        fun at(size: Int) = Path().also { path.transform(Matrix().apply { setScale(size / 100f, size / 100f) }, it) }
    }

    private val outlines =
        listOf(
            Outline("cat ears", "M10,3L30,15A46,46 0 0 1 70,15L90,3Q94,24 93,38A46,46 0 1 1 7,38Q6,24 10,3Z", 0.92f, 0f),
            Outline("hexagon", "M43.94,4.5Q50,1 56.06,4.5L86.37,22Q92.44,25.5 92.44,32.5L92.44,67.5Q92.44,74.5 86.37,78L56.06,95.5Q50,99 43.94,95.5L13.63,78Q7.56,74.5 7.56,67.5L7.56,32.5Q7.56,25.5 13.63,22Z", 1f, 0f),
            Outline("black hole", "M50,9A41,41 0 1 1 49.9,9Z", 0.92f, 0f),
            Outline("terminal", "M4,13Q4,4 13,4L87,4Q96,4 96,13L96,87Q96,96 87,96L13,96Q4,96 4,87Z", 0.86f, 8f),
            Outline("eye", "M2,52Q24,17 50,17T98,52Q76,87 50,87T2,52Z", 0.8f, 2f),
            Outline("pixel", "M28.57,0L71.43,0L71.43,7.14L78.57,7.14L78.57,14.29L85.71,14.29L85.71,21.43L92.86,21.43L92.86,28.57L100,28.57L100,35.71L100,35.71L100,42.86L100,42.86L100,50L100,50L100,57.14L100,57.14L100,64.29L100,64.29L100,71.43L92.86,71.43L92.86,78.57L85.71,78.57L85.71,85.71L78.57,85.71L78.57,92.86L71.43,92.86L71.43,100L28.57,100L28.57,92.86L21.43,92.86L21.43,85.71L14.29,85.71L14.29,78.57L7.14,78.57L7.14,71.43L0,71.43L0,64.29L0,64.29L0,57.14L0,57.14L0,50L0,50L0,42.86L0,42.86L0,35.71L0,35.71L0,28.57L7.14,28.57L7.14,21.43L14.29,21.43L14.29,14.29L21.43,14.29L21.43,7.14L28.57,7.14L28.57,0Z", 0.95f, 0f),
            Outline("arch", "M42.67,14.22Q50,0 57.33,14.22L92.67,82.78Q100,97 84,97L16,97Q0,97 7.33,82.78Z", 0.68f, 13f),
            Outline("squircle", "M97,50L96.8,66.98L96.19,73.91L95.18,79.07L93.74,83.23L91.86,86.67L89.52,89.52L86.67,91.86L83.23,93.74L79.07,95.18L73.91,96.19L66.98,96.8L50,97L33.02,96.8L26.09,96.19L20.93,95.18L16.77,93.74L13.33,91.86L10.48,89.52L8.14,86.67L6.26,83.23L4.82,79.07L3.81,73.91L3.2,66.98L3,50L3.2,33.02L3.81,26.09L4.82,20.93L6.26,16.77L8.14,13.33L10.48,10.48L13.33,8.14L16.77,6.26L20.93,4.82L26.09,3.81L33.02,3.2L50,3L66.98,3.2L73.91,3.81L79.07,4.82L83.23,6.26L86.67,8.14L89.52,10.48L91.86,13.33L93.74,16.77L95.18,20.93L96.19,26.09L96.8,33.02Z", 1f, 0f),
            Outline("square", "M4,5Q4,4 5,4L95,4Q96,4 96,5L96,95Q96,96 95,96L5,96Q4,96 4,95Z", 1f, 0f),
            Outline("circle", "M97,50L96.6,56.13L95.4,62.16L93.42,67.99L90.7,73.5L87.29,78.61L83.23,83.23L78.61,87.29L73.5,90.7L67.99,93.42L62.16,95.4L56.13,96.6L50,97L43.87,96.6L37.84,95.4L32.01,93.42L26.5,90.7L21.39,87.29L16.77,83.23L12.71,78.61L9.3,73.5L6.58,67.99L4.6,62.16L3.4,56.13L3,50L3.4,43.87L4.6,37.84L6.58,32.01L9.3,26.5L12.71,21.39L16.77,16.77L21.39,12.71L26.5,9.3L32.01,6.58L37.84,4.6L43.87,3.4L50,3L56.13,3.4L62.16,4.6L67.99,6.58L73.5,9.3L78.61,12.71L83.23,16.77L87.29,21.39L90.7,26.5L93.42,32.01L95.4,37.84L96.6,43.87Z", 0.95f, 0f),
        )

    val names = listOf(SYSTEM) + outlines.map { it.name }

    fun icon(
        drawable: Drawable,
        size: Int,
        shape: String,
        edge: Boolean,
    ): Bitmap? {
        val outline = outlines.firstOrNull { it.name == shape } ?: return null
        val path = outline.at(size)
        val out = createBitmap(size, size)
        val canvas = Canvas(out)
        val adaptive = drawable as? AdaptiveIconDrawable
        if (adaptive != null) {
            val inset = size / 4
            canvas.drawColor(Color.BLACK)
            adaptive.background?.run {
                setBounds(-inset, -inset, size + inset, size + inset)
                draw(canvas)
            }
            canvas.fitted(size, outline.scale, outline.down) {
                adaptive.foreground?.run {
                    setBounds(-inset, -inset, size + inset, size + inset)
                    draw(canvas)
                }
            }
        } else {
            canvas.drawColor(PLAIN)
            canvas.fitted(size, outline.scale * 0.7f, outline.down) {
                drawable.setBounds(0, 0, size, size)
                drawable.draw(canvas)
            }
        }
        if (shape == TERMINAL) canvas.titleBar(size)
        canvas.drawPath(Path(path).apply { fillType = Path.FillType.INVERSE_WINDING }, Paint(Paint.ANTI_ALIAS_FLAG).apply { xfermode = PorterDuffXfermode(PorterDuff.Mode.CLEAR) })
        if (shape == BLACK_HOLE) canvas.ring(size) else if (edge) canvas.drawPath(path, edgePaint(size, EDGE))
        return out
    }

    fun mask(
        silhouette: Bitmap,
        size: Int,
        shape: String,
        edge: Boolean,
    ): Bitmap? {
        val outline = outlines.firstOrNull { it.name == shape } ?: return null
        val out = createBitmap(size, size, Bitmap.Config.ALPHA_8)
        val canvas = Canvas(out)
        canvas.fitted(size, outline.scale * 0.9f, outline.down) { canvas.drawBitmap(silhouette, 0f, 0f, Paint(Paint.FILTER_BITMAP_FLAG)) }
        if (shape == TERMINAL) canvas.drawRect(size * 0.05f, size * 0.19f, size * 0.95f, size * 0.215f, Paint())
        if (edge || shape == BLACK_HOLE) canvas.drawPath(outline.at(size), edgePaint(if (shape == BLACK_HOLE) size * 2 else size, Color.WHITE))
        return out
    }

    private inline fun Canvas.fitted(
        size: Int,
        scale: Float,
        down: Float,
        draw: () -> Unit,
    ) {
        save()
        translate(0f, size * down / 100f)
        scale(scale, scale, size / 2f, size / 2f)
        draw()
        restore()
    }

    private fun edgePaint(
        size: Int,
        color: Int,
    ) = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = size * 0.026f
        this.color = color
    }

    private fun Canvas.titleBar(size: Int) {
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = BAR }
        drawRect(0f, 0f, size.toFloat(), size * 0.21f, paint)
        DOTS.forEachIndexed { i, dot -> drawCircle(size * (0.15f + 0.12f * i), size * 0.125f, size * 0.036f, paint.apply { color = dot }) }
    }

    private fun Canvas.ring(size: Int) {
        val r = size / 2f
        val glow = RadialGradient(r, r, r, intArrayOf(Color.TRANSPARENT, GLOW, FADE), floatArrayOf(0.74f, 0.87f, 1f), Shader.TileMode.CLAMP)
        drawCircle(r, r, r, Paint(Paint.ANTI_ALIAS_FLAG).apply { shader = glow })
    }

    private const val PLAIN = 0xFF1C1C1C.toInt()
    private const val EDGE = 0x88FFFFFF.toInt()
    private const val BAR = 0x99000000.toInt()
    private const val GLOW = 0xFFFFE2B8.toInt()
    private const val FADE = 0x00FF6A1F
    private val DOTS = listOf(0xFFFF5F57.toInt(), 0xFFFEBC2E.toInt(), 0xFF28C840.toInt())
}
