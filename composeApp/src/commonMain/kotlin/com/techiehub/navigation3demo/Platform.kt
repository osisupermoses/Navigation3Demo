package com.techiehub.navigation3demo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform