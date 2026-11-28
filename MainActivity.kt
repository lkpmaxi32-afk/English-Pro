package com.englishpro.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.englishpro.app.ui.screens.*
import com.englishpro.app.ui.theme.EnglishProTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EnglishProTheme {
                val navController = rememberNavController()
                EnglishProApp(navController)
            }
        }
    }
}

@Composable
fun EnglishProApp(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("nivel/{level}") { backStackEntry ->
            val level = backStackEntry.arguments?.getString("level") ?: "A1"
            LevelDetailScreen(level, navController)
        }
        composable("modulo/programacion") { ProgramacionScreen(navController) }
        composable("modulo/llamadas") { LlamadasScreen(navController) }
        composable("modulo/diccionario") { DiccionarioScreen(navController) }
        composable("modulo/basquet") { BasquetScreen(navController) }
        composable("modulo/agentforce") { AgentforceScreen(navController) }
        composable("practica/{tipo}") { backStackEntry ->
            val tipo = backStackEntry.arguments?.getString("tipo") ?: "basico"
            PracticaScreen(tipo, navController)
        }
        composable("llamada_simulada") { LlamadaSimuladaScreen(navController) }
        composable("entrevista_trabajo") { EntrevistaTrabajoScreen(navController) }
        composable("resultados/{idPractica}") { backStackEntry ->
            val idPractica = backStackEntry.arguments?.getString("idPractica") ?: ""
            ResultadosScreen(idPractica, navController)
        }
    }
}
