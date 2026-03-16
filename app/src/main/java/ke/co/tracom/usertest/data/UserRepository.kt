package ke.co.tracom.usertest.data

import ke.co.tracom.usertest.model.User

interface UserRepository {
    suspend fun getUsers(): Result<List<User>>
}