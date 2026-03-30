package sp.bvantur.TraceFlow.ktor.client.shared

import sp.bvantur.TraceFlow.ktor.client.data.model.TargetType

internal actual object Platform {
    actual fun closeTraceFlowWindow() {
    }

    actual fun getTargetType(): TargetType = TargetType.DESKTOP
}
