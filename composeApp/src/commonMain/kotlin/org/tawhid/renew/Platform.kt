package org.tawhid.renew

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform