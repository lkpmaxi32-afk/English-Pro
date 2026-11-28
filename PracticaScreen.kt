package com.englishpro.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.englishpro.app.ui.theme.PurpleMain
import com.englishpro.app.ui.theme.DarkBlue
import com.englishpro.app.ui.theme.LightBlue

@Composable
fun PracticaScreen(tipo: String, navController: NavController) {
    var step by remember { mutableStateOf(0) }
    var respuestaUsuario by remember { mutableStateOf("") }
    var esCorrecta by remember { mutableStateOf(false) }

    val ejercicios = when (tipo) {
        "presentacion" -> listOf(
            Ejercicio(
                pregunta = "¿Cómo te presentarías en una entrevista de trabajo?",
                fraseCorrecta = "Hi, I'm Maxi, I'm a QA Tester from Argentina",
                tipoRespuesta = "escritura",
                opciones = listOf(
                    "Hi, I'm Maxi, I'm a QA Tester from Argentina",
                    "Hi, I'm Maxi, I work as a QA",
                    "Hello, my name is Maxi and I test"
                )
            ),
            Ejercicio(
                pregunta = "¿Qué herramientas usas?",
                fraseCorrecta = "I use Salesforce Agentforce for testing",
                tipoRespuesta = "escritura",
                opciones = listOf()
            )
        )
        "bug" -> listOf(
            Ejercicio(
                pregunta = "Reporta un bug que encontraste",
                fraseCorrecta = "I found a critical bug in the login page",
                tipoRespuesta = "escritura",
                opciones = listOf()
            ),
            Ejercicio(
                pregunta = "¿Dónde aparece el error?",
                fraseCorrecta = "The error appears when users click submit",
                tipoRespuesta = "escritura",
                opciones = listOf()
            )
        )
        else -> listOf(
            Ejercicio(
                pregunta = "¿Cuál es tu rol?",
                fraseCorrecta = "I'm a QA Tester",
                tipoRespuesta = "seleccion",
                opciones = listOf(
                    "I'm a QA Tester",
                    "I'm a developer",
                    "I'm a manager"
                )
            )
        )
    }

    if (step < ejercicios.size) {
        val ejercicio = ejercicios[step]

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
        ) {
            // Progress Bar
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.Close, contentDescription = "Cerrar")
                    }
                    Text(
                        "Pregunta ${step + 1} de ${ejercicios.size}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.MoreVert, contentDescription = "Más opciones")
                    }
                }

                LinearProgressIndicator(
                    progress = (step + 1) / ejercicios.size.toFloat(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp),
                    color = PurpleMain,
                    trackColor = Color.LightGray
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Contenido
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Icono de pregunta
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color(0xFFFFC107), shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("❓", fontSize = 40.sp)
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Pregunta
                Text(
                    ejercicio.pregunta,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkBlue,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Campo de respuesta
                when (ejercicio.tipoRespuesta) {
                    "seleccion" -> {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            ejercicio.opciones.forEachIndexed { index, opcion ->
                                Button(
                                    onClick = {
                                        respuestaUsuario = opcion
                                        esCorrecta = opcion == ejercicio.fraseCorrecta
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFFF0F0F0),
                                        contentColor = DarkBlue
                                    ),
                                    shape = RoundedCornerShape(12.dp),
                                    border = if (respuestaUsuario == opcion) {
                                        CardDefaults.outlinedCardBorder().copy(\n                            width = 2.dp\n                        )\n                    } else null\n                                ) {\n                                    Text(opcion, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)\n                                }\n                            }\n                        }\n                    }\n                    "escritura" -> {\n                        OutlinedTextField(\n                            value = respuestaUsuario,\n                            onValueChange = { respuestaUsuario = it },\n                            modifier = Modifier\n                                .fillMaxWidth()\n                                .height(100.dp),\n                            label = { Text("Tu respuesta") },\n                            shape = RoundedCornerShape(12.dp),\n                            maxLines = 3\n                        )\n                    }\n                    else -> {}\n                }\n            }\n\n            // Botones de acción\n            Column(modifier = Modifier.padding(16.dp)) {\n                if (respuestaUsuario.isNotEmpty()) {\n                    Button(\n                        onClick = {\n                            esCorrecta = respuestaUsuario.trim().lowercase() == ejercicio.fraseCorrecta.lowercase()\n                        },\n                        modifier = Modifier\n                            .fillMaxWidth()\n                            .height(48.dp),\n                        colors = ButtonDefaults.buttonColors(containerColor = PurpleMain),\n                        shape = RoundedCornerShape(12.dp)\n                    ) {\n                        Icon(Icons.Filled.Check, contentDescription = null)\n                        Spacer(modifier = Modifier.width(8.dp))\n                        Text("Verificar", fontWeight = FontWeight.Bold, fontSize = 16.sp)\n                    }\n                }\n\n                if (respuestaUsuario.isNotEmpty() && esCorrecta) {\n                    Spacer(modifier = Modifier.height(12.dp))\n                    Button(\n                        onClick = {\n                            step += 1\n                            respuestaUsuario = \"\"\n                            esCorrecta = false\n                        },\n                        modifier = Modifier\n                            .fillMaxWidth()\n                            .height(48.dp),\n                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),\n                        shape = RoundedCornerShape(12.dp)\n                    ) {\n                        Icon(Icons.Filled.PlayArrow, contentDescription = null)\n                        Spacer(modifier = Modifier.width(8.dp))\n                        Text(if (step + 1 < ejercicios.size) \"Siguiente\" else \"Finalizar\", fontWeight = FontWeight.Bold)\n                    }\n                }\n\n                if (respuestaUsuario.isNotEmpty() && !esCorrecta) {\n                    Spacer(modifier = Modifier.height(12.dp))\n                    Card(\n                        shape = RoundedCornerShape(12.dp),\n                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE))\n                    ) {\n                        Column(modifier = Modifier.padding(12.dp)) {\n                            Text("La respuesta correcta es:\", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFFD32F2F))\n                            Spacer(modifier = Modifier.height(6.dp))\n                            Text(ejercicio.fraseCorrecta, fontSize = 13.sp, color = DarkBlue, fontWeight = FontWeight.SemiBold)\n                        }\n                    }\n                }\n            }\n        }\n    } else {\n        // Pantalla de completado\n        Column(\n            modifier = Modifier\n                .fillMaxSize()\n                .background(Color.White)\n                .padding(16.dp),\n            verticalArrangement = Arrangement.Center,\n            horizontalAlignment = Alignment.CenterHorizontally\n        ) {\n            Box(\n                modifier = Modifier\n                    .size(100.dp)\n                    .background(Color(0xFF4CAF50), shape = CircleShape),\n                contentAlignment = Alignment.Center\n            ) {\n                Text(\"✅\", fontSize = 50.sp)\n            }\n            Spacer(modifier = Modifier.height(24.dp))\n            Text(\"¡Excelente!\", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = PurpleMain)\n            Spacer(modifier = Modifier.height(8.dp))\n            Text(\"Completaste todos los ejercicios\", fontSize = 14.sp, color = Color.Gray)\n            Spacer(modifier = Modifier.height(32.dp))\n            Button(\n                onClick = { navController.navigate(\"resultados/practica_${tipo}\") },\n                modifier = Modifier\n                    .fillMaxWidth()\n                    .height(48.dp),\n                colors = ButtonDefaults.buttonColors(containerColor = PurpleMain),\n                shape = RoundedCornerShape(12.dp)\n            ) {\n                Text(\"Ver Resultados\", fontWeight = FontWeight.Bold, fontSize = 16.sp)\n            }\n        }\n    }\n}\n\ndata class Ejercicio(\n    val pregunta: String,\n    val fraseCorrecta: String,\n    val tipoRespuesta: String, // \"escritura\", \"seleccion\", \"voz\"\n    val opciones: List<String>\n)\n