package com.tophat.opsc_database

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.tophat.opsc_database.ui.theme.OPSC_DatabaseTheme
import com.tophat.opsc_database.databinding.MainActivityBinding

class MainActivity : AppCompatActivity(), EntryItemClickListener {
    private lateinit var binding : MainActivityBinding
    private val entryViewModel: EntryViewModel by viewModels {
        EntryItemModelFactory((application as ListApplication).repository)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = MainActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.newEntryButton.setOnClickListener{
            NewEntrySheet(null).show(supportFragmentManager, "newEntryTag")
        }
        binding.newCategoryButton.setOnClickListener{
            //make category list
        }
        setRecyclerView()

    }

    private fun setRecyclerView() {
        val mainActivity = this
        entryViewModel.entryItems.observe(this){
            binding.listRecyclerView.apply {
                layoutManager = LinearLayoutManager(applicationContext)
                adapter = EntryItemAdapter(it, mainActivity)
            }
        }
    }

    override fun editEntryItem(taskItem: TaskItem) {
        NewEntrySheet(taskItem).show(supportFragmentManager, "newEntryTag")
    }
}

