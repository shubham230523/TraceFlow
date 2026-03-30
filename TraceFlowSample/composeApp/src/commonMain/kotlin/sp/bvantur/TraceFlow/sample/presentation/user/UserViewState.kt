package sp.bvantur.TraceFlow.sample.presentation.user

import sp.bvantur.TraceFlow.sample.domain.model.User
import sp.bvantur.TraceFlow.sample.presentation.base.BaseViewState

data class UserViewState(val users: List<User> = listOf()) : BaseViewState
