package com.thedroiddiv.todo

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.thedroiddiv.todo.data.DatabaseDriverFactory
import com.thedroiddiv.todo.data.SharedDatabase
import com.thedroiddiv.todo.data.TodoRepository
import com.thedroiddiv.todo.ui.TodoScreen
import com.thedroiddiv.todo.ui.TodoViewModel


@Composable
fun App(sharedDatabase: SharedDatabase) {
    val repository = remember(sharedDatabase) { TodoRepository(sharedDatabase) }
    val viewModel: TodoViewModel = viewModel { TodoViewModel(repository) }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            TodoScreen(viewModel)
        }
    }
}