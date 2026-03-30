package sp.bvantur.TraceFlow.ktor.client.shared

import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSProcessInfo
import platform.UIKit.UIApplication
import platform.UIKit.UIApplicationShortcutIcon
import platform.UIKit.UIApplicationShortcutIconType
import platform.UIKit.UIApplicationShortcutItem
import platform.UIKit.UIModalPresentationFullScreen
import platform.UIKit.UINavigationController
import platform.UIKit.UITabBarController
import platform.UIKit.UIViewController
import platform.UIKit.UIWindow
import platform.UIKit.UIWindowScene
import platform.UIKit.shortcutItems
import sp.bvantur.TraceFlow.ktor.AutoDetectTarget
import sp.bvantur.TraceFlow.ktor.TRACEFLOW_SHORTCUT_ITEM_LONG_NAME
import sp.bvantur.TraceFlow.ktor.TRACEFLOW_SHORTCUT_ITEM_SHORT_NAME
import sp.bvantur.TraceFlow.ktor.TraceFlowViewController
import sp.bvantur.TraceFlow.ktor.client.getTraceFlowShortcutType
import sp.bvantur.TraceFlow.ktor.TraceFlowViewControllerInstance
import sp.bvantur.TraceFlow.shakedetektor.ShakeDetektorIOS

internal actual fun startTraceFlowWindow() {
    if (TraceFlowViewControllerInstance != null) return

    val TraceFlowViewController = TraceFlowViewController()
    TraceFlowViewController.modalPresentationStyle = UIModalPresentationFullScreen
    getTopMostViewController()?.presentViewController(TraceFlowViewController, true, null)
}

@OptIn(ExperimentalForeignApi::class)
internal actual fun configurePresentation(autoDetectEnabledFor: Set<AutoDetectTarget>, shortcutEnabled: Boolean) {
    if (shortcutEnabled) {
        setupQuickAction()
    } else {
        UIApplication.sharedApplication.shortcutItems = UIApplication.sharedApplication.shortcutItems?.filter {
            if (it is UIApplicationShortcutItem) {
                it.type != getTraceFlowShortcutType()
            } else {
                true
            }
        }
    }

    if (autoDetectEnabledFor.contains(AutoDetectTarget.Apple)) {
        ShakeDetektorIOS().enableShakeDetektorWithCallback {
            if (TraceFlowViewControllerInstance != null) return@enableShakeDetektorWithCallback

            startTraceFlowWindow()
        }
    }
}

internal actual fun disposeTraceFlowWindow() {
    TraceFlowViewControllerInstance = null
}

private fun getTopMostViewController(
    base: UIViewController? = UIApplication.sharedApplication.topWindow?.rootViewController
): UIViewController? {
    if (base == null) return null

    return when (base) {
        is UINavigationController -> getTopMostViewController(base.visibleViewController)
        is UITabBarController -> {
            base.selectedViewController?.let { getTopMostViewController(it) }
        }

        else -> {
            if (base.presentedViewController != null) {
                getTopMostViewController(base.presentedViewController)
            } else {
                base
            }
        }
    }
}

private val UIApplication.topWindow: UIWindow?
    get() {
        return if (NSProcessInfo.processInfo.operatingSystemVersionString >= "15.0") {
            UIApplication.sharedApplication.connectedScenes
                .asSequence()
                .mapNotNull { it as? UIWindowScene }
                .mapNotNull { it.keyWindow }
                .lastOrNull()
        } else {
            UIApplication.sharedApplication.connectedScenes
                .asSequence()
                .flatMap { (it as? UIWindowScene)?.windows?.asSequence() ?: emptySequence() }
                .filterIsInstance<UIWindow>()
                .lastOrNull { it.isKeyWindow() }
        }
    }

private fun setupQuickAction() {
    if (UIApplication.sharedApplication.shortcutItems?.any {
            (it as? UIApplicationShortcutItem)?.type == getTraceFlowShortcutType()
        } == true
    ) {
        return
    }
    UIApplication.sharedApplication.shortcutItems =
        (UIApplication.sharedApplication.shortcutItems?.toMutableList() ?: mutableListOf()) +
        UIApplicationShortcutItem(
            getTraceFlowShortcutType(),
            TRACEFLOW_SHORTCUT_ITEM_SHORT_NAME,
            TRACEFLOW_SHORTCUT_ITEM_LONG_NAME,
            UIApplicationShortcutIcon.iconWithType(
                UIApplicationShortcutIconType.UIApplicationShortcutIconTypeSearch
            ),
            mapOf<Any?, Any>()
        )
}
