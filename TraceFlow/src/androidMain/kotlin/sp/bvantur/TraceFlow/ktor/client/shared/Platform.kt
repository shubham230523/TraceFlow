package sp.bvantur.TraceFlow.ktor.client.shared

import sp.bvantur.TraceFlow.ktor.TraceFlowActivity
import sp.bvantur.TraceFlow.ktor.client.data.model.TargetType

internal actual object Platform {
    actual fun closeTraceFlowWindow() {
        TraceFlowActivity.TraceFlowActivityInstance?.finish()
    }

    actual fun getTargetType(): TargetType = TargetType.ANDROID
}
