package com.example.uikit

import android.content.Context
import android.text.method.PasswordTransformationMethod
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import androidx.core.view.isVisible
import com.example.uikit.databinding.ViewMatuleInputBinding


class MatuleInputView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val binding = ViewMatuleInputBinding.inflate(LayoutInflater.from(context), this, true)

    enum class State { NORMAL, FOCUSED, ERROR, DISABLED }

    private var isPasswordMode = false
    private var isPasswordVisible = false
    private var forcedState: State? = null

    var state: State
        get() = forcedState ?: currentAutoState()
        set(value) {
            forcedState = value
            applyState(value)
        }

    var label: String?
        get() = binding.tvLabel.text?.toString()
        set(value) {
            binding.tvLabel.text = value
            binding.tvLabel.isVisible = !value.isNullOrBlank()
        }

    var hint: String?
        get() = binding.et.hint?.toString()
        set(value) { binding.et.hint = value }

    var text: String
        get() = binding.et.text?.toString().orEmpty()
        set(value) { binding.et.setText(value) }

    init {
        val a = context.obtainStyledAttributes(attrs, R.styleable.MatuleInputView)

        label = a.getString(R.styleable.MatuleInputView_matuleLabel)
        hint = a.getString(R.styleable.MatuleInputView_matuleHint)
        text = a.getString(R.styleable.MatuleInputView_matuleText).orEmpty()

        val err = a.getString(R.styleable.MatuleInputView_matuleErrorText)
        if (!err.isNullOrBlank()) setError(err) else clearError()

        val st = a.getInt(R.styleable.MatuleInputView_matuleState, -1)
        if (st != -1) {
            forcedState = when (st) {
                1 -> State.FOCUSED
                2 -> State.ERROR
                3 -> State.DISABLED
                else -> State.NORMAL
            }
        }

        isPasswordMode = a.getBoolean(R.styleable.MatuleInputView_matulePassword, false)
        a.recycle()

        setupPasswordIfNeeded()
        setupFocusAutoState()

        applyState(state)
    }

    fun setError(message: String) {
        binding.tvError.text = message
        binding.tvError.isVisible = true
        forcedState = State.ERROR
        applyState(State.ERROR)
    }

    fun clearError() {
        binding.tvError.isVisible = false
        if (forcedState == State.ERROR) forcedState = null
        applyState(state)
    }

    private fun setupFocusAutoState() {
        binding.et.setOnFocusChangeListener { _, _ ->
            if (forcedState == null) applyState(currentAutoState())
        }
    }

    private fun currentAutoState(): State {
        if (!isEnabled) return State.DISABLED
        if (binding.tvError.isVisible) return State.ERROR
        return if (binding.et.hasFocus()) State.FOCUSED else State.NORMAL
    }

    private fun setupPasswordIfNeeded() {
        binding.ivEndIcon.isVisible = isPasswordMode
        if (!isPasswordMode) return

        applyPasswordVisibility(false)

        binding.ivEndIcon.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            applyPasswordVisibility(isPasswordVisible)
        }
    }

    private fun applyPasswordVisibility(visible: Boolean) {
        val cursor = binding.et.selectionStart.coerceAtLeast(0)

        if (visible) {
            binding.et.transformationMethod = null
            binding.ivEndIcon.setImageResource(R.drawable.eye_off_an_inner_journey___iconsvg_co)
        } else {
            binding.et.transformationMethod = PasswordTransformationMethod.getInstance()
            binding.ivEndIcon.setImageResource(R.drawable.group_1)
        }

        // восстановим курсор
        binding.et.setSelection(cursor.coerceAtMost(binding.et.text?.length ?: 0))
    }

    private fun applyState(s: State) {
        when (s) {
            State.NORMAL -> {
                isEnabled = true
                binding.et.isEnabled = true
                binding.fieldContainer.setBackgroundResource(R.drawable.bg_input_normal)
                binding.fieldContainer.alpha = 1f
            }
            State.FOCUSED -> {
                isEnabled = true
                binding.et.isEnabled = true
                binding.fieldContainer.setBackgroundResource(R.drawable.bg_input_focused)
                binding.fieldContainer.alpha = 1f
            }
            State.ERROR -> {
                isEnabled = true
                binding.et.isEnabled = true
                binding.fieldContainer.setBackgroundResource(R.drawable.bg_input_error)
                binding.fieldContainer.alpha = 1f
            }
            State.DISABLED -> {
                isEnabled = false
                binding.et.isEnabled = false
                binding.fieldContainer.setBackgroundResource(R.drawable.bg_input_disabled)
                binding.fieldContainer.alpha = 0.6f
            }
        }
    }
}
