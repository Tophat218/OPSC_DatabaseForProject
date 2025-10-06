package com.tophat.opsc_database

import android.app.Application

class ListApplication: Application() {
    private val database by lazy { EntryItemDatabase.getDatabase(this) }
    val repository by lazy {EntryItemRepository(database.entryItemDao())}
}