package sp.bvantur.TraceFlow.ktor.client.shared

import sp.bvantur.TraceFlow.ktor.client.data.model.TargetType

internal expect object Platform {
    fun closeTraceFlowWindow()

    fun getTargetType(): TargetType
}
