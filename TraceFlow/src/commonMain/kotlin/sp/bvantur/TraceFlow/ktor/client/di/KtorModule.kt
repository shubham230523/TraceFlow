package sp.bvantur.TraceFlow.ktor.client.di

import sp.bvantur.TraceFlow.ktor.client.data.datasource.NetworkTrafficLocalDataSource
import sp.bvantur.TraceFlow.ktor.core.data.NetworkTrafficRepositoryImpl
import sp.bvantur.TraceFlow.ktor.core.domain.NetworkTrafficRepository

internal object KtorModule {
    val networkTrafficLocalDataSource: NetworkTrafficLocalDataSource by lazy {
        NetworkTrafficLocalDataSource()
    }

    val networkTrafficRepository: NetworkTrafficRepository by lazy {
        NetworkTrafficRepositoryImpl(networkTrafficLocalDataSource)
    }
}
