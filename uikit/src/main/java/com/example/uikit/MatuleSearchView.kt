package com.example.uikit

import android.content.Context
import android.text.Editable
import android.text.TextWatcher
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import androidx.core.view.isVisible
import com.example.uikit.databinding.ViewMatuleSearchBinding


class MatuleSearchView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val b = ViewMatuleSearchBinding.inflate(LayoutInflater.from(context), this, true)

    var text: String
        get() = b.et.text?.toString().orEmpty()
        set(value) { b.et.setText(value) }

    init {
        isClickable = true
        isFocusable = true

        b.et.setOnFocusChangeListener { _, hasFocus ->
            b.root.setBackgroundResource(if (hasFocus) R.drawable.bg_search_focused else R.drawable.bg_search_normal)
        }

        b.et.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                b.ivClear.isVisible = !s.isNullOrEmpty()
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })

        b.ivClear.setOnClickListener {
            b.et.setText("")
        }
    }

    fun setHint(hint: String) {
        b.et.hint = hint
    }

    fun setOnTextChanged(listener: (String) -> Unit) {
        b.et.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                listener(s?.toString().orEmpty())
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })
    }
}
