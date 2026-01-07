package com.example.customview_hencoder1

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
class TestView(context: Context?, attr: AttributeSet?) : View(context, attr) {

    var paint = Paint(Paint.ANTI_ALIAS_FLAG)
    val RADIUS = 100f

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawLine(100f, 200f, 300f, 400f, paint)
        canvas.drawCircle(width.toFloat() / 2, height.toFloat() / 2, RADIUS, paint)
    }
}