package com.example.customview_hencoder1

import android.content.Context
import android.content.res.Resources
import android.util.TypedValue
import android.view.View

object Utils {
    fun dp2px(
        dp: Float
    ): Float {
        return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, Resources.getSystem().displayMetrics)
    }
}