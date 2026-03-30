package sp.bvantur.TraceFlow.ktor.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
internal fun TraceFlowTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TraceFlowColorPalette,
        typography = TraceFlowTypography,
        shapes = TraceFlowShapes,
        content = content
    )
}
