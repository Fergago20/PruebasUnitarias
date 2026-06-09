package ni.edu.uam.practicatestenandroid.models

import ni.edu.uam.practicatestenandroid.enums.EstadosTarea

data class Tarea(
    val id: Long,
    var titulo: String,
    var descripcion: String,
    var estado: EstadosTarea
)
