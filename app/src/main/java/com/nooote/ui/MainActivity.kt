package com.nooote.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.nooote.R

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels { ViewModelFactory(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        toolbar.inflateMenu(R.menu.menu_main)
        toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.menu_sort_created -> viewModel.setSortMode(MainViewModel.SortMode.CREATED)
                R.id.menu_sort_due -> viewModel.setSortMode(MainViewModel.SortMode.DUE)
                R.id.menu_groups -> startActivity(Intent(this, GroupsActivity::class.java))
                R.id.menu_hashtags -> startActivity(Intent(this, HashtagsActivity::class.java))
            }
            true
        }

        val adapter = TaskAdapter { task ->
            val intent = Intent(this, AddEditTaskActivity::class.java)
            intent.putExtra(AddEditTaskActivity.EXTRA_TASK_ID, task.task.id)
            startActivity(intent)
        }

        val list: RecyclerView = findViewById(R.id.task_list)
        list.layoutManager = LinearLayoutManager(this)
        list.adapter = adapter

        val filterGroup: EditText = findViewById(R.id.filter_group_input)
        val filterHashtag: EditText = findViewById(R.id.filter_hashtag_input)
        val applyFilter: Button = findViewById(R.id.apply_filter_button)

        applyFilter.setOnClickListener {
            viewModel.setFilters(filterGroup.text.toString(), filterHashtag.text.toString())
        }

        val addButton: FloatingActionButton = findViewById(R.id.add_task_fab)
        addButton.setOnClickListener {
            startActivity(Intent(this, AddEditTaskActivity::class.java))
        }

        viewModel.tasks.observe(this) { tasks ->
            adapter.submitList(tasks)
        }
    }
}
