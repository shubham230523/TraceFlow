package sp.bvantur.TraceFlow.sample.domain.utils

import sp.bvantur.TraceFlow.sample.data.user.CreateUserRemote
import sp.bvantur.TraceFlow.sample.data.user.UserRemote
import sp.bvantur.TraceFlow.sample.domain.model.User

fun UserRemote.toUser() =
    User(firstName = this.data?.firstName, lastName = this.data?.lastName, email = this.data?.email)

fun CreateUserRemote.toUser() = User(firstName = this.name)
