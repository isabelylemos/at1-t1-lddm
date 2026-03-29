package com.example.at1_t1_lddm

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "at1_t1_lddm",
    ) {
        App()
    }
}