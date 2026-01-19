package com.example.uikit

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import androidx.core.view.isVisible
import com.example.uikit.databinding.ViewMatuleButtonBinding


class MatuleButtonView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val binding = ViewMatuleButtonBinding.inflate(LayoutInflater.from(context), this, true)

    enum class Type { PRIMARY, SECONDARY, GHOST, CHIPS, CART, LOGIN, BUBBLE }
    enum class State { ENABLED, DISABLED, LOADING }

    var type: Type = Type.PRIMARY
        set(value) { field = value; applyStyle() }

    var state: State = State.ENABLED
        set(value) { field = value; applyState() }

    var text: String
        get() = binding.btn.text?.toString().orEmpty()
        set(value) { binding.btn.text = value }

    init {
        val a = context.obtainStyledAttributes(attrs, R.styleable.MatuleButtonView)
        text = a.getString(R.styleable.MatuleButtonView_matuleButtonText).orEmpty()

        type = when (a.getInt(R.styleable.MatuleButtonView_matuleButtonType, 0)) {
            1 -> Type.SECONDARY
            2 -> Type.GHOST
            3 -> Type.CHIPS
            4 -> Type.CART
            5 -> Type.LOGIN
            6 -> Type.BUBBLE
            else -> Type.PRIMARY
        }

        state = when (a.getInt(R.styleable.MatuleButtonView_matuleButtonState, 0)) {
            1 -> State.DISABLED
            2 -> State.LOADING
            else -> State.ENABLED
        }
        a.recycle()

        applyStyle()
        applyState()
    }

    private fun applyStyle() {
        val btn = binding.btn


        btn.cornerRadius = resources.getDimensionPixelSize(R.dimen.radius_12)

        when (type) {
            Type.PRIMARY -> {
                btn.setBackgroundColor(context.getColor(R.color.matule_accent))
                btn.setTextColor(context.getColor(R.color.matule_white))
            }
            Type.SECONDARY -> {
                btn.setBackgroundColor(context.getColor(R.color.matule_accent_inactive))
                btn.setTextColor(context.getColor(R.color.matule_white))
            }
            Type.GHOST -> {
                btn.setBackgroundColor(context.getColor(R.color.matule_white))
                btn.strokeWidth = 2
                btn.setStrokeColorResource(R.color.matule_accent)
                btn.setTextColor(context.getColor(R.color.matule_accent))
            }
            Type.CHIPS -> {
                btn.layoutParams.height = resources.getDimensionPixelSize(R.dimen.sp_32)
                btn.setBackgroundColor(context.getColor(R.color.matule_accent))
                btn.setTextColor(context.getColor(R.color.matule_white))
            }
            Type.CART -> {
                btn.setBackgroundColor(context.getColor(R.color.matule_accent))
                btn.setTextColor(context.getColor(R.color.matule_white))
            }
            Type.LOGIN -> {
                btn.setBackgroundColor(context.getColor(R.color.matule_white))
                btn.strokeWidth = 1
                btn.setStrokeColorResource(R.color.matule_input_stroke)
                btn.setTextColor(context.getColor(R.color.matule_black))
            }
            Type.BUBBLE -> {
                btn.layoutParams.width = resources.getDimensionPixelSize(R.dimen.sp_48)
                btn.layoutParams.height = resources.getDimensionPixelSize(R.dimen.sp_48)
                btn.text = ""
                btn.setBackgroundColor(context.getColor(R.color.matule_input_bg))
            }
        }

        btn.requestLayout()
    }

    private fun applyState() {
        val btn = binding.btn
        when (state) {
            State.ENABLED -> {
                binding.progress.isVisible = false
                btn.isEnabled = true
                btn.alpha = 1f
            }
            State.DISABLED -> {
                binding.progress.isVisible = false
                btn.isEnabled = false
                btn.alpha = 0.5f
            }
            State.LOADING -> {
                binding.progress.isVisible = true
                btn.isEnabled = false
                btn.alpha = 1f
            }
        }
    }

    fun setOnClick(action: () -> Unit) {
        binding.btn.setOnClickListener { action() }
    }
}
