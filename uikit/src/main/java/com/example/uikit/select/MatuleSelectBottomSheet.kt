package com.example.uikit.select

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.uikit.databinding.BsSelectBinding
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class MatuleSelectBottomSheet(
    private val title: String,
    private val options: List<SelectOption>,
    private val onSelected: (SelectOption) -> Unit
) : BottomSheetDialogFragment() {

    private var _b: BsSelectBinding? = null
    private val b get() = _b!!

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = BottomSheetDialog(requireContext())

        dialog.setOnShowListener { d ->
            val bs = d as BottomSheetDialog
            val bottomSheet =
                bs.findViewById<View>(com.google.android.material.R.id.design_bottom_sheet)
                    ?: return@setOnShowListener

            val behavior = BottomSheetBehavior.from(bottomSheet)
            behavior.state = BottomSheetBehavior.STATE_EXPANDED
            behavior.skipCollapsed = true
        }

        return dialog
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: android.view.ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _b = BsSelectBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        b.tvTitle.text = title

        b.rv.layoutManager = LinearLayoutManager(requireContext())

        val adapter = SelectOptionsAdapter { option ->
            onSelected(option)
            dismiss()
        }
        b.rv.adapter = adapter
        adapter.submit(options)
    }

    override fun onDestroyView() {
        _b = null
        super.onDestroyView()
    }
}
