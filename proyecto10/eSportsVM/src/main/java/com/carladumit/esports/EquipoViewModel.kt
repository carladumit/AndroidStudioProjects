package com.example.esports

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class EquipoViewModel : ViewModel() {

    val nombreEquipo: String = "TEAM TITANS"

    private val _jugadores = mutableStateListOf<Jugador>().apply { addAll(jugadoresIniciales()) }
    val jugadores: List<Jugador> get() = _jugadores

    private var siguienteId = _jugadores.size + 1

    fun anadirJugador(nombre: String, nickname: String, rol: String) {
        _jugadores.add(
            Jugador(
                id = siguienteId,
                nombre = nombre,
                nickname = nickname,
                rol = rol,
                iconoRes = R.drawable.f26_mor
            )
        )
        siguienteId++
    }

    fun eliminarJugador(id: Int) {
        _jugadores.removeAll { it.id == id }
    }

    fun editarJugador(id: Int, nombre: String, nickname: String, rol: String) {
        val indice = _jugadores.indexOfFirst { it.id == id }
        if (indice != -1) {
            _jugadores[indice] = _jugadores[indice].copy(
                nombre = nombre,
                nickname = nickname,
                rol = rol
            )
        }
    }
}

