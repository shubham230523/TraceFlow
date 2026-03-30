package sp.bvantur.TraceFlow.ktor.client.shared

internal expect object CopyNetworkTrafficHandler {

    internal fun copyToClipboard(content: String)
}
