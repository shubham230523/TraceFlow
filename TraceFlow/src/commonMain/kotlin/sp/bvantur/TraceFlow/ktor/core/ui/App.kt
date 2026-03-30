package sp.bvantur.TraceFlow.ktor.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import sp.bvantur.TraceFlow.ktor.client.shared.disposeTraceFlowWindow
import sp.bvantur.TraceFlow.ktor.core.ui.navigation.KtorNavHost
import sp.bvantur.TraceFlow.ktor.core.ui.theme.TraceFlowTheme

@Composable
internal fun App() {
    DisposableEffect(Unit) {
        onDispose {
            disposeTraceFlowWindow()
        }
    }
    TraceFlowTheme {
        KtorNavHost()
    }
}
