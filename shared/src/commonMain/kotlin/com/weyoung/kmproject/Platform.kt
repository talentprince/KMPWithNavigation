package com.weyoung.kmproject

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform