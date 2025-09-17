// Local: app/kotlin+java/com.example.desafio/MainActivity.kt

package com.example.desafio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.desafio.ui.theme.DesafioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            DesafioTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavegacao()
                }
            }
        }
    }
}

@Composable
fun AppNavegacao() {
    val navController = rememberNavController()

    // O NavHost é o contêiner que decide qual tela mostrar.
    NavHost(navController = navController, startDestination = "lista_personagens") {
        // Rota para a tela de lista
        composable("lista_personagens") {
            // Mostra a nossa tela de lista
            TelaListaPersonagens(navController = navController)
        }

        // Rota para a tela de detalhes, que espera um ID de personagem
        composable(
            route = "detalhes_personagem/{personagemId}",
            arguments = listOf(navArgument("personagemId") { type = NavType.IntType })
        ) { backStackEntry ->
            // Pega o ID que foi passado na navegação
            val personagemId = backStackEntry.arguments?.getInt("personagemId")

            // Se o ID não for nulo, mostra a tela de detalhes
            if (personagemId != null) {
                TelaDetalhesPersonagem(personagemId = personagemId, navController = navController)
            }
        }
    }
}