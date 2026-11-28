package com.englishpro.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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

data class Llamada(
    val id: String,
    val titulo: String,
    val tipo: String,
    val duracion: String,
    val descripcion: String,
    val personaje: String,
    val dificultad: String
)

@Composable
fun LlamadasScreen(navController: NavController) {
    val llamadas = listOf(
        Llamada(
            id = "daily1",
            titulo = "Daily Meeting",
            tipo = "Reunión diaria",
            duracion = "5 min",
            descripcion = "Presenta qué hiciste ayer, qué haces hoy y si estás bloqueado",
            personaje = "Team Lead - James",
            dificultad = "A2"
        ),
        Llamada(
            id = "entrevista1",
            titulo = "Entrevista - QA Junior",
            tipo = "Entrevista de Trabajo",
            duracion = "10 min",
            descripcion = "Simulación de entrevista para posición QA Tester",
            personaje = "HR Manager - Sarah",
            dificultad = "B1"
        ),
        Llamada(
            id = "presentacion1",
            titulo = "Presentación de Proyecto",
            tipo = "Presentación",
            duracion = "7 min",
            descripcion = "Presenta tu experiencia en testing y herramientas que usas",
            personaje = "Product Manager - David",
            dificultad = "B1"
        ),
        Llamada(
            id = "1on1",
            titulo = "One-on-One con Manager",
            tipo = "Reunión Privada",
            duracion = "8 min",
            descripcion = "Feedback y planes de crecimiento profesional",
            personaje = "Manager - Lisa",
            dificultad = "B2"
        ),
        Llamada(
            id = "standup",
            titulo = "Standup Rápido",
            tipo = "Standup",
            duracion = "3 min",
            descripcion = "Responde preguntas rápidas sobre tu trabajo actual",
            personaje = "Team Coordinator - Mike",
            dificultad = "A2"
        ),
        Llamada(
            id = "mentoring",
            titulo = "Sesión de Mentoring",
            tipo = "Mentoría",
            duracion = "15 min",
            descripcion = "Haz preguntas técnicas sobre testing y buenas prácticas",
            personaje = "Senior QA - Robert",
            dificultad = "B1"
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("Simulador de Llamadas", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                Text("Practica con personajes virtuales", fontSize = 12.sp, color = Color.Gray)
            }
        }

        // Info Banner
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp, 0.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFEDE9FE))
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Filled.Info, contentDescription = null, tint = PurpleMain, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text("💡 Cómo funciona", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = PurpleMain)
                    Text("Si te equivocas, la llamada se pausa. Verás la frase correcta y la repites.", fontSize = 10.sp, color = Color.Gray)
                }
            }
        }

        // Contenido
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            llamadas.forEach { llamada ->
                LlamadaCard(llamada) {
                    navController.navigate("llamada_simulada")
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun LlamadaCard(llamada: Llamada, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(llamada.titulo, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            color = when (llamada.dificultad) {
                                "A2" -> Color(0xFFFFD700)
                                "B1" -> Color(0xFFFF8C00)
                                "B2" -> Color(0xFFFF4444)
                                else -> Color.Gray
                            },
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                llamada.dificultad,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(4.dp, 2.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(llamada.tipo, fontSize = 12.sp, color = Color.Gray)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Icon(Icons.Filled.Phone, contentDescription = null, tint = PurpleMain, modifier = Modifier.size(24.dp))
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text(llamada.descripcion, fontSize = 12.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(12.dp))

            // Personaje
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF5F0FF), shape = RoundedCornerShape(8.dp))
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(PurpleMain, shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("👤", fontSize = 16.sp)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("Con:", fontSize = 10.sp, color = Color.Gray)
                    Text(llamada.personaje, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = DarkBlue)
                }
                Text(llamada.duracion, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = PurpleMain)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Botón de Iniciar
            Button(
                onClick = onClick,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = PurpleMain),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Iniciar Simulación", fontWeight = FontWeight.Bold)
            }
        }
    }
}
