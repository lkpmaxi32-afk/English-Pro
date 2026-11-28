package com.englishpro.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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

data class Palabra(
    val id: String,
    val palabra: String,
    val pronunciacion: String,
    val significado: String,
    val ejemploIngles: String,
    val ejemploEspanol: String,
    val categoria: String,
    val dificultad: String,
    val fechaGuardada: String
)

@Composable
fun DiccionarioScreen(navController: NavController) {
    val palabrasGuardadas = listOf(
        Palabra(
            id = "1",
            palabra = "Bug",
            pronunciacion = "bʌɡ",
            significado = "Error o fallo en el código",
            ejemploIngles = "I found a critical bug in the login module",
            ejemploEspanol = "Encontré un error crítico en el módulo de login",
            categoria = "Testing",
            dificultad = "A1",
            fechaGuardada = "Hoy"
        ),
        Palabra(
            id = "2",
            palabra = "Blocker",
            pronunciacion = "ˈblɑːkər",
            significado = "Obstáculo que impide avanzar",
            ejemploIngles = "We have a blocker waiting for the API",
            ejemploEspanol = "Tenemos un obstáculo esperando la API",
            categoria = "Trabajo",
            dificultad = "A2",
            fechaGuardada = "Ayer"
        ),
        Palabra(
            id = "3",
            palabra = "Regression Testing",
            pronunciacion = "rɪˈɡreʃən ˈtestɪŋ",
            significado = "Pruebas para verificar que funciones existentes siguen funcionando",
            ejemploIngles = "We need to do regression testing before release",
            ejemploEspanol = "Necesitamos hacer pruebas de regresión antes del lanzamiento",
            categoria = "Testing",
            dificultad = "B1",
            fechaGuardada = "Hace 2 días"
        ),
        Palabra(
            id = "4",
            palabra = "Deployment",
            pronunciacion = "dɪˈplɔɪmənt",
            significado = "Implementación o puesta en producción",
            ejemploIngles = "The deployment is scheduled for Friday",
            ejemploEspanol = "La implementación está programada para el viernes",
            categoria = "Trabajo",
            dificultad = "B1",
            fechaGuardada = "Hace 3 días"
        )
    )

    var busqueda by remember { mutableStateOf("") }
    var palabraSeleccionada by remember { mutableStateOf<Palabra?>(null) }

    if (palabraSeleccionada != null) {
        PalabraDetailBottomSheet(palabraSeleccionada!!) {
            palabraSeleccionada = null
        }
    }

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
                Text("Mi Diccionario", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                Text("${palabrasGuardadas.size} palabras guardadas", fontSize = 12.sp, color = Color.Gray)
            }
        }

        // Búsqueda
        SearchBar(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp, 0.dp),
            query = busqueda,
            onQueryChange = { busqueda = it },
            onSearch = {},
            active = false,
            onActiveChange = {},
            leadingIcon = {
                Icon(Icons.Filled.Search, contentDescription = null, tint = Color.Gray)
            },
            placeholder = {
                Text("Buscar palabra...", fontSize = 12.sp, color = Color.Gray)
            },
            shape = RoundedCornerShape(12.dp),
            colors = SearchBarDefaults.colors(
                containerColor = Color(0xFFF5F5F5),
                dividerColor = Color.Transparent
            )
        ) {}

        Spacer(modifier = Modifier.height(12.dp))

        // Lista de palabras
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(palabrasGuardadas) { palabra ->
                PalabraItem(palabra) {
                    palabraSeleccionada = palabra
                }
            }
            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        // Botón Agregar
        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PurpleMain),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Agregar Palabra", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PalabraItem(palabra: Palabra, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(palabra.palabra, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = PurpleMain)
                Text(palabra.pronunciacion, fontSize = 11.sp, color = Color.Gray, fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace)
                Spacer(modifier = Modifier.height(6.dp))
                Text(palabra.significado, fontSize = 12.sp, color = DarkBlue)
                Spacer(modifier = Modifier.height(8.dp))
                Row {
                    Surface(
                        color = Color(0xFFE0E7FF),
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            palabra.categoria,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = PurpleMain,
                            modifier = Modifier.padding(6.dp, 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(palabra.fechaGuardada, fontSize = 10.sp, color = Color.Gray)
                }
            }
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(onClick = { }, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Filled.VolumeUp, contentDescription = "Pronunciar", tint = PurpleMain, modifier = Modifier.size(20.dp))
                }
                IconButton(onClick = { }, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Filled.MoreVert, contentDescription = "Más", tint = Color.Gray, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

@Composable
fun PalabraDetailBottomSheet(palabra: Palabra, onDismiss: () -> Unit) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        scrimColor = Color.Black.copy(alpha = 0.32f)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .padding(bottom = 24.dp)
        ) {
            // Palabra y pronunciación
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(palabra.palabra, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = PurpleMain)
                    Text(palabra.pronunciacion, fontSize = 12.sp, color = Color.Gray, fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace)
                }
                IconButton(onClick = { }) {
                    Icon(Icons.Filled.VolumeUp, contentDescription = null, tint = PurpleMain, modifier = Modifier.size(28.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Significado
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F4F8))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Significado", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(palabra.significado, fontSize = 14.sp, color = DarkBlue)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Ejemplo en inglés
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E7FF))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Ejemplo en Inglés", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = PurpleMain)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(palabra.ejemploIngles, fontSize = 13.sp, color = DarkBlue)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Ejemplo en español
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("En Español", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(palabra.ejemploEspanol, fontSize = 13.sp, color = Color(0xFF5D4037))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Botones de acción
            Button(
                onClick = { onDismiss() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PurpleMain),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(Icons.Filled.School, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Practicar con esta palabra", fontWeight = FontWeight.Bold)
            }
        }
    }
}
