package com.tophat.opsc_database

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.tophat.opsc_database.databinding.EntryItemCellBinding

class EntryItemAdapter(
    private val entryItems: List<TaskItem>,
    private val clickListener: EntryItemClickListener
): RecyclerView.Adapter<EntryItemViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntryItemViewHolder {
        val from = LayoutInflater.from(parent.context)
        val binding = EntryItemCellBinding.inflate(from,parent,false)
        return EntryItemViewHolder(parent.context,binding, clickListener)
    }

    override fun getItemCount(): Int = entryItems.size

    override fun onBindViewHolder(holder: EntryItemViewHolder, position: Int) {
        holder.bindEntryItems(entryItems[position])
    }

}