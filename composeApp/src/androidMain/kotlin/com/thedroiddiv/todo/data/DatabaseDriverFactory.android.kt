package com.thedroiddiv.todo.data

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.thedroiddiv.todo.TodoDatabase

actual class DatabaseDriverFactory(private val context: Context) {
    actual suspend fun createDriver(dbName: String): SqlDriver {
        return AndroidSqliteDriver(
            schema = TodoDatabase.Schema,
            context = context,
            name = dbName
        )
    }
}