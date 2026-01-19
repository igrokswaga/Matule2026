package com.example.uikit

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.SoundEffectConstants
import android.view.View
import android.widget.FrameLayout
import com.example.uikit.databinding.ViewMatuleSelectBinding

class MatuleSelectView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val binding = ViewMatuleSelectBinding.inflate(LayoutInflater.from(context), this, true)

    var placeholder: String = ""
        set(value) { field = value; render() }

    var value: String? = null
        set(v) { field = v; render() }

    init {
        val a = context.obtainStyledAttributes(attrs, R.styleable.MatuleSelectView)
        placeholder = a.getString(R.styleable.MatuleSelectView_matulePlaceholder).orEmpty()
        value = a.getString(R.styleable.MatuleSelectView_matuleValue)
        a.recycle()


        isClickable = true
        isFocusable = true


        binding.root.setOnClickListener {
            playSoundEffect(SoundEffectConstants.CLICK)
            performClick()
        }

        binding.ivChevron.setOnClickListener {
            playSoundEffect(SoundEffectConstants.CLICK)
            performClick()
        }

        render()
    }

    override fun setOnClickListener(l: OnClickListener?) {

        super.setOnClickListener(l)
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }

    private fun render() {
        val v = value
        if (v.isNullOrBlank()) {
            binding.tvValue.text = placeholder
            binding.tvValue.setTextColor(context.getColor(R.color.matule_placeholder))
        } else {
            binding.tvValue.text = v
            binding.tvValue.setTextColor(context.getColor(R.color.matule_black))
        }
    }
}
