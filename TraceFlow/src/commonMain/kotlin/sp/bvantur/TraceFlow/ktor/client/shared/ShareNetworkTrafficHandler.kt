package sp.bvantur.TraceFlow.ktor.client.shared

internal expect object ShareNetworkTrafficHandler {
    internal fun shareNetworkTrafficContent(content: String)
}
