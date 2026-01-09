package com.example.customview_hencoder1

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PathDashPathEffect
import android.graphics.PathMeasure
import android.util.AttributeSet
import android.util.Log
import android.view.View
import com.google.android.material.slider.RangeSlider
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

class DashBoardView(context: Context?, attr: AttributeSet?) : View(context, attr) {

    private var paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var RADIUS: Float = 0f
    private var POINTER_LENGTH: Float = 0f
    private val OPEN_ANGEL = 120f
    private val DASH_WIDTH = 4f.dp
    private val DASH_LENGTH = 15f.dp
    private val NUM_OF_SCALE = 12
    private val dash = Path()
    private val path: Path = Path()
    private var pathEffect = PathDashPathEffect(dash, 50f, 0f, PathDashPathEffect.Style.ROTATE)

    override fun onDraw(canvas: Canvas) {
        paint.setPathEffect(pathEffect)
        canvas.drawPath(path, paint)
        paint.setPathEffect(null)
        canvas.drawPath(path, paint)
        val indexOfBlock = 10 % NUM_OF_SCALE

        val angle = (OPEN_ANGEL / 2f + 90f + (360 - OPEN_ANGEL) * indexOfBlock / NUM_OF_SCALE) % 360f
        val radian = Math.toRadians(angle.toDouble())
        Log.d("DashBoardView", "angle: $angle")
        canvas.drawLine(width / 2f, height / 2f,
            ((width / 2f + POINTER_LENGTH * cos(radian)).toFloat()),
            ((height / 2f + POINTER_LENGTH * sin(radian)).toFloat()), paint)
    }

    private fun initLength() {
        RADIUS = min(width, height).toFloat() / 3f
        POINTER_LENGTH = RADIUS * 0.6f
    }

    init {
        initLength()
        paint.strokeWidth = 2f.dp
        paint.style = Paint.Style.STROKE
        dash.addRect(0f, 0f, DASH_WIDTH, DASH_LENGTH, Path.Direction.CW)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        path.reset()
        initLength()
        path.addArc(width / 2f - RADIUS, height / 2f - RADIUS, width / 2f + RADIUS, height / 2f + RADIUS, (90f + OPEN_ANGEL / 2), (360f - OPEN_ANGEL))
        val pathMeasure = PathMeasure(path, false)
        val length = pathMeasure.length
        val step = (length - DASH_WIDTH) / NUM_OF_SCALE
        pathEffect = PathDashPathEffect(dash, step, 0f, PathDashPathEffect.Style.ROTATE)
    }
}