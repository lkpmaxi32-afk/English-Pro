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

data class FraseBasquet(
    val id: String,
    val frase: String,
    val pronunciacion: String,
    val significado: String,
    val tipo: String
)

@Composable
fun BasquetScreen(navController: NavController) {
    val frases = listOf(
        FraseBasquet(
            id = "1",
            frase = "Nice shot!",
            pronunciacion = "naɪs ʃɑːt",
            significado = "¡Buen tiro!",
            tipo = "Elogio"
        ),
        FraseBasquet(
            id = "2",
            frase = "Pass the ball!",
            pronunciacion = "pæs ðə bɔːl",
            significado = "¡Pasa la pelota!",
            tipo = "Instrucción"
        ),
        FraseBasquet(
            id = "3",
            frase = "Good defense!",
            pronunciacion = "ɡʊd ˈdiːfens",
            significado = "¡Buena defensa!",
            tipo = "Elogio"
        ),
        FraseBasquet(
            id = "4",
            frase = "Let's go!",
            pronunciacion = "lets ɡoʊ",
            significado = "¡Vamos!",
            tipo = "Motivación"
        ),
        FraseBasquet(
            id = "5",
            frase = "You got this!",
            pronunciacion = "juː ɡɑːt ðɪs",
            significado = "¡Vos podés!",
            tipo = "Motivación"
        ),
        FraseBasquet(
            id = "6",
            frase = "Great team work!",
            pronunciacion = "ɡreɪt tiːm wɜːrk",
            significado = "¡Gran trabajo en equipo!",
            tipo = "Elogio"
        ),
        FraseBasquet(
            id = "7",
            frase = "Defend the zone!",
            pronunciacion = "dɪˈfend ðə zoʊn",
            significado = "¡Defiende la zona!",
            tipo = "Instrucción"
        ),
        FraseBasquet(
            id = "8",
            frase = "Fast break!",
            pronunciacion = "fæst breɪk",
            significado = "¡Contraataque!",
            tipo = "Juego"
        ),
        FraseBasquet(
            id = "9",
            frase = "Pick and roll!",
            pronunciacion = "pɪk ænd roʊl",
            significado = "¡Bloqueo y roleo!",
            tipo = "Jugada"
        ),
        FraseBasquet(
            id = "10",
            frase = "Water timeout!",
            pronunciacion = "ˈwɔːtər ˈtaɪmaʊt",
            significado = "¡Tiempo muerto de agua!",
            tipo = "Pausa"
        )
    )

    var categoriaSeleccionada by remember { mutableStateOf("Todo") }
    var fraseSeleccionada by remember { mutableStateOf<FraseBasquet?>(null) }

    if (fraseSeleccionada != null) {
        FraseBasquetDetail(fraseSeleccionada!!) {
            fraseSeleccionada = null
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
                Text("Recreo - Básquet", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                Text("Frases de cancha en inglés 🏀", fontSize = 12.sp, color = Color.Gray)
            }
        }

        // Info Banner
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp, 0.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFE0B2))
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Filled.SportBasketball, contentDescription = null, tint = Color(0xFFE65100), modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Aprende frases que escucharás en la cancha con angloparlantes", fontSize = 10.sp, color = Color(0xFF5D4037))
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Categorías
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("Todo", "Elogio", "Instrucción", "Motivación", "Jugada").forEach { cat ->
                FilterChip(
                    selected = categoriaSeleccionada == cat,
                    onClick = { categoriaSeleccionada = cat },
                    label = { Text(cat, fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PurpleMain,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Lista de frases
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(frases) { frase ->
                FraseBasquetCard(frase) {
                    fraseSeleccionada = frase
                }
            }
            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun FraseBasquetCard(frase: FraseBasquet, onClick: () -> Unit) {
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
                Text(
                    frase.frase,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE65100)
                )
                Text(frase.pronunciacion, fontSize = 11.sp, color = Color.Gray, fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace)
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(frase.significado, fontSize = 12.sp, color = DarkBlue)
                    Surface(
                        color = Color(0xFFFFE0B2),
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            frase.tipo,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFE65100),
                            modifier = Modifier.padding(6.dp, 2.dp)
                        )
                    }
                }
            }
            IconButton(onClick = { }) {
                Icon(Icons.Filled.VolumeUp, contentDescription = null, tint = Color(0xFFE65100), modifier = Modifier.size(20.dp))
            }
        }
    }
}

@Composable
fun FraseBasquetDetail(frase: FraseBasquet, onDismiss: () -> Unit) {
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(frase.frase, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                IconButton(onClick = { }) {
                    Icon(Icons.Filled.VolumeUp, contentDescription = null, tint = Color(0xFFE65100), modifier = Modifier.size(24.dp))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(frase.pronunciacion, fontSize = 12.sp, color = Color.Gray, fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace)

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFE0B2))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Significado", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(frase.significado, fontSize = 14.sp, color = DarkBlue)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Surface(
                color = Color(0xFFFFE0B2),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    "Categoría: ${frase.tipo}",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE65100),
                    modifier = Modifier.padding(12.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { onDismiss() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE65100)),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(Icons.Filled.PlayArrow, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Practicar pronunciación", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun rememberScrollState(): androidx.compose.foundation.ScrollState {
    return androidx.compose.foundation.rememberScrollState()
}
