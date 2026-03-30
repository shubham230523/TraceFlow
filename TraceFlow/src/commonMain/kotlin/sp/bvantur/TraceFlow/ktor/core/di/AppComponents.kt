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

    // Core dependencies - initialized once
    val dispatcherProvider: DispatcherProvider by lazy {
        TraceFlowDispatcherProvider()
    }

    val json: Json by lazy {
        Json {
            ignoreUnknownKeys = true
            prettyPrint = true
        }
    }

    val cachedConfig: KtorPluginCachedConfig by lazy {
        KtorPluginCachedConfig()
    }

    val TraceFlowRequestHandler: TraceFlowRequestHandler by lazy {
        TraceFlowRequestHandler()
    }

    val TraceFlowResponseHandler: TraceFlowResponseHandler by lazy {
        TraceFlowResponseHandler()
    }

    val TraceFlowNetworkTrafficLogger: TraceFlowNetworkTrafficLogger by lazy {
        TraceFlowNetworkTrafficLogger()
    }

    val TraceFlowKtorIgnoreEndpointHandler: TraceFlowKtorIgnoreEndpointHandler by lazy {
        TraceFlowKtorIgnoreEndpointHandler()
    }

    val TraceFlowDataRetentionHandler: TraceFlowDataRetentionHandler by lazy {
        TraceFlowDataRetentionHandler()
    }

    val database: TraceFlowDB by lazy {
        TraceFlowDB(
            driver = DatabaseDriverProvider.createDriver(),
            NetworkTrafficDataLocalAdapter = NetworkTrafficDataLocal.Adapter(
                responseHeadersAdapter = listOfNetworkTrafficHeaderAdapter,
                requestHeadersAdapter = listOfNetworkTrafficHeaderAdapter
            )
        )
    }

    // Handler components - these can be created fresh each time if needed
    private val listOfNetworkTrafficHeaderAdapter =
        object : ColumnAdapter<Set<Map.Entry<String, List<String>>>, String> {
            override fun decode(databaseValue: String): Set<Map.Entry<String, List<String>>> =
                json.decodeFromString<Set<Map.Entry<String, List<String>>>>(
                    databaseValue
                )

            override fun encode(value: Set<Map.Entry<String, List<String>>>): String = json.encodeToString(value)
        }
}
