package ru.labs.lab6

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity
data class PokemonListEntity(@PrimaryKey val name: String, val url: String, val pageOffset: Int)

@Entity
data class PokemonDetailEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val spriteUrl: String?,
    val types: String,
    val statsJson: String,
    val height: Int,
    val weight: Int,
    val cachedAt: Long
)

@Entity
data class FavoriteEntity(
    @PrimaryKey val pokemonId: Int,
    val name: String,
    val spriteUrl: String?,
    val addedAt: Long
)

@Dao
interface PokemonListDao {
    @Query("SELECT * FROM PokemonListEntity WHERE pageOffset = :offset ORDER BY rowid")
    fun page(offset: Int): Flow<List<PokemonListEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM PokemonListEntity WHERE pageOffset = :offset)")
    suspend fun hasPage(offset: Int): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(rows: List<PokemonListEntity>)
}

@Dao
interface PokemonDetailDao {
    @Query("SELECT * FROM PokemonDetailEntity WHERE id = :id")
    suspend fun getById(id: Int): PokemonDetailEntity?

    @Query("SELECT * FROM PokemonDetailEntity WHERE name = :name")
    suspend fun getByName(name: String): PokemonDetailEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(row: PokemonDetailEntity)
}

@Dao
interface FavoriteDao {
    @Query("SELECT * FROM FavoriteEntity ORDER BY addedAt DESC")
    fun all(): Flow<List<FavoriteEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM FavoriteEntity WHERE pokemonId = :id)")
    fun isFavorite(id: Int): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(row: FavoriteEntity)

    @Query("DELETE FROM FavoriteEntity WHERE pokemonId = :id")
    suspend fun delete(id: Int)
}

@Database(entities = [PokemonListEntity::class, PokemonDetailEntity::class, FavoriteEntity::class],
    version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun listDao(): PokemonListDao
    abstract fun detailDao(): PokemonDetailDao
    abstract fun favoriteDao(): FavoriteDao

    companion object {
        @Volatile private var instance: AppDatabase? = null

        fun get(context: Context): AppDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(context.applicationContext, AppDatabase::class.java,
                "pokedex.db").build().also { instance = it }
        }
    }
}
