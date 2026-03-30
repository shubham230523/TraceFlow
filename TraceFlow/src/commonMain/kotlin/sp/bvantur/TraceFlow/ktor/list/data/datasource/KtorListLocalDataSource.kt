package sp.bvantur.TraceFlow.ktor.list.data.datasource

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import sp.bvantur.TraceFlow.NetworkTrafficDataLocal
import sp.bvantur.TraceFlow.ktor.DataRetentionPolicy
import sp.bvantur.TraceFlow.ktor.core.di.AppComponents.cachedConfig
import sp.bvantur.TraceFlow.ktor.core.di.AppComponents.database
import sp.bvantur.TraceFlow.ktor.core.di.AppComponents.dispatcherProvider

internal class KtorListLocalDataSource {

    fun getAllNetworkTrafficData(): Flow<List<NetworkTrafficDataLocal>> = database.TraceFlowDBQueries
        .getAllNetworkTraffic()
        .asFlow()
        .mapToList(dispatcherProvider.default).flowOn(dispatcherProvider.io)

    suspend fun removeAllNetworkTrafficData() {
        withContext(dispatcherProvider.io) {
            database.TraceFlowDBQueries.removeAllNetworkTrafficData()
        }
    }

    fun getCurrentSessionTimestamp(): Long = cachedConfig.currentSessionTimeStamp

    fun getRetentionPolicy(): DataRetentionPolicy? = cachedConfig.retentionPolicy
}
