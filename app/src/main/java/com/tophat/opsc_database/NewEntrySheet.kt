package com.tophat.opsc_database

import android.app.Activity
import android.app.Activity.RESULT_OK
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.graphics.drawable.BitmapDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.text.Editable
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.toBitmap
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.tophat.opsc_database.databinding.FragmentNewEntrySheetBinding


class NewEntrySheet(var taskItem: TaskItem?) : BottomSheetDialogFragment() {
    private lateinit var binding: FragmentNewEntrySheetBinding
    private lateinit var entryViewModel: EntryViewModel

    /*var pickedPhoto : Uri? = null
    var pickedBitMap : Bitmap? = null*/


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if(taskItem != null){
            binding.entryTitle.text = "Edit Text"
            val editable = Editable.Factory.getInstance()
            binding.amount.text = editable.newEditable(taskItem!!.amount)
            binding.date.text = editable.newEditable(taskItem!!.date)
            binding.start.text = editable.newEditable(taskItem!!.sTime)
            binding.end.text = editable.newEditable(taskItem!!.etime)
            binding.description.text = editable.newEditable(taskItem!!.desc)
            binding.category.text = editable.newEditable(taskItem!!.ccat)
            //val bt = editable.newEditable(taskItem!!.img)
            binding.imageCatch.setImageBitmap(taskItem!!.img)
        }else{
            binding.entryTitle.text = "New Entry"
        }

        super.onCreate(savedInstanceState)
        val activity = requireActivity()
        entryViewModel =ViewModelProvider(activity).get(EntryViewModel::class.java)
        binding.saveButton.setOnClickListener{
            saveAction()
        }

    }

    private fun saveAction() {
        val Vamount = binding.amount.text.toString()
        val Vdate = binding.date.text.toString()
        val Vstart = binding.start.text.toString()
        val Vend = binding.end.text.toString()
        val Vdesc = binding.description.text.toString()
        val Vcategory = binding.category.text.toString()
        binding.imageCatch.invalidate()
        //Found solution here: https://stackoverflow.com/questions/26865787/get-bitmap-from-imageview-in-android-l
        val drawable = binding.imageCatch.drawable
        val bitmap = drawable.toBitmap()
        val Vimage = bitmap
        if(taskItem == null){
            val newTask = TaskItem(Vamount,Vdate,Vstart,Vend,Vdesc,Vcategory,Vimage)
            entryViewModel.addEntryItem(newTask)
        }else{
            taskItem!!.amount = Vamount
            taskItem!!.date = Vdate
            taskItem!!.sTime = Vstart
            taskItem!!.etime = Vend
            taskItem!!.desc = Vdesc
            taskItem!!.ccat = Vcategory
            taskItem!!.img = Vimage
            entryViewModel.updateEntryItem(taskItem!!)
        }
        binding.amount.setText("")
        binding.date.setText("")
        binding.start.setText("")
        binding.end.setText("")
        binding.description.setText("")
        binding.category.setText("")
        binding.imageCatch.setImageBitmap(null)
        dismiss()
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentNewEntrySheetBinding.inflate(inflater,container,false)
        return binding.root
    }

    fun pickPhoto(view: View){
        val selectImageIntent = registerForActivityResult(ActivityResultContracts.GetContent()){
                uri -> binding.imageCatch.setImageURI(uri)
        }
        selectImageIntent.launch("image/*")
    }


}