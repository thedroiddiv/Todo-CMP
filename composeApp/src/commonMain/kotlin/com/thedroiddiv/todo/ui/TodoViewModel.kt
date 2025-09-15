package com.thedroiddiv.todo.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thedroiddiv.todo.data.TodoRepository
import com.thedroiddiv.todo.domain.Todo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
class TodoViewModel(private val repository: TodoRepository) : ViewModel() {
    private val _todos = MutableStateFlow<List<Todo>>(emptyList())
    val todos: StateFlow<List<Todo>> = _todos.asStateFlow()

    private val _newTodoTitle = MutableStateFlow("")
    val newTodoTitle: StateFlow<String> = _newTodoTitle.asStateFlow()

    private val _newTodoDescription = MutableStateFlow("")
    val newTodoDescription: StateFlow<String> = _newTodoDescription.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllTodos().collect {
                _todos.value = it
            }
        }
    }

    fun updateNewTodoTitle(title: String) {
        _newTodoTitle.value = title
    }

    fun updateNewTodoDescription(description: String) {
        _newTodoDescription.value = description
    }

    fun addTodo() {
        println("Adding todo: ${_newTodoTitle.value}")
        if (_newTodoTitle.value.isNotBlank()) {
            viewModelScope.launch {
                val now = Clock.System.now()
                println("Adding todo: ${_newTodoTitle.value}")
                repository.insertTodo(
                    Todo(
                        title = _newTodoTitle.value.trim(),
                        description = _newTodoDescription.value.trim().ifEmpty { null },
                        createdAt = now,
                        updatedAt = now
                    )
                )
                _newTodoTitle.value = ""
                _newTodoDescription.value = ""
            }
        }
    }

    fun toggleTodo(todo: Todo) {
        viewModelScope.launch {
            repository.toggleTodoCompleted(todo.id, !todo.isCompleted)
        }
    }

    fun deleteTodo(todo: Todo) {
        viewModelScope.launch {
            repository.deleteTodo(todo.id)
        }
    }
}