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

data class Topico(
    val id: String,
    val titulo: String,
    val descripcion: String,
    val nivel: String,
    val ejemplos: List<String>,
    val vocabulario: List<Pair<String, String>>
)

@Composable
fun ProgramacionScreen(navController: NavController) {
    val topicos = listOf(
        Topico(
            id = "presentacion",
            titulo = "Presentarse",
            descripcion = "Cómo presentarte en reuniones de trabajo",
            nivel = "A1",
            ejemplos = listOf(
                "Hi, I'm Maxi, I'm a QA Tester",
                "I work with Salesforce Agentforce",
                "I'm based in Mendoza, Argentina"
            ),
            vocabulario = listOf(
                "QA Tester" to "Probador de Calidad",
                "Manual Testing" to "Pruebas Manuales",
                "Test Case" to "Caso de Prueba"
            )
        ),
        Topico(
            id = "bug",
            titulo = "Explicar un Bug",
            descripcion = "Cómo reportar problemas encontrados",
            nivel = "A2",
            ejemplos = listOf(
                "I found a bug in the login page",
                "The error appears when users click submit",
                "It's reproducible on Chrome and Firefox"
            ),
            vocabulario = listOf(
                "Bug" to "Error o Fallo",
                "Reproduce" to "Reproducir",
                "Critical" to "Crítico/a"
            )
        ),
        Topico(
            id = "daily",
            titulo = "Daily Meeting",
            descripcion = "Qué hiciste, qué haces hoy, si estás bloqueado",
            nivel = "A2",
            ejemplos = listOf(
                "Yesterday I tested the login flow",
                "Today I'm working on payment integration tests",
                "I'm blocked waiting for the API documentation"
            ),
            vocabulario = listOf(
                "Blocker" to "Bloqueador/Obstáculo",
                "Integration" to "Integración",
                "Sprint" to "Sprint"
            )
        ),
        Topico(
            id = "mails",
            titulo = "Mails y Slack",
            descripcion = "Escribir mensajes profesionales en inglés",
            nivel = "B1",
            ejemplos = listOf(
                "Hi team, I've completed the testing for release 2.1",
                "Could you review my test cases when you have time?",
                "Following up on the deployment schedule"
            ),
            vocabulario = listOf(
                "Following up" to "Dar seguimiento",
                "Release" to "Lanzamiento",
                "Deployment" to "Implementación"
            )
        ),
        Topico(
            id = "vocabulario_testing",
            titulo = "Vocabulario Testing/QA",
            descripcion = "Términos esenciales para testing",
            nivel = "A2",
            ejemplos = listOf(
                "Test Environment | Sandbox | UAT",
                "Regression Testing | Smoke Test",
                "API | Automation | Coverage"
            ),
            vocabulario = listOf(
                "Regression Testing" to "Pruebas de Regresión",
                "Smoke Test" to "Prueba de Humo",
                "Coverage" to "Cobertura"
            )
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
                Text("Programación", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                Text("Vocabulario de Testing y QA", fontSize = 12.sp, color = Color.Gray)
            }
        }

        // Contenido
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            topicos.forEach { topico ->
                TopicoCard(topico) {
                    navController.navigate("practica/${topico.id}")
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun TopicoCard(topico: Topico, onClick: () -> Unit) {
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
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(topico.titulo, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                Surface(
                    color = when (topico.nivel) {
                        "A1" -> Color(0xFF90EE90)
                        "A2" -> Color(0xFFFFD700)
                        "B1" -> Color(0xFFFF8C00)
                        else -> Color.Gray
                    },
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier.padding(4.dp)
                ) {
                    Text(
                        topico.nivel,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(4.dp, 2.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(topico.descripcion, fontSize = 12.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(12.dp))
            
            // Ejemplo principal
            if (topico.ejemplos.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF0F4F8), shape = RoundedCornerShape(8.dp))
                        .padding(12.dp)
                ) {
                    Text(
                        "\"${topico.ejemplos[0]}\"",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = PurpleMain,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Mini vocabulario
            Text("📚 Vocabulario clave", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
            Spacer(modifier = Modifier.height(6.dp))
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                topico.vocabulario.take(2).forEach { (palabra, definicion) ->
                    Row {
                        Text("• ", fontSize = 12.sp, color = PurpleMain)
                        Column {
                            Text(palabra, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = DarkBlue)
                            Text(definicion, fontSize = 10.sp, color = Color.Gray)
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = { },
                modifier = Modifier
                    .align(Alignment.End)
                    .height(32.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PurpleMain),
                shape = RoundedCornerShape(6.dp),
                contentPadding = PaddingValues(8.dp, 4.dp)
            ) {
                Text("Practicar", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}
