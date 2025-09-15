package com.thedroiddiv.todo.data

import app.cash.sqldelight.async.coroutines.awaitCreate
import com.thedroiddiv.todo.TodoDatabase

class SharedDatabase(private val driverFactory: DatabaseDriverFactory) {
    lateinit var database: TodoDatabase

    private suspend fun initDatabase() {
        if (!::database.isInitialized) {
            val driver = driverFactory.createDriver("todo.db")
            database = TodoDatabase(driver).also {
                TodoDatabase.Schema.awaitCreate(driver)
            }
        }
    }

    suspend operator fun <R> invoke(block: suspend TodoDatabase.() -> R): R {
        initDatabase()
        return block(database)
    }
}