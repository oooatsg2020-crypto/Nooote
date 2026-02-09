package com.nooote.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nooote.R

data class SimpleItem(val id: Long, val name: String)

class SimpleAdapter(
    private val onLongClick: (SimpleItem) -> Unit
) : RecyclerView.Adapter<SimpleAdapter.SimpleViewHolder>() {

    private val items = mutableListOf<SimpleItem>()

    fun submitList(newItems: List<SimpleItem>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SimpleViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_simple, parent, false)
        return SimpleViewHolder(view)
    }

    override fun onBindViewHolder(holder: SimpleViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class SimpleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val name: TextView = itemView.findViewById(R.id.item_name)

        fun bind(item: SimpleItem) {
            name.text = item.name
            itemView.setOnLongClickListener {
                onLongClick(item)
                true
            }
        }
    }
}
