package ru.labs.lab5

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import retrofit2.HttpException

sealed interface UserState {
    object Loading : UserState
    data class Content(val users: List<User>) : UserState
    data class Error(val message: String) : UserState
}

class UserViewModel : ViewModel() {
    private val repository = UserRepository()
    private val current = MutableStateFlow<UserState>(UserState.Loading)
    val state = current.asStateFlow()

    init { load() }

    fun load() {
        current.value = UserState.Loading
        viewModelScope.launch {
            current.value = try {
                UserState.Content(withContext(Dispatchers.IO) { repository.load() })
            } catch (e: CancellationException) {
                throw e
            } catch (e: HttpException) {
                UserState.Error("Сервер вернул ошибку ${e.code()}")
            } catch (e: Exception) {
                UserState.Error("Не удалось загрузить список. Проверьте соединение.")
            }
        }
    }
}
