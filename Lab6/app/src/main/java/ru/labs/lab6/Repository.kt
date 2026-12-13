package ru.labs.lab6

import android.app.Application
import androidx.room.withTransaction
import com.google.gson.Gson
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.first
import retrofit2.HttpException
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

const val PAGE_SIZE = 20

class Repository(private val db: AppDatabase) {
    companion object {
        private val api by lazy {
            Retrofit.Builder().baseUrl("https://pokeapi.co/api/v2/")
                .addConverterFactory(GsonConverterFactory.create()).build()
                .create(PokemonApi::class.java)
        }
    }

    private val pages = db.listDao()
    private val details = db.detailDao()
    private val favorites = db.favoriteDao()

    suspend fun getListPage(offset: Int): List<PokemonListEntity> {
        if (!pages.hasPage(offset)) {
            val rows = api.page(PAGE_SIZE, offset).results.map {
                PokemonListEntity(it.name, it.url, offset)
            }
            pages.insert(rows)
        }
        return pages.page(offset).first()
    }

    suspend fun getDetail(key: String): PokemonDetailEntity {
        val p = try {
            api.detail(key)
        } catch (e: Exception) {
            if (e is CancellationException || (e is HttpException && e.code() == 404)) throw e
            return key.toIntOrNull()?.let { details.getById(it) } ?: details.getByName(key) ?: throw e
        }
        val row = PokemonDetailEntity(p.id, p.name, p.sprites.front,
            p.types.joinToString(" · ") { it.type.name }, Gson().toJson(p.stats),
            p.height, p.weight, System.currentTimeMillis())
        details.insert(row)
        return row
    }

    fun observeFavorites() = favorites.all()
    fun isFavorite(id: Int) = favorites.isFavorite(id)
    suspend fun remove(id: Int) = favorites.delete(id)

    suspend fun toggleFavorite(p: PokemonDetailEntity) = db.withTransaction {
        if (favorites.isFavorite(p.id).first()) favorites.delete(p.id)
        else favorites.insert(FavoriteEntity(p.id, p.name, p.spriteUrl, System.currentTimeMillis()))
    }
}

class Pokedex : Application() {
    val repository by lazy { Repository(AppDatabase.get(this)) }
}
