package sp.bvantur.TraceFlow.ktor

import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpClientPlugin
import io.ktor.util.AttributeKey
import sp.bvantur.TraceFlow.ktor.client.data.TraceFlowKtorClient
import sp.bvantur.TraceFlow.ktor.client.shared.startTraceFlowWindow

public class TraceFlowKtor(public val config: TraceFlowKtorConfig) {

    public companion object : HttpClientPlugin<TraceFlowKtorConfig, TraceFlowKtor> {
        private lateinit var TraceFlowKtorClient: TraceFlowKtorClient
        override val key: AttributeKey<TraceFlowKtor>
            get() = AttributeKey("TraceFlowKtor")

        override fun prepare(block: TraceFlowKtorConfig.() -> Unit): TraceFlowKtor {
            val config = TraceFlowKtorConfig().apply(block)
            return TraceFlowKtor(config)
        }

        override fun install(plugin: TraceFlowKtor, scope: HttpClient) {
            TraceFlowKtorClient = TraceFlowKtorClient()
            TraceFlowKtorClient.install(plugin, scope)
        }

        public fun startTraceFlow() {
            startTraceFlowWindow()
        }
    }
}
