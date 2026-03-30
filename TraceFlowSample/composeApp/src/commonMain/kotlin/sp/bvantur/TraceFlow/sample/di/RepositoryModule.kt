package sp.bvantur.TraceFlow.sample.di

import org.koin.dsl.module
import sp.bvantur.TraceFlow.sample.data.user.UserRepository

val repositoryModule =
    module {
        single {
            UserRepository(
                get()
            )
        }
    }
