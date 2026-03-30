package sp.bvantur.TraceFlow.sample.di

import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import sp.bvantur.TraceFlow.sample.presentation.user.UserViewModel

val viewModelModule = module {
    viewModelOf(::UserViewModel)
}
