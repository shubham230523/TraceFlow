package sp.bvantur.TraceFlow.ktor.client.shared

import sp.bvantur.TraceFlow.ktor.client.data.model.TargetType
import sp.bvantur.TraceFlow.ktor.TraceFlowViewControllerInstance

internal actual object Platform {
    actual fun closeTraceFlowWindow() {
        TraceFlowViewControllerInstance?.dismissModalViewControllerAnimated(true)
    }

    actual fun getTargetType(): TargetType = TargetType.APPLE
}
