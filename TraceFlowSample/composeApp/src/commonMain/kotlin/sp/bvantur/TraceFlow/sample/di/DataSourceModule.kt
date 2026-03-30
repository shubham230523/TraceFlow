package sp.bvantur.TraceFlow.sample.di

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import sp.bvantur.TraceFlow.sample.data.user.UserRemoteDataSource

val dataSourceModule = module {
    singleOf(::UserRemoteDataSource)
}
