// Local: app/kotlin+java/com.example.desafio/Personagem.kt

package com.example.desafio

// data class é perfeita para armazenar dados.
data class Personagem(
    val id: Int, // Um identificador único para cada personagem
    val nome: String,
    val especie: String,
    val classe: String,
    val level: Int
)

// Vamos criar uma lista de dados de exemplo para usar no app
object DadosPersonagens {
    val lista = listOf(
        Personagem(1, "Legolas", "Elfo", "Arqueiro", 12),
        Personagem(2, "Gimli", "Anão", "Guerreiro", 10),
        Personagem(3, "Aragorn", "Humano", "Ranger", 15),
        Personagem(4, "Gandalf", "Istari", "Mago", 20)
    )
}