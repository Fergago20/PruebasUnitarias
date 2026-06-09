package ni.edu.uam.practicatestenandroid.services

import ni.edu.uam.practicatestenandroid.enums.EstadosTarea
import ni.edu.uam.practicatestenandroid.models.Tarea
import ni.edu.uam.practicatestenandroid.repos.InterfazTarea

class ServicioTarea : InterfazTarea {
    private var id: Long = 0
    var tareas = mutableListOf<Tarea>()
    override fun crearTarea(titulo: String, descripcion: String) {
        tareas.add(Tarea(id, titulo, descripcion, EstadosTarea.PENDIENTE))
        id = id + 1
    }

    override fun actualizarTarea(id: Long, titulo: String, descripcion: String) {
        val tarea = tareas.find { it.id == id }
        tarea?.let {
            it.titulo = titulo
            it.descripcion = descripcion
        }
    }

    override fun eliminarTarea(id: Long) {
        tareas.removeIf { it.id == id }
    }

    override fun obtenerTodasLasTareas(): List<Tarea> {
        return tareas
    }
}