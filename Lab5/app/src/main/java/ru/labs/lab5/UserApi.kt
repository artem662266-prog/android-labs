package ru.labs.lab5

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class User(val id: Int, val name: String, val email: String, val phone: String)

interface UserApi {
    @GET("users")
    suspend fun users(): List<User>
}

object RetrofitClient {
    val api: UserApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build().create(UserApi::class.java)
    }
}

class UserRepository(private val api: UserApi = RetrofitClient.api) {
    suspend fun load(): List<User> = api.users()
}
