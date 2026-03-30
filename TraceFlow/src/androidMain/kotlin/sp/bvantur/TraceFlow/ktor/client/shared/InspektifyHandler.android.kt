package sp.bvantur.TraceFlow.ktor.client.shared

import android.content.Intent
import android.widget.Toast
import androidx.core.content.pm.ShortcutInfoCompat
import androidx.core.content.pm.ShortcutManagerCompat
import androidx.core.graphics.drawable.IconCompat
import androidx.lifecycle.ProcessLifecycleOwner
import sp.bvantur.TraceFlow.ktor.AutoDetectTarget
import sp.bvantur.TraceFlow.ktor.TRACEFLOW_SHORTCUT_ITEM_LONG_NAME
import sp.bvantur.TraceFlow.ktor.TRACEFLOW_SHORTCUT_ITEM_SHORT_NAME
import sp.bvantur.TraceFlow.ktor.TraceFlowActivity
import sp.bvantur.TraceFlow.ktor.ShakeGestureListener
import sp.bvantur.TraceFlow.ktor.applicationContext

internal actual fun startTraceFlowWindow() {
    applicationContext.startActivity(
        Intent(applicationContext, TraceFlowActivity::class.java).also { intent ->
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
    )
    Toast.makeText(applicationContext, "TraceFlow tool launched", Toast.LENGTH_SHORT).show()
}

internal actual fun disposeTraceFlowWindow() {
    TraceFlowActivity.TraceFlowActivityInstance = null
}

internal actual fun configurePresentation(autoDetectEnabledFor: Set<AutoDetectTarget>, shortcutEnabled: Boolean) {
    if (shortcutEnabled) {
        setupShortcut()
    } else {
        ShortcutManagerCompat.removeDynamicShortcuts(applicationContext, listOf("id1"))
    }

    if (autoDetectEnabledFor.contains(AutoDetectTarget.Android)) {
        ProcessLifecycleOwner.get().lifecycle.addObserver(
            ShakeGestureListener()
        )
    }
}

private fun setupShortcut() {
    val icon = IconCompat.createWithResource(applicationContext, android.R.drawable.ic_menu_search)
    val shortcut = ShortcutInfoCompat.Builder(applicationContext, "id1")
        .setShortLabel(TRACEFLOW_SHORTCUT_ITEM_SHORT_NAME)
        .setLongLabel(TRACEFLOW_SHORTCUT_ITEM_LONG_NAME)
        .setIcon(icon)
        .setIntent(
            Intent(applicationContext, TraceFlowActivity::class.java).also { intent ->
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
                intent.action = Intent.ACTION_VIEW
            }
        ).build()

    ShortcutManagerCompat.pushDynamicShortcut(applicationContext, shortcut)
}
