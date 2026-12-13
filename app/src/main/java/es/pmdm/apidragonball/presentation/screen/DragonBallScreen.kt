package es.pmdm.apidragonball.presentation.screen

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import es.pmdm.apidragonball.data.model.Character
import es.pmdm.apidragonball.presentation.viewmodel.DragonBallUiState
import es.pmdm.apidragonball.presentation.viewmodel.DragonBallViewModel

private val NaranjaGi = Color(0xFFF7941D)
private val AzulGi = Color(0xFF14315C)
private val FondoImagen = Color(0xFFFFE3B8)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DragonBallScreen(viewModel: DragonBallViewModel) {
    val estado by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dragon Ball", fontWeight = FontWeight.Black) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NaranjaGi,
                    titleContentColor = AzulGi
                )
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentAlignment = Alignment.Center
        ) {
            when (val actual = estado) {
                DragonBallUiState.Cargando -> CircularProgressIndicator(color = NaranjaGi)

                is DragonBallUiState.Error -> Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("No se han podido cargar los personajes. Revisa tu conexión.",
                        textAlign = TextAlign.Center)
                    Text(actual.mensaje, style = MaterialTheme.typography.bodySmall,
                        textAlign = TextAlign.Center)
                    Button(onClick = viewModel::cargarPersonajes) { Text("Reintentar") }
                }

                is DragonBallUiState.Exito -> LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(actual.personajes, key = { it.id }) { TarjetaPersonaje(it) }
                }
            }
        }
    }
}

// Al pulsar la tarjeta se muestra u oculta el detalle
@Composable
private fun TarjetaPersonaje(personaje: Character) {
    var abierta by rememberSaveable { mutableStateOf(false) }

    Card(
        onClick = { abierta = !abierta },
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.animateContentSize().padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = personaje.image,
                    contentDescription = personaje.name,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .size(width = 96.dp, height = 128.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(FondoImagen)
                        .padding(4.dp)
                )
                Spacer(Modifier.width(16.dp))
                Column(Modifier.weight(1f)) {
                    Text(personaje.name, style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold)
                    Text("${personaje.race}, ${personaje.gender}")
                    Spacer(Modifier.height(8.dp))
                    Text("Ki: ${personaje.ki}", fontWeight = FontWeight.SemiBold)
                }
            }
            if (abierta) {
                Spacer(Modifier.height(12.dp))
                Text("Ki máximo: ${personaje.maxKi}", fontWeight = FontWeight.SemiBold)
                Text("Afiliación: ${personaje.affiliation}")
                Spacer(Modifier.height(8.dp))
                Text(personaje.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}