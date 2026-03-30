package sp.bvantur.TraceFlow.sample.di

import org.koin.dsl.module
import sp.bvantur.TraceFlow.sample.data.utils.DispatcherProvider
import sp.bvantur.TraceFlow.sample.data.utils.SampleDispatcherProvider

val dispatchersModule = module {
    single<DispatcherProvider> {
        SampleDispatcherProvider()
    }
}
