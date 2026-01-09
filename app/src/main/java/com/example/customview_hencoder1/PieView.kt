package com.example.customview_hencoder1

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View
import android.util.AttributeSet
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

class PieView(context: Context?, attr: AttributeSet?) : View(context, attr) {
    private val paint = Paint()
    var data = arrayOf(2, 1, 2, 1, 2, 1)
    var colorValues = arrayOf(
        0xFF2f3848,
        0xAC634c50,
        0xDF9C4787,
        0x9F924A88,
        0x7F72EAC8,
        0xDF9C4787,
    )
    var startAngle = 0f
    var radiusOfPie = 0f
    var xPosOfPieCenter = 0f
    var yPosOfPieCenter = 0f
    var sectorCenterOffset = 0f

    private fun initLength() {
        radiusOfPie = min(width, height) / 4f
        xPosOfPieCenter = width / 2f
        yPosOfPieCenter = height / 2f
        sectorCenterOffset = radiusOfPie / 16f
    }

    init {
        initLength()
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        initLength()
    }

    override fun onDraw(canvas: Canvas) {
        val sumOfData = data.sum()
        for ((index, value) in data.withIndex()) {
            canvas.save()
            val sectorCenterAngle = (startAngle + 360 * value.toFloat() / sumOfData / 2f).toDouble()
            canvas.translate(
                cos(Math.toRadians(sectorCenterAngle)).toFloat() * sectorCenterOffset,
                sin(Math.toRadians(sectorCenterAngle)).toFloat() * sectorCenterOffset
            )
            paint.color = colorValues[index].toInt()
            canvas.drawArc(
                xPosOfPieCenter - radiusOfPie,
                yPosOfPieCenter - radiusOfPie,
                xPosOfPieCenter + radiusOfPie,
                yPosOfPieCenter + radiusOfPie,
                startAngle,
                value.toFloat() * 360 / sumOfData,
                true,
                paint
            )
            startAngle += value.toFloat() * 360 / sumOfData
            canvas.restore()
        }
    }
}