package com.tophat.opsc_database

import android.content.Context
import androidx.recyclerview.widget.RecyclerView
import com.tophat.opsc_database.databinding.EntryItemCellBinding

class EntryItemViewHolder(
    private val context: Context,
    private val binding: EntryItemCellBinding,
    private val clickListener: EntryItemClickListener
): RecyclerView.ViewHolder(binding.root) {
    fun bindEntryItems(taskItem: TaskItem){
        binding.amount.text = taskItem.amount
        binding.date.text = taskItem.date
        binding.entryCellContainer.setOnClickListener{
            clickListener.editEntryItem(taskItem)
        }
    }
}