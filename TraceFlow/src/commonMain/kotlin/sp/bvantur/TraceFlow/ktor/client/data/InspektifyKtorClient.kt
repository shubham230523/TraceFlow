package sp.bvantur.TraceFlow.ktor.client.data

import io.ktor.client.HttpClient
import io.ktor.client.plugins.observer.ResponseHandler
import io.ktor.client.plugins.observer.ResponseObserver
import io.ktor.client.request.HttpRequestPipeline
import io.ktor.client.request.HttpSendPipeline
import io.ktor.client.statement.request
import io.ktor.util.date.getTimeMillis
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import sp.bvantur.TraceFlow.ktor.TraceFlowKtor
import sp.bvantur.TraceFlow.ktor.TraceFlowKtorConfig
import sp.bvantur.TraceFlow.ktor.client.di.KtorModule.networkTrafficRepository
import sp.bvantur.TraceFlow.ktor.client.shared.configurePresentation
import sp.bvantur.TraceFlow.ktor.core.di.AppComponents.cachedConfig
import sp.bvantur.TraceFlow.ktor.core.di.AppComponents.dispatcherProvider
import sp.bvantur.TraceFlow.ktor.core.di.AppComponents.TraceFlowDataRetentionHandler
import sp.bvantur.TraceFlow.ktor.core.di.AppComponents.TraceFlowKtorIgnoreEndpointHandler
import sp.bvantur.TraceFlow.ktor.core.di.AppComponents.TraceFlowNetworkTrafficLogger
import sp.bvantur.TraceFlow.ktor.core.di.AppComponents.TraceFlowRequestHandler
import sp.bvantur.TraceFlow.ktor.core.di.AppComponents.TraceFlowResponseHandler

internal class TraceFlowKtorClient {
    private val coroutineScope = CoroutineScope(dispatcherProvider.main + SupervisorJob())

    private var sessionId: Long? = null
    private var redactHeaders: List<String> = emptyList()
    private var redactBodyProperties: List<String> = emptyList()

    fun install(plugin: TraceFlowKtor, client: HttpClient) {
        sessionId = getTimeMillis()
        configure(plugin.config)
        setupRequestInterceptor(client)
        setupResponseInterceptor(client)
        cachedConfig.currentSessionTimeStamp = getTimeMillis()
    }

    private fun configure(config: TraceFlowKtorConfig) {
        TraceFlowNetworkTrafficLogger.configureLogger(config.logLevel)
        redactHeaders = config.redactHeaders
        redactBodyProperties = config.redactBodyProperties
        coroutineScope.launch(dispatcherProvider.main.immediate) {
            TraceFlowKtorIgnoreEndpointHandler.configureEndpointIgnoring(config.ignoreEndpoints)
            configurePresentation(config.autoDetectEnabledFor, config.shortcutEnabled)
            TraceFlowDataRetentionHandler.configureDataRetentionPolicy(config.dataRetentionPolicy)
        }
    }

    private fun setupRequestInterceptor(client: HttpClient) {
        client.requestPipeline.intercept(HttpRequestPipeline.Before) {
            context.attributes.put(TraceFlowRequestHandler.getNetworkTrafficIdKey(), getTimeMillis())
        }

        client.sendPipeline.intercept(HttpSendPipeline.Monitoring) {
            try {
                if (TraceFlowKtorIgnoreEndpointHandler.shouldIgnoreEndpoint(context)) return@intercept

                val networkTraffic = TraceFlowRequestHandler.handleRequest(
                    request = context,
                    sessionId = sessionId,
                    redactHeaders = redactHeaders,
                    redactBodyProperties = redactBodyProperties
                )
                networkTrafficRepository.saveNetworkTrafficData(networkTraffic)
                TraceFlowNetworkTrafficLogger.logRequest(networkTraffic)
            } catch (ignore: Throwable) {
                // TODO handle this
            }
        }
    }

    private fun setupResponseInterceptor(client: HttpClient) {
        // TODO try to move logic for observing responses to
        // client.receivePipeline.intercept(HttpReceivePipeline.After)
        // currently there is a crash if some other plugin is installed
        // that requires reading of the bytes for response payload
        val responseHandler: ResponseHandler = { response ->
            val networkTraffic = networkTrafficRepository.getNetworkTrafficData(
                response.request.attributes[TraceFlowRequestHandler.getNetworkTrafficIdKey()]
            )
            if (networkTraffic != null) {
                val networkTrafficWithResponse = TraceFlowResponseHandler.handleResponse(
                    response = response,
                    networkTraffic = networkTraffic,
                    redactHeaders = redactHeaders,
                    redactBodyProperties = redactBodyProperties
                )

                networkTrafficRepository.saveNetworkTrafficData(networkTrafficWithResponse)
                TraceFlowNetworkTrafficLogger.logResponse(networkTrafficWithResponse)
            }
        }
        val responseObserver = ResponseObserver.prepare { onResponse(responseHandler) }
        ResponseObserver.install(responseObserver, client)
    }
}
