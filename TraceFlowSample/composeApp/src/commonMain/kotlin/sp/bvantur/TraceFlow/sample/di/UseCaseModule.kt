package sp.bvantur.TraceFlow.sample.di

import org.koin.dsl.module
import sp.bvantur.TraceFlow.sample.domain.usecase.CreateUserUseCase
import sp.bvantur.TraceFlow.sample.domain.usecase.CreateUserUseCaseImpl
import sp.bvantur.TraceFlow.sample.domain.usecase.GetUserUseCase
import sp.bvantur.TraceFlow.sample.domain.usecase.GetUserUseCaseImpl

val domainModule = module {
    single<GetUserUseCase> { GetUserUseCaseImpl(get()) }
    single<CreateUserUseCase> { CreateUserUseCaseImpl(get()) }
}
