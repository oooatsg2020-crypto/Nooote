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

class HashtagsActivity : AppCompatActivity() {
    private val viewModel: HashtagsViewModel by viewModels { ViewModelFactory(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hashtags)

        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationOnClickListener { finish() }

        val adapter = SimpleAdapter { item ->
            viewModel.deleteHashtag(item.id)
        }

        val list: RecyclerView = findViewById(R.id.hashtag_list)
        list.layoutManager = LinearLayoutManager(this)
        list.adapter = adapter

        val addButton: Button = findViewById(R.id.add_hashtag_button)
        addButton.setOnClickListener {
            showAddDialog(getString(R.string.new_hashtag)) { name ->
                viewModel.addHashtag(name)
            }
        }

        viewModel.hashtags.observe(this) { hashtags ->
            adapter.submitList(hashtags.map { SimpleItem(it.id, "#${it.name}") })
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
