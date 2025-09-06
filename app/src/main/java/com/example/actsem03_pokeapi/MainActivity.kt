package com.example.actsem03_pokeapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.material3.MaterialTheme

import com.example.actsem03_pokeapi.Composable.Pokedex


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent() {
            MaterialTheme {
                Pokedex()
            }
        }
    }
}