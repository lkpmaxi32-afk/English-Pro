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
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.englishpro.app.ui.theme.PurpleMain
import com.englishpro.app.ui.theme.DarkBlue

@Composable
fun AgentforceScreen(navController: NavController) {
    var tabSeleccionada by remember { mutableStateOf(0) }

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
                Text("Agentforce y Trabajo", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                Text("Prepárate para tu carrera 💼", fontSize = 12.sp, color = Color.Gray)
            }
        }

        // Tabs
        TabRow(
            selectedTabIndex = tabSeleccionada,
            containerColor = Color.White,
            contentColor = PurpleMain,
            divider = {}
        ) {
            Tab(
                selected = tabSeleccionada == 0,
                onClick = { tabSeleccionada = 0 },
                text = { Text("Mi Perfil", fontSize = 12.sp) }
            )
            Tab(
                selected = tabSeleccionada == 1,
                onClick = { tabSeleccionada = 1 },
                text = { Text("Mi CV", fontSize = 12.sp) }
            )
            Tab(
                selected = tabSeleccionada == 2,
                onClick = { tabSeleccionada = 2 },
                text = { Text("Ofertas", fontSize = 12.sp) }
            )
        }

        Divider()

        // Contenido por tab
        when (tabSeleccionada) {
            0 -> MiPerfilTab()
            1 -> MiCVTab()
            2 -> OfertasTab(navController)
        }
    }
}

@Composable
fun MiPerfilTab() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Card de Perfil
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F4F8))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .background(PurpleMain, shape = RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("👤", fontSize = 32.sp)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Maxi", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                        Text("QA Tester | Mendoza, Argentina", fontSize = 12.sp, color = Color.Gray)
                        Row {
                            Icon(Icons.Filled.Star, contentDescription = null, tint = Color(0xFFFFD700), modifier = Modifier.size(16.dp))
                            Text("95% completado", fontSize = 11.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Habilidades
        Text("Habilidades en Inglés", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
        Spacer(modifier = Modifier.height(12.dp))

        listOf(
            "Testing y QA" to 85,
            "Comunicación en Reuniones" to 70,
            "Escritura Profesional" to 65,
            "Pronunciación" to 72
        ).forEach { (habilidad, porcentaje) ->
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(habilidad, fontSize = 12.sp, color = DarkBlue)
                    Text("$porcentaje%", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = PurpleMain)
                }
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = porcentaje / 100f,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp),
                    color = PurpleMain,
                    trackColor = Color.LightGray
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Certificaciones
        Text("Certificaciones", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
        Spacer(modifier = Modifier.height(12.dp))

        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = Color(0xFF4CAF50), modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("Salesforce Agentforce", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                    Text("En progreso - 65% completado", fontSize = 10.sp, color = Color.Gray)
                }
            }
        }
    }
}

@Composable
fun MiCVTab() {
    var cvText by remember { mutableStateOf(TextFieldValue(
        "QA Tester | Manual Testing | Salesforce Agentforce | Looking for remote jobs\n\n" +
        "Localización: Mendoza, Argentina\n\n" +
        "Habilidades:\n" +
        "- Manual Testing\n" +
        "- Test Cases Design\n" +
        "- Bug Reporting\n" +
        "- Salesforce\n" +
        "- Agentforce\n\n" +
        "Inglés: B1 (Intermedio)"
    )) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Edita tu CV en Inglés", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = cvText,
            onValueChange = { cvText = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            label = { Text("Tu CV") },
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PurpleMain),
            shape = RoundedCornerShape(10.dp)
        ) {
            Icon(Icons.Filled.Save, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Guardar CV", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tips
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0))
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("💡 Tips para un buen CV", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                Spacer(modifier = Modifier.height(8.dp))
                listOf(
                    "Destaca tecnologías: Salesforce, Agentforce",
                    "Menciona experiencia en Testing manual",
                    "Indica que buscas trabajo remoto",
                    "Incluye tu certificación en progreso"
                ).forEach { tip ->
                    Row {
                        Text("• ", fontSize = 11.sp, color = Color(0xFFE65100))
                        Text(tip, fontSize = 10.sp, color = Color(0xFF5D4037))
                    }
                }
            }
        }
    }
}

@Composable
fun OfertasTab(navController: NavController) {
    val ofertas = listOf(
        Pair("QA Tester - Remoto", "ACME Corp | $2500 USD/mes"),
        Pair("Junior QA Tester", "TechStart | Buenos Aires + Remoto"),
        Pair("Test Automation Engineer", "StartupLatam | Full Remote")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Ofertas para ti", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
        Spacer(modifier = Modifier.height(12.dp))

        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E7FF))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Filled.Notifications, contentDescription = null, tint = PurpleMain, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("¿Querés practicar una entrevista?", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = PurpleMain)
                    Text("Pega la URL de una oferta y simularemos la entrevista", fontSize = 10.sp, color = Color.Gray)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        ofertas.forEach { (titulo, detalles) ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { navController.navigate("entrevista_trabajo") },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                border = CardDefaults.outlinedCardBorder()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(titulo, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = PurpleMain)
                    Text(detalles, fontSize = 11.sp, color = Color.Gray)
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { navController.navigate("entrevista_trabajo") },
                        modifier = Modifier
                            .align(Alignment.End)
                            .height(32.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PurpleMain),
                        shape = RoundedCornerShape(6.dp),
                        contentPadding = PaddingValues(12.dp, 4.dp)
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Practicar", fontSize = 10.sp)
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}
