package com.thedroiddiv.todo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform