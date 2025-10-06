package com.tophat.opsc_database

import android.graphics.Bitmap
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID
@Entity(tableName = "entry_item_table")
class TaskItem (
    @ColumnInfo(name = "amount") var amount: String,
    @ColumnInfo(name = "date") var date: String,
    @ColumnInfo(name = "startTime") var sTime: String,
    @ColumnInfo(name = "endTime") var etime: String,
    @ColumnInfo(name = "description") var desc: String,
    @ColumnInfo(name = "category") var ccat: String,
    @ColumnInfo(name = "image") var img: Bitmap,
    @PrimaryKey(autoGenerate = true) var id: Int = 0
){


}