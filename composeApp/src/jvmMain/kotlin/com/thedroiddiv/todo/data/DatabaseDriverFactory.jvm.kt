package com.thedroiddiv.todo.data

import app.cash.sqldelight.async.coroutines.awaitCreate
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.thedroiddiv.todo.TodoDatabase
import java.io.File

actual class DatabaseDriverFactory {
    actual suspend fun createDriver(dbName: String): SqlDriver {
        val databasePath = File(System.getProperty("java.io.tmpdir"), dbName)
        val driver = JdbcSqliteDriver(url = "jdbc:sqlite:${databasePath.absolutePath}")
        return driver
    }
}