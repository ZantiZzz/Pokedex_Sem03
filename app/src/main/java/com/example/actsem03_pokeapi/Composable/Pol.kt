package com.example.actsem03_pokeapi.Composable

import com.example.actsem03_pokeapi.Service.PokeApi
import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.actsem03_pokeapi.Service.Pokemon
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Composable
fun Pokedex() {
    val retrofit = Retrofit.Builder()
        .baseUrl("https://pokeapi.co/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService = retrofit.create(PokeApi::class.java)

    var isLoading by remember { mutableStateOf(true) }
    var hasNetworkError by remember { mutableStateOf(false) }
    var pokemons by remember { mutableStateOf(listOf<Pokemon>()) }

    LaunchedEffect(Unit) {
        try {
            isLoading = true
            hasNetworkError = false
            val response = apiService.getPokemon()
            pokemons = response.results
        } catch (e: Exception) {
            hasNetworkError = true
            Log.e("MAIN_APP", e.toString())
        } finally {
            isLoading = false
        }
    }

    if (hasNetworkError) {
        Text("No se ha podido conectar con el servicio para obtener los pokemones")
    } else if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        Column {
            Button(
                onClick = {
                    pokemons = pokemons + Pokemon(
                        "Nuevo Pokemon",
                        "https://pokeapi.co/api/v2/pokemon/000/"
                    )
                },
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxWidth()
            ) {
                Text("Add New Pokemon to Pokedex")
            }
            LazyColumn(modifier = Modifier.fillMaxWidth()) {
                items(pokemons) { pokemon ->
                    Column(modifier = Modifier.padding(8.dp)) {
                        Text(pokemon.name, style = MaterialTheme.typography.titleMedium)
                        Text(pokemon.url, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

