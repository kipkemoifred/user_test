package ke.co.tracom.usertest.data

import ke.co.tracom.usertest.model.User
import kotlinx.coroutines.delay
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor() : UserRepository {

    override suspend fun getUsers(): Result<List<User>> {
        return try {
            delay(1000)

            val users = listOf(
                User(1, "John Doe", "john@email.com"),
                User(2, "Jane Smith", "jane@email.com"),
                User(3, "Mike Ross", "mike@email.com")
            )

            Result.success(users)

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}