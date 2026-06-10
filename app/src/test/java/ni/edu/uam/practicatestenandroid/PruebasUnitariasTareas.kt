package ni.edu.uam.practicatestenandroid


import ni.edu.uam.practicatestenandroid.enums.EstadosTarea
import ni.edu.uam.practicatestenandroid.services.ServicioTarea
import org.junit.Test

class PruebasUnitariasTareas {

    @Test
    fun testAgregarTarea() {
        val servicioTarea = ServicioTarea()
        servicioTarea.crearTarea("Comprar leche", "Comprar leche en el supermercado")
        assert(servicioTarea.obtenerTodasLasTareas().size == 1)
    }

    @Test
    fun testEliminarTarea(){
        val servicioTarea = ServicioTarea()
        servicioTarea.crearTarea("Comprar leche", "Comprar leche en el supermercado")
        servicioTarea.eliminarTarea(1   )
        print(servicioTarea.obtenerTodasLasTareas())
        assert(servicioTarea.obtenerTodasLasTareas().isEmpty())
    }

    @Test
    fun completarTarea(){
        val servicioTarea = ServicioTarea()
        servicioTarea.crearTarea("Comprar leche", "Comprar leche en el supermercado")
        servicioTarea.completarTarea(1)
        assert(servicioTarea.obtenerTodasLasTareas()[0].estado == EstadosTarea.COMPLETADA)
    }

    @Test
    fun contarTareasPendientes(){
        val servicioTarea = ServicioTarea()
        servicioTarea.crearTarea("Comprar leche", "Comprar leche en el supermercado")
        servicioTarea.crearTarea("Comprar pan", "Comprar pan en el supermercado")
        servicioTarea.completarTarea(1)
        val tareasPendientes = servicioTarea.obtenerTodasLasTareas().filter { it.estado == EstadosTarea.PENDIENTE }
        assert(tareasPendientes.size == 1)
    }

    @Test
    fun listaVacia(){
        val servicioTarea = ServicioTarea()
        assert(servicioTarea.obtenerTodasLasTareas().isEmpty())
    }
}