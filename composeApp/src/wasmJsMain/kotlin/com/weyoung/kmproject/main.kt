package com.weyoung.kmproject

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import androidx.navigation.ExperimentalBrowserHistoryApi
import androidx.navigation.bindToNavigation
import kotlinx.browser.document
import kotlinx.browser.window
import kotlinx.serialization.ExperimentalSerializationApi

@OptIn(ExperimentalComposeUiApi::class, ExperimentalBrowserHistoryApi::class,
    ExperimentalSerializationApi::class
)
fun main() {
    ComposeViewport(document.body!!) {
        App(
            onNavHostReady = { window.bindToNavigation(it) { entry ->
                val route = entry.destination.route.orEmpty()
                when (route) {
                    Destination.Songs.serializer().descriptor.serialName -> "#${Destination.Songs.label.lowercase()}"
                    Destination.Artists.serializer().descriptor.serialName -> "#${Destination.Artists.label.lowercase()}"
                    Destination.Albums.serializer().descriptor.serialName -> "#${Destination.Albums.label.lowercase()}"
                    else -> ""
                }
            } }
        )
    }
}