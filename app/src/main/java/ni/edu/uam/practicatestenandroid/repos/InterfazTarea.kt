package ni.edu.uam.practicatestenandroid.repos

import ni.edu.uam.practicatestenandroid.models.Tarea

interface InterfazTarea {
    fun crearTarea(titulo: String, descripcion: String)
    fun actualizarTarea(id: Long, titulo: String, descripcion: String)
    fun eliminarTarea(id: Long)
    fun obtenerTodasLasTareas(): List<Tarea>

}