package com.example.uikit.select

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.uikit.databinding.ItemSelectOptionBinding

class SelectOptionsAdapter(
    private val onClick: (SelectOption) -> Unit
) : RecyclerView.Adapter<SelectOptionsAdapter.VH>() {

    private val items = mutableListOf<SelectOption>()

    fun submit(list: List<SelectOption>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    class VH(val b: ItemSelectOptionBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemSelectOptionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.b.tv.text = item.title
        holder.b.root.setOnClickListener { onClick(item) }
    }
}
