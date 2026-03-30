package sp.bvantur.TraceFlow.ktor.client

import kotlinx.cinterop.BetaInteropApi
import platform.UIKit.UIApplicationShortcutItem
import platform.UIKit.UIScene
import platform.UIKit.UISceneConfiguration
import platform.UIKit.UISceneConnectionOptions
import platform.UIKit.UISceneSession
import platform.UIKit.UIWindowScene
import platform.UIKit.UIWindowSceneDelegateProtocol
import platform.darwin.NSObject
import sp.bvantur.TraceFlow.ktor.client.shared.startTraceFlowWindow

internal class TraceFlowSceneDelegate @OverrideInit constructor() :
    NSObject(),
    UIWindowSceneDelegateProtocol {

    override fun scene(scene: UIScene, willConnectToSession: UISceneSession, options: UISceneConnectionOptions) {
        onTraceFlowShortcutAction(options.shortcutItem)
    }

    override fun windowScene(
        windowScene: UIWindowScene,
        performActionForShortcutItem: UIApplicationShortcutItem,
        completionHandler: (Boolean) -> Unit
    ) {
        onTraceFlowShortcutAction(performActionForShortcutItem)
        startTraceFlowWindow()
        completionHandler(true)
    }

    private fun onTraceFlowShortcutAction(shortcutItem: UIApplicationShortcutItem?) {
        shortcutItem ?: return
        if (shortcutItem.type != getTraceFlowShortcutType()) return

        startTraceFlowWindow()
    }
}

@OptIn(BetaInteropApi::class)
public fun getTraceFlowUISceneConfiguration(
    configurationForConnectingSceneSession: UISceneSession
): UISceneConfiguration {
    val configuration = UISceneConfiguration(
        name = configurationForConnectingSceneSession.configuration.name,
        sessionRole = configurationForConnectingSceneSession.role
    )
    configuration.delegateClass = TraceFlowSceneDelegate().`class`()
    return configuration
}

@Suppress("FunctionOnlyReturningConstant")
public fun getTraceFlowShortcutType(): String = "TraceFlow"
