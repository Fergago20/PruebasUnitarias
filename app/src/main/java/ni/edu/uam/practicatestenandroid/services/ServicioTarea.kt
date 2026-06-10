package ni.edu.uam.practicatestenandroid.services

import androidx.compose.runtime.mutableStateListOf
import ni.edu.uam.practicatestenandroid.enums.EstadosTarea
import ni.edu.uam.practicatestenandroid.models.Tarea
import ni.edu.uam.practicatestenandroid.repos.InterfazTarea

class ServicioTarea : InterfazTarea {
    private var id: Long = 1
    val tareas = mutableStateListOf<Tarea>()

    override fun crearTarea(titulo: String, descripcion: String) {
        tareas.add(Tarea(id, titulo, descripcion, EstadosTarea.PENDIENTE))
        id++
    }

    override fun actualizarTarea(id: Long, titulo: String, descripcion: String) {
        val index = tareas.indexOfFirst { it.id == id }
        if (index != -1) {
            val tareaActualizada = tareas[index].copy(titulo = titulo, descripcion = descripcion)
            tareas[index] = tareaActualizada
        }
    }

    override fun eliminarTarea(id: Long) {
        tareas.removeIf { it.id == id }
    }

    fun completarTarea(id: Long) {
        val index = tareas.indexOfFirst { it.id == id }
        if (index != -1) {
            val tarea = tareas[index]
            val nuevoEstado = if (tarea.estado == EstadosTarea.COMPLETADA) 
                EstadosTarea.PENDIENTE else EstadosTarea.COMPLETADA
            tareas[index] = tarea.copy(estado = nuevoEstado)
        }
    }

    override fun obtenerTodasLasTareas(): List<Tarea> {
        return tareas
    }

    fun ordenarAlfabeticamente(): List<Tarea> {
        return tareas.sortedBy { it.titulo }
    }

    fun porcentajeCompletadas(): Float {
        if (tareas.isEmpty()) return 0f
        val completadas = tareas.count { it.estado == EstadosTarea.COMPLETADA }
        return (completadas.toFloat() / tareas.size.toFloat()) * 100
    }
}
