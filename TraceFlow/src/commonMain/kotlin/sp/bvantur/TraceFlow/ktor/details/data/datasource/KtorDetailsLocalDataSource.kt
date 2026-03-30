package sp.bvantur.TraceFlow.ktor.details.data.datasource

import kotlinx.coroutines.withContext
import sp.bvantur.TraceFlow.NetworkTrafficDataLocal
import sp.bvantur.TraceFlow.ktor.core.di.AppComponents.database
import sp.bvantur.TraceFlow.ktor.core.di.AppComponents.dispatcherProvider

internal class KtorDetailsLocalDataSource {
    suspend fun getTransactionDetails(id: Long): NetworkTrafficDataLocal = withContext(dispatcherProvider.io) {
        database.TraceFlowDBQueries.getNetworkTrafficById(id)
    }.executeAsOne()
}
