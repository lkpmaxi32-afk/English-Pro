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
        Header()

        Spacer(modifier = Modifier.height(24.dp))

        // Selector de Niveles
        NivelesSelector(selectedLevel) { selectedLevel = it }

        Spacer(modifier = Modifier.height(24.dp))

        // Progreso y Estadísticas
        ProgressCard(selectedLevel)

        Spacer(modifier = Modifier.height(24.dp))

        // Módulos
        Text(
            "Módulos de Aprendizaje",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = DarkBlue
        )

        Spacer(modifier = Modifier.height(12.dp))

        ModuloCard(
            icon = Icons.Filled.Code,
            titulo = "Programación",
            descripcion = "Vocabulario y frases de programación y testing",
            color = PurpleMain,
            onClick = { navController.navigate("modulo/programacion") }
        )

        ModuloCard(
            icon = Icons.Filled.Phone,
            titulo = "Simulador de Llamadas",
            descripcion = "Practica daily meetings y entrevistas",
            color = DarkBlue,
            onClick = { navController.navigate("modulo/llamadas") }
        )

        ModuloCard(
            icon = Icons.Filled.MenuBook,
            titulo = "Mi Diccionario",
            descripcion = "Palabras y frases que guardaste",
            color = LightBlue,
            onClick = { navController.navigate("modulo/diccionario") }
        )

        ModuloCard(
            icon = Icons.Filled.SportBasketball,
            titulo = "Recreo - Básquet",
            descripcion = "Frases de cancha en inglés",
            color = Color(0xFFFF6B35), // Naranja para contrastar
            onClick = { navController.navigate("modulo/basquet") }
        )

        ModuloCard(
            icon = Icons.Filled.Work,
            titulo = "Agentforce y Trabajo",
            descripcion = "Prepárate para postulaciones",
            color = Color(0xFF4CAF50), // Verde
            onClick = { navController.navigate("modulo/agentforce") }
        )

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

@Composable
fun Header() {
    Column {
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
    }
}

@Composable
fun NivelesSelector(selectedLevel: String, onLevelSelected: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        listOf("A1", "A2", "B1", "B2").forEach { level ->
            LevelButton(
                level = level,
                isSelected = selectedLevel == level,
                onClick = { onLevelSelected(level) }
            )
        }
    }
}

@Composable
fun LevelButton(level: String, isSelected: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .width(80.dp)
            .height(48.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) PurpleMain else Color.LightGray,
            contentColor = if (isSelected) Color.White else Color.DarkGray
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(level, fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ProgressCard(level: String) {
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
                    Text("Nivel $level", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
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
}

@Composable
fun ModuloCard(
    icon: androidx.compose.material.icons.Icons.Filled,
    titulo: String,
    descripcion: String,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() },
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
                    .background(color.copy(alpha = 0.1f), shape = RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = titulo,
                    tint = color,
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(titulo, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                Text(descripcion, fontSize = 12.sp, color = Color.Gray)
            }
            Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = Color.Gray)
        }
    }
}
