package io.akash.ecoshopcmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform