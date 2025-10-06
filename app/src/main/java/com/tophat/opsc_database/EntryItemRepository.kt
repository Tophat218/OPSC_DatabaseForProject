package com.tophat.opsc_database

import androidx.annotation.WorkerThread
import kotlinx.coroutines.flow.Flow

class EntryItemRepository(private val entryItemDao: EntryItemDao) {
    val allEntryItems: Flow<List<TaskItem>> = entryItemDao.allTaskItems()

    @WorkerThread
    suspend fun insertEntryItem(taskItem: TaskItem){
        entryItemDao.insertEntryItem(taskItem)
    }
    @WorkerThread
    suspend fun updateEntryItem(taskItem: TaskItem){
        entryItemDao.updateEntryItem(taskItem)
    }

}