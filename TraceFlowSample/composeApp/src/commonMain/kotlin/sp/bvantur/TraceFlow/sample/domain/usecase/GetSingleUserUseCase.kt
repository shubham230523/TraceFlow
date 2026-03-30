package sp.bvantur.TraceFlow.sample.domain.usecase

import sp.bvantur.TraceFlow.sample.data.user.UserId
import sp.bvantur.TraceFlow.sample.data.user.UserRepository
import sp.bvantur.TraceFlow.sample.domain.model.User
import sp.bvantur.TraceFlow.sample.domain.utils.toUser

interface GetUserUseCase {
    suspend operator fun invoke(userId: UserId, produceError: Boolean = false): Result<User?>
}

class GetUserUseCaseImpl(private val userRepository: UserRepository) : GetUserUseCase {
    override suspend fun invoke(userId: UserId, produceError: Boolean): Result<User?> {
        val response = userRepository.getUser(
            if (produceError) {
                Int.MAX_VALUE
            } else {
                userId
            }
        )
        if (response.isFailure) {
            return Result.failure(response.exceptionOrNull() ?: Exception("Unknown error"))
        }
        return Result.success(response.getOrNull()?.toUser())
    }
}
