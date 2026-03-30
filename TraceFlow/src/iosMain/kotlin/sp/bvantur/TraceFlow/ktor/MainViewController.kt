package sp.bvantur.TraceFlow.ktor

import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController
import sp.bvantur.TraceFlow.ktor.core.ui.App

internal var TraceFlowViewControllerInstance: UIViewController? = null

@Suppress("FunctionName")
internal fun TraceFlowViewController(): UIViewController = ComposeUIViewController(configure = {
    enforceStrictPlistSanityCheck = false
}) {
    App()
}.also { viewController ->
    TraceFlowViewControllerInstance = viewController
}
