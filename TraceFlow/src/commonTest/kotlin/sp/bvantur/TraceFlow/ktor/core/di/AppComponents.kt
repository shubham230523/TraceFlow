package sp.bvantur.TraceFlow.ktor.core.di

import app.cash.sqldelight.ColumnAdapter
import kotlinx.serialization.json.Json
import sp.bvantur.TraceFlow.NetworkTrafficDataLocal
import sp.bvantur.TraceFlow.db.TraceFlowDB
import sp.bvantur.TraceFlow.ktor.client.data.TraceFlowDataRetentionHandler
import sp.bvantur.TraceFlow.ktor.client.data.TraceFlowKtorIgnoreEndpointHandler
import sp.bvantur.TraceFlow.ktor.client.data.TraceFlowNetworkTrafficLogger
import sp.bvantur.TraceFlow.ktor.client.data.TraceFlowRequestHandler
import sp.bvantur.TraceFlow.ktor.client.data.TraceFlowResponseHandler
import sp.bvantur.TraceFlow.ktor.client.shared.DatabaseDriverProvider
import sp.bvantur.TraceFlow.ktor.core.data.TraceFlowDispatcherProvider
import sp.bvantur.TraceFlow.ktor.core.data.KtorPluginCachedConfig
import sp.bvantur.TraceFlow.ktor.core.domain.DispatcherProvider

internal object AppComponents {
    private val listOfNetworkTrafficHeaderAdapter =
        object : ColumnAdapter<Set<Map.Entry<String, List<String>>>, String> {
            override fun decode(databaseValue: String): Set<Map.Entry<String, List<String>>> = emptySet()

            override fun encode(value: Set<Map.Entry<String, List<String>>>): String = ""
        }

    // Core dependencies - initialized once
    val dispatcherProvider: DispatcherProvider = TraceFlowDispatcherProvider()

    val json: Json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
    }

    var cachedConfig: KtorPluginCachedConfig = KtorPluginCachedConfig()

    val TraceFlowRequestHandler: TraceFlowRequestHandler = TraceFlowRequestHandler()

    val TraceFlowResponseHandler: TraceFlowResponseHandler = TraceFlowResponseHandler()

    val TraceFlowNetworkTrafficLogger: TraceFlowNetworkTrafficLogger = TraceFlowNetworkTrafficLogger()

    val TraceFlowKtorIgnoreEndpointHandler: TraceFlowKtorIgnoreEndpointHandler = TraceFlowKtorIgnoreEndpointHandler()

    var TraceFlowDataRetentionHandler: TraceFlowDataRetentionHandler = TraceFlowDataRetentionHandler()

    var database: TraceFlowDB = TraceFlowDB(
        driver = DatabaseDriverProvider.createDriver(),
        NetworkTrafficDataLocalAdapter = NetworkTrafficDataLocal.Adapter(
            responseHeadersAdapter = listOfNetworkTrafficHeaderAdapter,
            requestHeadersAdapter = listOfNetworkTrafficHeaderAdapter
        )
    )
}
