package ni.edu.uam.practicatestenandroid.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import ni.edu.uam.practicatestenandroid.enums.EstadosTarea
import ni.edu.uam.practicatestenandroid.models.Tarea
import ni.edu.uam.practicatestenandroid.services.ServicioTarea

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaTareasScreen(
    servicioTarea: ServicioTarea,
    onAgregarTarea: () -> Unit,
    onEditarTarea: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    // Estado local para alternar el ordenamiento alfabético
    var ordenarAlfabeticamente by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis Tareas - UAM", color = Color.White) },
                actions = {
                    IconButton(onClick = { ordenarAlfabeticamente = !ordenarAlfabeticamente }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Sort,
                            contentDescription = "Ordenar Alfabéticamente",
                            tint = if (ordenarAlfabeticamente) MaterialTheme.colorScheme.secondary else Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAgregarTarea,
                containerColor = MaterialTheme.colorScheme.secondary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Tarea")
            }
        }
    ) { innerPadding ->
        val todasLasTareas = if (ordenarAlfabeticamente) {
            servicioTarea.ordenarAlfabeticamente()
        } else {
            servicioTarea.tareas
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Sección de Progreso (Porcentaje)
            if (servicioTarea.tareas.isNotEmpty()) {
                val porcentaje = servicioTarea.porcentajeCompletadas()
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Progreso de Tareas",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "${porcentaje.toInt()}%",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { porcentaje / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                }
            }

            if (todasLasTareas.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No hay tareas registradas",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Gray
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    // Si está ordenado alfabéticamente, mostramos una sola lista
                    if (ordenarAlfabeticamente) {
                        item {
                            Text(
                                text = "ORDEN ALFABÉTICO",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        }
                        items(todasLasTareas, key = { it.id }) { tarea ->
                            TareaItem(
                                tarea = tarea,
                                onDelete = { servicioTarea.eliminarTarea(tarea.id) },
                                onEdit = { onEditarTarea(tarea.id) },
                                onToggleComplete = { servicioTarea.completarTarea(tarea.id) }
                            )
                        }
                    } else {
                        // Si no está ordenado, mantenemos la separación por estado
                        val pendientes = todasLasTareas.filter { it.estado == EstadosTarea.PENDIENTE }
                        if (pendientes.isNotEmpty()) {
                            item {
                                Text(
                                    text = "PENDIENTES (${pendientes.size})",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(vertical = 8.dp)
                                )
                            }
                            items(pendientes, key = { it.id }) { tarea ->
                                TareaItem(
                                    tarea = tarea,
                                    onDelete = { servicioTarea.eliminarTarea(tarea.id) },
                                    onEdit = { onEditarTarea(tarea.id) },
                                    onToggleComplete = { servicioTarea.completarTarea(tarea.id) }
                                )
                            }
                        }

                        val completadas = todasLasTareas.filter { it.estado == EstadosTarea.COMPLETADA }
                        if (completadas.isNotEmpty()) {
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = "COMPLETADAS (${completadas.size})",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color.Gray,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(vertical = 8.dp)
                                )
                            }
                            items(completadas, key = { it.id }) { tarea ->
                                TareaItem(
                                    tarea = tarea,
                                    onDelete = { servicioTarea.eliminarTarea(tarea.id) },
                                    onEdit = { onEditarTarea(tarea.id) },
                                    onToggleComplete = { servicioTarea.completarTarea(tarea.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TareaItem(
    tarea: Tarea,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onToggleComplete: () -> Unit
) {
    val esCompletada = tarea.estado == EstadosTarea.COMPLETADA

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (esCompletada)
                Color(0xFFF1F1F1).copy(alpha = 0.8f) else MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (esCompletada) 0.dp else 2.dp),
        border = if (esCompletada) null else BoxHelper.getBorder()
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onToggleComplete) {
                Icon(
                    imageVector = if (esCompletada) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                    contentDescription = if (esCompletada) "Marcar como pendiente" else "Marcar como completada",
                    tint = if (esCompletada) Color(0xFF006837) else Color.Gray
                )
            }

            Column(modifier = Modifier.weight(1f).padding(horizontal = 8.dp)) {
                Text(
                    text = tarea.titulo,
                    style = MaterialTheme.typography.titleMedium,
                    textDecoration = if (esCompletada) TextDecoration.LineThrough else null,
                    color = if (esCompletada) Color.Gray else Color.Unspecified
                )
                if (tarea.descripcion.isNotBlank()) {
                    Text(
                        text = tarea.descripcion,
                        style = MaterialTheme.typography.bodySmall,
                        color = if (esCompletada) Color.LightGray else Color.DarkGray,
                        maxLines = 2
                    )
                }
            }

            Row {
                if (!esCompletada) {
                    IconButton(onClick = onEdit) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Editar",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Eliminar",
                        tint = Color.Red.copy(alpha = 0.6f),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

object BoxHelper {
    @Composable
    fun getBorder() = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.3f))
}
