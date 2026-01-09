package com.example.customview_hencoder1

import android.content.Context
import android.content.res.Resources
import android.graphics.BitmapFactory
import android.util.TypedValue
import android.view.View
import kotlin.apply

object Utils {
    fun dp2px(
        dp: Float
    ): Float {
        return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, Resources.getSystem().displayMetrics)
    }

//    fun getCompressedBitmapFromImage(
//        width: Int,
//        height: Int,
//        resId: Int,
//        resources: Resources
//    ) {
//        val originBitmap = BitmapFactory.decodeResource()
//
//    }
}