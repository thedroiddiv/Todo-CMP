package com.thedroiddiv.todo

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.thedroiddiv.todo.data.DatabaseDriverFactory
import com.thedroiddiv.todo.data.SharedDatabase
import kotlinx.browser.document

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport(document.body!!) {
        val driverFactory = DatabaseDriverFactory()
        val sharedDatabase = SharedDatabase(driverFactory)

        App(sharedDatabase)
    }
}