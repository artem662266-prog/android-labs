package ru.labs.lab6

import android.app.Application
import androidx.lifecycle.*
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import retrofit2.HttpException

sealed interface ScreenState<out T> {
    object Loading : ScreenState<Nothing>
    data class Content<T>(val data: T) : ScreenState<T>
    data class Error(val message: String) : ScreenState<Nothing>
}

private suspend fun <T> request(block: suspend () -> T): ScreenState<T> = try {
    ScreenState.Content(withContext(Dispatchers.IO) { block() })
} catch (e: CancellationException) {
    throw e
} catch (e: HttpException) {
    ScreenState.Error(if (e.code() == 404) "Покемон не найден" else "Ошибка сервера ${e.code()}")
} catch (e: Exception) {
    android.util.Log.w("Pokedex", "Request failed", e)
    ScreenState.Error("Не удалось загрузить данные. Проверьте подключение.")
}

class ListViewModel(app: Application, private val saved: SavedStateHandle) : AndroidViewModel(app) {
    private val repo = (app as Pokedex).repository
    private val current = MutableStateFlow<ScreenState<List<PokemonListEntity>>>(ScreenState.Loading)
    val state = current.asStateFlow()
    val offset = saved.getStateFlow("offset", 0)
    val search = saved.getStateFlow("search", "")
    private var running: Job? = null

    init { reload() }

    fun load(page: Int, name: String = "") {
        running?.cancel()
        saved["offset"] = page
        saved["search"] = name.trim().lowercase()
        reload()
    }

    fun reload() {
        running?.cancel()
        current.value = ScreenState.Loading
        running = viewModelScope.launch {
            current.value = request {
                val query = search.value
                if (query.isBlank()) repo.getListPage(offset.value)
                else {
                    val p = repo.getDetail(query)
                    listOf(PokemonListEntity(p.name, "https://pokeapi.co/api/v2/pokemon/${p.id}/", 0))
                }
            }
        }
    }
}

class DetailViewModel(app: Application, saved: SavedStateHandle) : AndroidViewModel(app) {
    private val repo = (app as Pokedex).repository
    val key = saved.get<String>("key").orEmpty()
    val preview = saved.get<String>("sprite")
    private val current = MutableStateFlow<ScreenState<PokemonDetailEntity>>(ScreenState.Loading)
    val state = current.asStateFlow()

    init { reload() }

    fun reload() {
        current.value = ScreenState.Loading
        viewModelScope.launch { current.value = request { repo.getDetail(key) } }
    }

    fun favorite(id: Int) = repo.isFavorite(id)

    fun toggle(p: PokemonDetailEntity) {
        viewModelScope.launch { repo.toggleFavorite(p) }
    }
}

class FavoriteViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = (app as Pokedex).repository
    val state = repo.observeFavorites()
        .map<List<FavoriteEntity>, ScreenState<List<FavoriteEntity>>> { ScreenState.Content(it) }
        .catch { emit(ScreenState.Error("Не удалось прочитать избранное")) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ScreenState.Loading)

    fun remove(id: Int) {
        viewModelScope.launch { repo.remove(id) }
    }
}
