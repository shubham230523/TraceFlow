package sp.bvantur.TraceFlow.ktor.client.shared

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import sp.bvantur.TraceFlow.ktor.applicationContext

internal actual object CopyNetworkTrafficHandler {
    internal actual fun copyToClipboard(content: String) {
        val clipboard: ClipboardManager =
            applicationContext.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager? ?: return
        clipboard.setPrimaryClip(ClipData.newPlainText(content, content))
    }
}
