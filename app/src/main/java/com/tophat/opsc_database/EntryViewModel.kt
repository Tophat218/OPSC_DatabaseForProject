package com.tophat.opsc_database

import android.graphics.Bitmap
import android.widget.ImageView
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import java.util.UUID

class EntryViewModel(private val repository: EntryItemRepository): ViewModel() {
    var entryItems: LiveData<List<TaskItem>> = repository.allEntryItems.asLiveData()

    fun addEntryItem(newEntry: TaskItem) = viewModelScope.launch {
        repository.insertEntryItem(newEntry)
    }
    fun updateEntryItem(taskItem: TaskItem) = viewModelScope.launch{
        repository.updateEntryItem(taskItem)

    }


}
class EntryItemModelFactory(private val repository: EntryItemRepository): ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(EntryViewModel::class.java))
            return EntryViewModel(repository) as T

        throw IllegalArgumentException("Unknown Class for View Model")
    }
}