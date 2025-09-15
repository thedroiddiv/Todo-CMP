package com.thedroiddiv.todo.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.thedroiddiv.todo.domain.Todo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
class TodoRepository(private val sharedDatabase: SharedDatabase) {

    suspend fun getAllTodos(): Flow<List<Todo>> {
        return sharedDatabase.invoke {
            todoDatabaseQueries.selectAll()
                .asFlow()
                .mapToList(Dispatchers.Default)
                .map { entities ->
                    entities.map { entity ->
                        Todo(
                            id = entity.id,
                            title = entity.title,
                            description = entity.description,
                            isCompleted = entity.isCompleted == 1L,
                            createdAt = Instant.fromEpochMilliseconds(entity.createdAt),
                            updatedAt = Instant.fromEpochMilliseconds(entity.updatedAt)
                        )
                    }
                }
        }
    }


    suspend fun insertTodo(todo: Todo) {
        val now = Clock.System.now().toEpochMilliseconds()
        sharedDatabase.invoke<Unit> {
            todoDatabaseQueries.insertTodo(
                title = todo.title,
                description = todo.description,
                isCompleted = if (todo.isCompleted) 1L else 0L,
                createdAt = now,
                updatedAt = now
            )
        }

    }

    suspend fun updateTodo(todo: Todo) {
        sharedDatabase.invoke<Unit> {
            todoDatabaseQueries.updateTodo(
                title = todo.title,
                description = todo.description,
                isCompleted = if (todo.isCompleted) 1L else 0L,
                updatedAt = Clock.System.now().toEpochMilliseconds(),
                id = todo.id
            )
        }
    }

    suspend fun deleteTodo(id: Long) {
        sharedDatabase.invoke<Unit> {
            todoDatabaseQueries.deleteTodo(id)
        }
    }

    suspend fun toggleTodoCompleted(id: Long, isCompleted: Boolean) {
        val now = Clock.System.now().toEpochMilliseconds()
        sharedDatabase.invoke<Unit> {
            if (isCompleted) {
                todoDatabaseQueries.markCompleted(now, id)
            } else {
                todoDatabaseQueries.markIncomplete(now, id)
            }
        }
    }
}