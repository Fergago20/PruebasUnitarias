package ni.edu.uam.practicatestenandroid.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ni.edu.uam.practicatestenandroid.services.ServicioTarea

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgregarTareaScreen(
    servicioTarea: ServicioTarea,
    onBack: () -> Unit,
    tareaId: Long = -1L
) {
    val tareaExistente = remember(tareaId) {
        if (tareaId != -1L) {
            servicioTarea.obtenerTodasLasTareas().find { it.id == tareaId }
        } else null
    }

    var titulo by remember { mutableStateOf(tareaExistente?.titulo ?: "") }
    var descripcion by remember { mutableStateOf(tareaExistente?.descripcion ?: "") }

    val esEdicion = tareaId != -1L

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        if (esEdicion) "Editar Tarea - UAM" else "Nueva Tarea - UAM", 
                        color = Color.White 
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = titulo,
                onValueChange = { titulo = it },
                label = { Text("Título") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Button(
                onClick = {
                    if (titulo.isNotBlank() && descripcion.isNotBlank()) {
                        if (esEdicion) {
                            servicioTarea.actualizarTarea(tareaId, titulo, descripcion)
                        } else {
                            servicioTarea.crearTarea(titulo, descripcion)
                        }
                        onBack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(if (esEdicion) "Actualizar Tarea" else "Guardar Tarea")
            }
        }
    }
}
