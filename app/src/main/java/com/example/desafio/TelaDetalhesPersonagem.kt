// Local: app/kotlin+java/com.example.desafio/TelaDetalhesPersonagem.kt

package com.example.desafio

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaDetalhesPersonagem(personagemId: Int, navController: NavController) {
    val personagem = DadosPersonagens.lista.find { it.id == personagemId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(personagem?.nome ?: "Detalhes") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { paddingValues ->
        if (personagem != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                DetalheItem(label = "Nome", value = personagem.nome)
                DetalheItem(label = "Espécie", value = personagem.especie)
                DetalheItem(label = "Classe", value = personagem.classe)
                DetalheItem(label = "Level", value = personagem.level.toString())
            }
        } else {
            Box(modifier = Modifier.fillMaxSize()) {
                Text("Personagem não encontrado.")
            }
        }
    }
}

@Composable
fun DetalheItem(label: String, value: String) {
    Column {
        Text(
            text = label,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}