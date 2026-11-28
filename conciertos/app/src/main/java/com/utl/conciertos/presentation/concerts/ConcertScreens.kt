@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.utl.conciertos.presentation.concerts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.utl.conciertos.domain.model.Concierto
import com.utl.conciertos.domain.model.ConciertoInput
import com.utl.conciertos.presentation.common.AppTextField
import com.utl.conciertos.presentation.common.ConcertBottomBar
import com.utl.conciertos.presentation.common.ErrorContent
import com.utl.conciertos.presentation.common.LoadingContent
import com.utl.conciertos.presentation.common.UiState
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Locale

private val mexicoLocale = Locale.Builder().setLanguage("es").setRegion("MX").build()

private fun formatDate(date: String): String = try {
    val source = SimpleDateFormat("yyyy-MM-dd", mexicoLocale).apply { isLenient = false }
    val target = SimpleDateFormat("dd 'de' MMMM 'de' yyyy", mexicoLocale)
    val parsedDate = source.parse(date) ?: return date
    target.format(parsedDate)
} catch (_: Exception) {
    date
}

private fun formatPrice(price: Double): String =
    NumberFormat.getCurrencyInstance(mexicoLocale).format(price)

@Composable
fun ConcertListScreen(
    userName: String,
    onBack: () -> Unit,
    onHome: () -> Unit,
    onProfile: () -> Unit,
    onDetail: (String) -> Unit,
    onCreate: () -> Unit,
    viewModel: ConcertListViewModel = viewModel()
) {
    var city by remember { mutableStateOf("") }
    var artist by remember { mutableStateOf("") }
    var maxPrice by remember { mutableStateOf("") }
    var filterError by remember { mutableStateOf<String?>(null) }
    val state = viewModel.state

    LaunchedEffect(Unit) { viewModel.cargar() }

    Scaffold(
        bottomBar = {
            ConcertBottomBar(
                selected = "concerts",
                onHome = onHome,
                onConcerts = {},
                onCreate = onCreate,
                onProfile = onProfile
            )
        },
        topBar = {
            TopAppBar(
                title = { Text("Conciertos") },
                navigationIcon = { OutlinedButton(onClick = onBack) { Text("Atrás") } }
            )
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
            AppTextField(city, { city = it }, "Ciudad", placeholder = "CDMX")
            AppTextField(artist, { artist = it }, "Artista", placeholder = "Metallica")
            AppTextField(
                maxPrice, { maxPrice = it }, "Precio máximo", placeholder = "2000",
                keyboardType = KeyboardType.Number
            )
            Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    val parsedPrice = maxPrice.toDoubleOrNull()
                    if (maxPrice.isNotBlank() && parsedPrice == null) {
                        filterError = "El precio máximo debe ser numérico"
                    } else {
                        filterError = null
                        viewModel.cargar(city.trim().ifBlank { null }, artist.trim().ifBlank { null }, parsedPrice)
                    }
                }) { Text("Buscar") }
                OutlinedButton(onClick = onCreate) { Text("Nuevo") }
            }
            HorizontalDivider()
            if (filterError != null) {
                Text(filterError!!, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 8.dp))
            }

            when (state) {
                UiState.Idle, UiState.Loading -> LoadingContent()
                is UiState.Error -> ErrorContent(state.message) { viewModel.cargar() }
                is UiState.Success -> {
                    if (state.data.isEmpty()) {
                        Text("No hay conciertos que coincidan con tu búsqueda.", Modifier.padding(20.dp))
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize().padding(top = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(state.data, key = { it.id }) { concert ->
                                ConcertCard(concert) { onDetail(concert.id) }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ConcertCard(concert: Concierto, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(concert.nombre, style = MaterialTheme.typography.titleLarge)
            Text(concert.artista, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Text("${formatDate(concert.fecha)} · ${concert.ciudad}")
            Text("${concert.lugar} · ${formatPrice(concert.precio)}")
            Text("${concert.boletosDisponibles} boletos disponibles", style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
fun ConcertDetailScreen(
    id: String,
    onBack: () -> Unit,
    onEdit: (String) -> Unit,
    onDeleted: () -> Unit,
    viewModel: ConcertDetailViewModel = viewModel()
) {
    val state = viewModel.state
    val deleteState = viewModel.deleteState
    LaunchedEffect(id) { viewModel.cargar(id) }
    LaunchedEffect(deleteState) {
        if (deleteState is UiState.Success) onDeleted()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle") },
                navigationIcon = { OutlinedButton(onClick = onBack) { Text("Atrás") } }
            )
        }
    ) { padding ->
        when (state) {
            UiState.Idle, UiState.Loading -> LoadingContent()
            is UiState.Error -> ErrorContent(state.message) { viewModel.cargar(id, recargar = true) }
            is UiState.Success -> {
                val concert = state.data
                Column(
                    Modifier.fillMaxSize().padding(padding).padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(concert.nombre, style = MaterialTheme.typography.headlineMedium)
                    Text(concert.artista, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                    DetailLine("Fecha", formatDate(concert.fecha))
                    DetailLine("Lugar", concert.lugar)
                    DetailLine("Ciudad", concert.ciudad)
                    DetailLine("Precio", formatPrice(concert.precio))
                    DetailLine("Boletos disponibles", concert.boletosDisponibles.toString())
                    Button(onClick = { onEdit(concert.id) }, modifier = Modifier.fillMaxWidth()) {
                        Text("Editar concierto")
                    }
                    OutlinedButton(
                        onClick = { viewModel.eliminar(concert.id) },
                        enabled = deleteState !is UiState.Loading,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (deleteState is UiState.Loading) "Eliminando..." else "Eliminar concierto")
                    }
                    if (deleteState is UiState.Error) {
                        Text(
                            deleteState.message,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailLine(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun ConcertFormScreen(
    id: String?,
    onBack: () -> Unit,
    onSaved: () -> Unit,
    formViewModel: ConcertFormViewModel = viewModel(),
    detailViewModel: ConcertDetailViewModel = viewModel()
) {
    var name by remember { mutableStateOf("") }
    var artist by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var place by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var tickets by remember { mutableStateOf("") }
    var loaded by remember { mutableStateOf(false) }
    val detailState = detailViewModel.state
    val formState = formViewModel.state

    LaunchedEffect(id) {
        if (id != null) detailViewModel.cargar(id)
    }
    LaunchedEffect(detailState) {
        if (!loaded && detailState is UiState.Success) {
            val concert = detailState.data
            name = concert.nombre
            artist = concert.artista
            date = concert.fecha
            place = concert.lugar
            city = concert.ciudad
            price = concert.precio.toString()
            tickets = concert.boletosDisponibles.toString()
            loaded = true
        }
    }
    LaunchedEffect(formState) {
        if (formState is UiState.Success) onSaved()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (id == null) "Nuevo concierto" else "Editar concierto") },
                navigationIcon = { OutlinedButton(onClick = onBack) { Text("Atrás") } }
            )
        }
    ) { padding ->
        LazyColumn(
            Modifier.fillMaxSize().padding(padding).padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item { AppTextField(name, { name = it }, "Nombre del concierto") }
            item { AppTextField(artist, { artist = it }, "Artista") }
            item { AppTextField(date, { date = it }, "Fecha", placeholder = "2026-12-10") }
            item { AppTextField(place, { place = it }, "Lugar") }
            item { AppTextField(city, { city = it }, "Ciudad") }
            item { AppTextField(price, { price = it }, "Precio", keyboardType = KeyboardType.Decimal) }
            item { AppTextField(tickets, { tickets = it }, "Boletos disponibles", keyboardType = KeyboardType.Number) }
            item {
                when (formState) {
                    UiState.Loading -> LoadingContent()
                    is UiState.Error -> ErrorContent(formState.message)
                    else -> Unit
                }
            }
            item {
                Button(
                    onClick = {
                        formViewModel.guardar(
                            ConciertoInput(
                                name, artist, date, place, city,
                                price.toDoubleOrNull() ?: -1.0,
                                tickets.toIntOrNull() ?: -1
                            ), id
                        )
                    },
                    enabled = formState !is UiState.Loading,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp)
                ) { Text(if (id == null) "Registrar concierto" else "Guardar cambios") }
            }
        }
    }
}
