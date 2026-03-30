package sp.bvantur.TraceFlow.sample

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import sp.bvantur.TraceFlow.sample.di.initKoin
import sp.bvantur.TraceFlow.sample.ui.App

fun main() = application {
    initKoin()
    Window(onCloseRequest = ::exitApplication, title = "TraceFlow Sample") {
        App()
    }
}
