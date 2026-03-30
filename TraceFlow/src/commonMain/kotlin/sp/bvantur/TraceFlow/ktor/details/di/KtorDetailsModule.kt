package sp.bvantur.TraceFlow.ktor.details.di

import sp.bvantur.TraceFlow.ktor.details.data.KtorDetailsRepositoryImpl
import sp.bvantur.TraceFlow.ktor.details.data.datasource.KtorDetailsLocalDataSource
import sp.bvantur.TraceFlow.ktor.details.domain.KtorDetailsRepository

internal object KtorDetailsModule {

    val ktorDetailsRepository: KtorDetailsRepository by lazy {
        KtorDetailsRepositoryImpl()
    }

    val ktorDetailsLocalDataSource: KtorDetailsLocalDataSource by lazy {
        KtorDetailsLocalDataSource()
    }
}
