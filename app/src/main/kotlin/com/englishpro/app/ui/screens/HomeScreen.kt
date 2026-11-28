package com.englishpro.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.englishpro.app.ui.theme.PurpleMain
import com.englishpro.app.ui.theme.DarkBlue
import com.englishpro.app.ui.theme.LightBlue

@Composable
fun HomeScreen(navController: NavController) {
    var selectedLevel by remember { mutableStateOf("A1") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Header
        Text(
            "English Pro",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = PurpleMain
        )
        Text(
            "Inglés para Programadores",
            fontSize = 14.sp,
            color = Color.Gray,
            fontWeight = FontWeight.Light
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "¡Hola Maxi! 👋",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = DarkBlue
        )
        Text(
            "Vamos a practicar hoy",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Selector de Niveles
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            listOf("A1", "A2", "B1", "B2").forEach { level ->
                Button(
                    onClick = { selectedLevel = level },
                    modifier = Modifier
                        .width(80.dp)
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedLevel == level) PurpleMain else Color.LightGray,
                        contentColor = if (selectedLevel == level) Color.White else Color.DarkGray
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(level, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Progreso y Estadísticas
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F0FF))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Nivel $selectedLevel", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                        Text("Progreso hoy", fontSize = 12.sp, color = Color.Gray)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("🔥 5 días", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFF6B35))
                        Text("⭐ 240 puntos", fontSize = 12.sp, color = Color.Gray)
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                LinearProgressIndicator(
                    progress = 0.65f,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),
                    color = PurpleMain,
                    trackColor = Color.LightGray
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text("65% completado", fontSize = 12.sp, color = Color.Gray)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Módulos
        Text(
            "Módulos de Aprendizaje",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = DarkBlue
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Módulo Cards
        listOf(
            Triple("Programación", "Vocabulario de testing", "code"),
            Triple("Simulador de Llamadas", "Practica daily meetings", "phone"),
            Triple("Mi Diccionario", "Palabras guardadas", "book"),
            Triple("Recreo - Básquet", "Frases de cancha", "basketball"),
            Triple("Agentforce y Trabajo", "Prepárate para trabajar", "work")
        ).forEachIndexed { index, (title, desc, _) ->
            val colors = listOf(
                PurpleMain,
                DarkBlue,
                LightBlue,
                Color(0xFFFF6B35),
                Color(0xFF4CAF50)
            )
            val routes = listOf(
                "modulo/programacion",
                "modulo/llamadas",
                "modulo/diccionario",
                "modulo/basquet",
                "modulo/agentforce"
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .clickable { navController.navigate(routes[index]) },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(colors[index].copy(alpha = 0.1f), shape = RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Code,
                            contentDescription = title,
                            tint = colors[index],
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                        Text(desc, fontSize = 12.sp, color = Color.Gray)
                    }
                    Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = Color.Gray)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Botón Flotante de Acción Principal
        Button(
            onClick = { navController.navigate("practica/basico") },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PurpleMain,
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Iniciar Práctica Hoy", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
