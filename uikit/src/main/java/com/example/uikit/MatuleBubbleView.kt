package com.example.uikit

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import com.example.uikit.databinding.ViewMatuleBubbleBinding


class MatuleBubbleView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val b = ViewMatuleBubbleBinding.inflate(LayoutInflater.from(context), this, true)

    fun setIcon(iconRes: Int) {
        b.ivIcon.setImageResource(iconRes)
    }
}
