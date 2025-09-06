package com.example.actsem03_pokeapi.Service
import retrofit2.Call
import retrofit2.http.GET


data class Pokemon(val name: String, val url: String)
data class PokemonResponse(val results: List<Pokemon>)

interface PokeApi {
    @GET("api/v2/pokemon")
    suspend fun getPokemon(): PokemonResponse
}