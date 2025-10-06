package com.tophat.opsc_database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
@Database(entities = [TaskItem::class], version = 1, exportSchema = false)
abstract class EntryItemDatabase: RoomDatabase() {
    abstract fun entryItemDao(): EntryItemDao
    companion object{
        @Volatile
        private var INSTANCE: EntryItemDatabase? = null
        fun getDatabase(context: Context): EntryItemDatabase{
            return INSTANCE ?: synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    EntryItemDatabase::class.java,
                    "entry_item_database"
                ).build()
                INSTANCE = instance
                instance

            }
        }
    }
}