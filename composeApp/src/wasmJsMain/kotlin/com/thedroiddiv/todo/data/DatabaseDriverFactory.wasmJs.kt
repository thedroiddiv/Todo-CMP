package com.thedroiddiv.todo.data

import app.cash.sqldelight.async.coroutines.awaitCreate
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.worker.WebWorkerDriver
import com.thedroiddiv.todo.TodoDatabase
import org.w3c.dom.Worker

fun jsWorker(): Worker =
    js("""new Worker(new URL("./sqljs.worker.js", import.meta.url))""")


actual class DatabaseDriverFactory {
    actual suspend fun createDriver(dbName: String): SqlDriver {
        return WebWorkerDriver(jsWorker())
    }
}