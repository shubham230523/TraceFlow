package sp.bvantur.TraceFlow.ktor.client.shared

import sp.bvantur.TraceFlow.ktor.AutoDetectTarget

internal expect fun configurePresentation(autoDetectEnabledFor: Set<AutoDetectTarget>, shortcutEnabled: Boolean)

internal expect fun startTraceFlowWindow()

internal expect fun disposeTraceFlowWindow()
