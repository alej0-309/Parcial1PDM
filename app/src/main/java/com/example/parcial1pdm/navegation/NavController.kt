package com.example.parcial1pdm.navegation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.parcial1pdm.ui.screen.MainMenu
import com.example.parcial1pdm.ui.screen.OrderScreen
import kotlinx.serialization.Serializable


@Serializable
data object Home
@Serializable
data class Detail(val id: String)

@Composable
fun NavigationController(){
    val backStack = remember { mutableStateListOf<Any>(Home) }

    NavDisplay(
        backStack = backStack,
        onBack = {backStack.removeLastOrNull()},
        entryProvider = { key ->
            when(key){
                is Home -> NavEntry(key){
                    MainMenu()
                }
                is Detail -> NavEntry(key){
                    OrderScreen()
                }
                else -> NavEntry(key = Unit){
                    Text("Error :(")
                }
            }
        }
    )
}