package com.weyoung.kmproject

import kotlinx.serialization.Serializable

sealed interface Destination {
    @Serializable
    data object Songs : Destination {
        override val label: String = "Songs"
        override val contentDescription: String = "Songs List"
    }
    @Serializable
    data object Artists : Destination {
        override val label: String = "Artists"
        override val contentDescription: String = "Artists List"
    }
    @Serializable
    data object Albums : Destination {
        override val label: String = "Albums"
        override val contentDescription: String = "Albums List"
    }

    val label: String
    val contentDescription: String
}