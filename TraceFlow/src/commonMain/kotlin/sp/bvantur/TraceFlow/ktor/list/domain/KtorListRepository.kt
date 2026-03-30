package sp.bvantur.TraceFlow.ktor.list.domain

import kotlinx.coroutines.flow.Flow
import sp.bvantur.TraceFlow.ktor.DataRetentionPolicy
import sp.bvantur.TraceFlow.ktor.list.domain.model.NetworkTrafficListItem

internal interface KtorListRepository {

    fun getNetworkTrafficItems(): Flow<List<NetworkTrafficListItem>>

    suspend fun removeAllNetworkTrafficData()

    fun getRetentionPolicy(): DataRetentionPolicy?
}
