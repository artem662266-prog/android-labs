package ru.labs.lab6

import com.google.gson.annotations.SerializedName
import retrofit2.http.*

data class Reference(val name: String, val url: String)
data class Page(val results: List<Reference>, val next: String?)
data class Sprite(@SerializedName("front_default") val front: String?)
data class TypeSlot(val type: Reference)
data class Stat(@SerializedName("base_stat") val value: Int, val stat: Reference)
data class Pokemon(
    val id: Int, val name: String, val sprites: Sprite, val types: List<TypeSlot>,
    val stats: List<Stat>, val height: Int, val weight: Int
)

interface PokemonApi {
    @GET("pokemon")
    suspend fun page(@Query("limit") limit: Int, @Query("offset") offset: Int): Page

    @GET("pokemon/{idOrName}/")
    suspend fun detail(@Path("idOrName") key: String): Pokemon
}
