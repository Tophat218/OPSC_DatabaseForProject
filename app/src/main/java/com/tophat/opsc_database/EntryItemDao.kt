package com.tophat.opsc_database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface EntryItemDao {
    @Query("SELECT * FROM entry_item_table ORDER BY id ASC")
    fun allTaskItems(): Flow<List<TaskItem>>
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntryItem(entryItem: TaskItem)
    @Update
    suspend fun updateEntryItem(entryItem: TaskItem)
}