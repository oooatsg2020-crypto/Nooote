package com.nooote.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.core.widget.doAfterTextChanged
import com.nooote.R

class AddEditTaskActivity : ComponentActivity() {
    private val viewModel: TaskEditorViewModel by viewModels { ViewModelFactory(this) }
    private var taskId: Long? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_task)

        val titleInput: EditText = findViewById(R.id.title_input)
        val descriptionInput: EditText = findViewById(R.id.description_input)
        val dueDateInput: EditText = findViewById(R.id.due_date_input)
        val groupsInput: EditText = findViewById(R.id.groups_input)
        val hashtagsInput: EditText = findViewById(R.id.hashtags_input)
        val saveButton: Button = findViewById(R.id.save_button)
        val deleteButton: Button = findViewById(R.id.delete_button)

        taskId = intent.getLongExtra(EXTRA_TASK_ID, -1L).takeIf { it != -1L }

        if (taskId != null) {
            viewModel.loadTask(taskId!!)
        } else {
            deleteButton.isEnabled = false
        }

        viewModel.task.observe(this) { taskWithDetails ->
            taskWithDetails?.let { task ->
                titleInput.setText(task.task.title)
                descriptionInput.setText(task.task.description)
                dueDateInput.setText(task.task.dueAt?.let { DateUtils.formatDate(it) } ?: "")
                groupsInput.setText(task.groups.joinToString(", ") { it.name })
                hashtagsInput.setText(task.hashtags.joinToString(", ") { it.name })
            }
        }

        descriptionInput.doAfterTextChanged { text ->
            if (titleInput.text.isNullOrBlank()) {
                val description = text?.toString().orEmpty().trim()
                val generated = if (description.length <= 30) description else description.take(30) + "..."
                titleInput.setText(generated)
                titleInput.setSelection(titleInput.text.length)
            }
        }

        saveButton.setOnClickListener {
            viewModel.saveTask(
                taskId = taskId,
                titleInput = titleInput.text.toString(),
                description = descriptionInput.text.toString(),
                dueDateInput = dueDateInput.text.toString(),
                groupsInput = groupsInput.text.toString(),
                hashtagsInput = hashtagsInput.text.toString()
            )
            finish()
        }

        deleteButton.setOnClickListener {
            taskId?.let { id ->
                viewModel.deleteTask(id)
            }
            finish()
        }
    }

    companion object {
        const val EXTRA_TASK_ID = "extra_task_id"
    }
}
