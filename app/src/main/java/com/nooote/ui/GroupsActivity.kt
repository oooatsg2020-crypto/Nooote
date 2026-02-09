package com.nooote.ui

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.nooote.R

class GroupsActivity : AppCompatActivity() {
    private val viewModel: GroupsViewModel by viewModels { ViewModelFactory(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_groups)

        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationOnClickListener { finish() }

        val adapter = SimpleAdapter { item ->
            viewModel.deleteGroup(item.id)
        }

        val list: RecyclerView = findViewById(R.id.group_list)
        list.layoutManager = LinearLayoutManager(this)
        list.adapter = adapter

        val addButton: Button = findViewById(R.id.add_group_button)
        addButton.setOnClickListener {
            showAddDialog(getString(R.string.new_group)) { name ->
                viewModel.addGroup(name)
            }
        }

        viewModel.groups.observe(this) { groups ->
            adapter.submitList(groups.map { SimpleItem(it.id, it.name) })
        }
    }

    private fun showAddDialog(title: String, onAdd: (String) -> Unit) {
        val input = android.widget.EditText(this)
        AlertDialog.Builder(this)
            .setTitle(title)
            .setView(input)
            .setPositiveButton("OK") { _, _ ->
                onAdd(input.text.toString())
            }
            .setNegativeButton("Отмена", null)
            .show()
    }
}
