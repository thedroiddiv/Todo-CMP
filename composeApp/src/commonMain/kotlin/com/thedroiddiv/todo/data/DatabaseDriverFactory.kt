package com.thedroiddiv.todo.data

import app.cash.sqldelight.db.SqlDriver

expect class DatabaseDriverFactory {
    suspend fun createDriver(dbName: String): SqlDriver
}