package sp.bvantur.TraceFlow.ktor.client.shared

import android.content.Intent
import sp.bvantur.TraceFlow.ktor.TraceFlowActivity

internal actual object ShareNetworkTrafficHandler {
    internal actual fun shareNetworkTrafficContent(content: String) {
        val sendIntent: Intent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, content)
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, "Share network traffic")
        TraceFlowActivity.TraceFlowActivityInstance?.startActivity(shareIntent)
    }
}
