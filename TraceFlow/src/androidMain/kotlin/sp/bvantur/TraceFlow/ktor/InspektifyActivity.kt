package sp.bvantur.TraceFlow.ktor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import sp.bvantur.TraceFlow.ktor.core.ui.App

internal class TraceFlowActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        TraceFlowActivityInstance = this

        setContent {
            App()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        TraceFlowActivityInstance = null
    }

    companion object {
        var TraceFlowActivityInstance: ComponentActivity? = null
    }
}
