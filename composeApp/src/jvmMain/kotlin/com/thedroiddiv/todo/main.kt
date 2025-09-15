package com.thedroiddiv.todo

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.thedroiddiv.todo.data.DatabaseDriverFactory
import com.thedroiddiv.todo.data.SharedDatabase
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Todo-CMP",
    ) {
        val driverFactory = DatabaseDriverFactory()
        val sharedDatabase = SharedDatabase(driverFactory)

        App(sharedDatabase)
    }
}