package com.example.uikit

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import com.example.uikit.databinding.ViewMatuleHeaderBinding


class MatuleHeaderView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val b = ViewMatuleHeaderBinding.inflate(LayoutInflater.from(context), this, true)

    fun setTitle(title: String) {
        b.tvTitle.text = title
    }

    fun setLeftIcon(iconRes: Int) {
        b.bubbleLeft.setIcon(iconRes)
    }

    fun setRightIcon(iconRes: Int) {
        b.bubbleRight.setIcon(iconRes)
    }

    fun setOnLeftClick(action: () -> Unit) {
        b.bubbleLeft.setOnClickListener { action() }
    }

    fun setOnRightClick(action: () -> Unit) {
        b.bubbleRight.setOnClickListener { action() }
    }
}
