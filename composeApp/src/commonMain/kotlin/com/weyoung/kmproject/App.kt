package com.weyoung.kmproject

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import kmproject.composeapp.generated.resources.Res
import kmproject.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App(onNavHostReady: suspend (NavController) -> Unit = {}) {
    MaterialTheme {
        val navController = rememberNavController()
        val destinations =
            listOf(Destination.Songs, Destination.Artists, Destination.Albums)
        val startDestination = Destination.Songs
        var selectedDestination by rememberSaveable { mutableIntStateOf(destinations.indexOf(startDestination)) }

        Scaffold(
            bottomBar = {
                NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
                    destinations.forEachIndexed { index, destination ->
                        NavigationBarItem(
                            selected = selectedDestination == index,
                            onClick = {
                                navController.navigate(route = destination)
                                selectedDestination = index
                            },
                            icon = {
                                Icon(
                                    modifier = Modifier.height(56.dp).width(56.dp),
                                    painter = painterResource(Res.drawable.compose_multiplatform),
                                    contentDescription = destination.contentDescription
                                )
                            },
                            label = { Text(destination.label) }
                        )
                    }
                }
            }
        ) { contentPadding ->
            NavHost(navController, startDestination = startDestination, modifier = Modifier.padding(contentPadding)) {
                composable<Destination.Songs> {
                    Content()
                }
                composable<Destination.Artists> {
                    Content()
                }
                composable<Destination.Albums> {
                    Content()
                }
            }
            LaunchedEffect(navController) {
                onNavHostReady(navController)
            }
        }
    }
}

@Composable
private fun Content() {
    var showContent by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.primaryContainer)
            .safeContentPadding()
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Button(onClick = { showContent = !showContent }) {
            Text("Click me!")
        }
        AnimatedVisibility(showContent) {
            val greeting = remember { Greeting().greet() }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Image(painterResource(Res.drawable.compose_multiplatform), null)
                Text("Compose: $greeting")
            }
        }
    }
}