package edu.umn.cs.csci3081w.zhan9303.android.tasks.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import edu.umn.cs.csci3081w.zhan9303.android.tasks.data.TaskEntity

import top.yukonga.miuix.kmp.basic.FloatingActionButton
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.theme.MiuixTheme

import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.ButtonDefaults
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.Checkbox
import top.yukonga.miuix.kmp.basic.Scaffold
import top.yukonga.miuix.kmp.basic.SmallTopAppBar
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextField
import top.yukonga.miuix.kmp.overlay.OverlayBottomSheet
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun TasksScreen(
    viewModel: TaskViewModel
) {
    val tasks by viewModel
        .getAllTasks()
        .observeAsState(emptyList())

    var showEditor by remember { mutableStateOf(false) }
    var editingTask by remember { mutableStateOf<TaskEntity?>(null) }

    val activeTasks = tasks.filter { !it.isCompleted() }
    val completedTasks = tasks.filter { it.isCompleted() }

    Scaffold(
        topBar = {
            SmallTopAppBar(
                title = "Celia Tasks"
            )
        },
        floatingActionButton = {
            AddTaskButton(
                onClick = {
                    editingTask = null
                    showEditor = true
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // Task summary
            Card(
                modifier = Modifier.fillMaxWidth(),
                insideMargin = PaddingValues(16.dp)
            ) {
                Column {
                    Text(text = "${activeTasks.size} tasks remaining")
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "${completedTasks.size} completed")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Task list or empty state
            if (tasks.isEmpty()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("No tasks yet")
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "Tap Add task to create your first task")
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Active tasks
                    if (activeTasks.isNotEmpty()) {
                        item {
                            Text("To do")
                        }

                        items(
                            items = activeTasks,
                            key = { it.id }
                        ) { task ->
                            TaskItem(
                                task = task,
                                onToggle = { viewModel.toggleTaskCompleted(task) },
                                onEdit = {
                                    editingTask = task
                                    showEditor = true
                                },
                                onDelete = { viewModel.deleteTask(task) }
                            )
                        }
                    }

                    // Completed tasks
                    if (completedTasks.isNotEmpty()) {
                        item {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Completed")
                        }

                        items(
                            items = completedTasks,
                            key = { it.id }
                        ) { task ->
                            TaskItem(
                                task = task,
                                onToggle = { viewModel.toggleTaskCompleted(task) },
                                onEdit = {
                                    editingTask = task
                                    showEditor = true
                                },
                                onDelete = { viewModel.deleteTask(task) }
                            )
                        }
                    }
                }
            }
        }

        // Kept inside Scaffold so OverlayBottomSheet can attach to its overlay host
        TaskEditorBottomSheet(
            show = showEditor,
            task = editingTask,
            onDismiss = {
                showEditor = false
                editingTask = null
            },
            onSave = { title, description, deadline ->
                val currentTask = editingTask
                if (currentTask == null) {
                    viewModel.addTask(
                        title.trim(),
                        description.trim(),
                        deadline
                    )
                } else {
                    currentTask.setTitle(title.trim())
                    currentTask.setDescription(description.trim())
                    currentTask.setDeadline(deadline)
                    viewModel.updateTask(currentTask)
                }

                showEditor = false
                editingTask = null
            }
        )
    }
}

@Composable
private fun TaskItem(
    task: TaskEntity,
    onToggle: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val currentLocale = remember { Locale.getDefault() }

    Card(
        modifier = Modifier.fillMaxWidth(),
        insideMargin = PaddingValues(12.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    state = if (task.isCompleted()) {
                        ToggleableState.On
                    } else {
                        ToggleableState.Off
                    },
                    onClick = onToggle
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = task.getTitle(),
                        textDecoration = if (task.isCompleted()) {
                            TextDecoration.LineThrough
                        } else {
                            TextDecoration.None
                        }
                    )

                    if (task.getDescription().isNotBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = task.getDescription())
                    }

                    task.getDeadline()?.let { deadline ->
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Due: ${
                                SimpleDateFormat(
                                    "MMM d, yyyy",
                                    currentLocale
                                ).format(Date(deadline))
                            }"
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Edit and delete actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Button(onClick = onEdit) {
                    Text("Edit")
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(onClick = onDelete) {
                    Text("Delete")
                }
            }
        }
    }
}

@Composable
private fun TaskEditorBottomSheet(
    show: Boolean,
    task: TaskEntity?,
    onDismiss: () -> Unit,
    onSave: (String, String, Long?) -> Unit
) {
    var title by remember(show, task) {
        mutableStateOf(task?.getTitle() ?: "")
    }

    var description by remember(show, task) {
        mutableStateOf(task?.getDescription() ?: "")
    }

    var deadlineText by remember(show, task) {
        mutableStateOf(
            task?.getDeadline()?.let {
                SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(it))
            } ?: ""
        )
    }

    var deadlineError by remember(show, task) {
        mutableStateOf(false)
    }

    OverlayBottomSheet(
        show = show,
        title = if (task == null) "New task" else "Edit task",
        renderInRootScaffold = true,
        onDismissRequest = onDismiss
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Title
            TextField(
                value = title,
                onValueChange = { title = it },
                label = "Title",
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Description
            TextField(
                value = description,
                onValueChange = { description = it },
                label = "Description",
                modifier = Modifier.fillMaxWidth()
            )

            // Deadline
            TextField(
                value = deadlineText,
                onValueChange = {
                    deadlineText = it
                    deadlineError = false
                },
                label = "Deadline (yyyy-MM-dd)",
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            if (deadlineError) {
                Text(text = "Please enter a valid date.")
            }

            Text(text = "Leave the deadline empty if this task has no due date.")

            Spacer(modifier = Modifier.height(4.dp))

            // Sheet actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    modifier = Modifier.weight(1f),
                    onClick = onDismiss
                ) {
                    Text("Cancel")
                }

                Button(
                    modifier = Modifier.weight(1f),
                    onClick = {
                        if (title.isBlank()) {
                            return@Button
                        }

                        val deadline = if (deadlineText.isBlank()) {
                            null
                        } else {
                            try {
                                SimpleDateFormat(
                                    "yyyy-MM-dd",
                                    Locale.US
                                ).apply {
                                    isLenient = false
                                }.parse(deadlineText)?.time
                            } catch (e: Exception) {
                                null
                            }
                        }

                        if (deadlineText.isNotBlank() && deadline == null) {
                            deadlineError = true
                            return@Button
                        }

                        onSave(title, description, deadline)
                    }
                ) {
                    Text("Save")
                }
            }
        }
    }
}

@Composable
fun AddTaskButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.buttonColorsPrimary()
    ) {
        Text("+")
    }
}
