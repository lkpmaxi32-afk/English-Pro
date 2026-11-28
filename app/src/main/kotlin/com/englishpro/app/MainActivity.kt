package com.englishpro.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.englishpro.app.ui.screens.HomeScreen
import com.englishpro.app.ui.screens.ProgramacionScreen
import com.englishpro.app.ui.screens.LlamadasScreen
import com.englishpro.app.ui.screens.DiccionarioScreen
import com.englishpro.app.ui.screens.BasquetScreen
import com.englishpro.app.ui.screens.AgentforceScreen
import com.englishpro.app.ui.screens.PracticaScreen
import com.englishpro.app.ui.screens.LlamadaSimuladaScreen
import com.englishpro.app.ui.screens.EntrevistaTrabajoScreen
import com.englishpro.app.ui.screens.ResultadosScreen
import com.englishpro.app.ui.theme.EnglishProTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EnglishProTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    EnglishProApp(navController)
                }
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
            // LevelDetailScreen implementar en próxima fase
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
