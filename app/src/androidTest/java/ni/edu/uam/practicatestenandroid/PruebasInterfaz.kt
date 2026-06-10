package ni.edu.uam.practicatestenandroid


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import ni.edu.uam.practicatestenandroid.services.ServicioTarea
import ni.edu.uam.practicatestenandroid.ui.screens.AgregarTareaScreen
import ni.edu.uam.practicatestenandroid.ui.screens.ListaTareasScreen
import org.junit.Rule
import org.junit.Test

class PruebasInterfaz {
    @get:Rule
    val composeTestRule = createComposeRule()
    @Test
    fun AgregarTarea() {
        composeTestRule.setContent  {
            AgregarTareaScreen(servicioTarea = ServicioTarea(), onBack = {})

        }
        composeTestRule.onNodeWithText("Título").performTextInput("Comprar leche")
        composeTestRule.onNodeWithText("Descripción").performTextInput("Comprar leche en el supermercado")
        composeTestRule.onNodeWithText("Guardar Tarea").performClick()
        composeTestRule.onNodeWithText("Nueva Tarea - UAM").assertExists()

    }

    @Test
    fun BotonAgregarTarea() {
        var pantallaActual by mutableStateOf("lista")
        val servicioTarea = ServicioTarea()

        composeTestRule.setContent {
            if (pantallaActual == "lista") {
                ListaTareasScreen(
                    servicioTarea = servicioTarea,
                    onAgregarTarea = { pantallaActual = "agregar" },
                    onEditarTarea = {}
                )
            } else {
                AgregarTareaScreen(servicioTarea = servicioTarea, onBack = { pantallaActual = "lista" })
            }
        }

        composeTestRule.onNodeWithContentDescription("Agregar Tarea").performClick()
        composeTestRule.onNodeWithText("Nueva Tarea - UAM").assertExists()
    }

    @Test
    fun EliminarTarea(){
        val servicioTarea = ServicioTarea()
        servicioTarea.crearTarea("Comprar leche", "Comprar leche en el supermercado")
        composeTestRule.setContent {
            ListaTareasScreen(servicioTarea, onAgregarTarea = {}, onEditarTarea = {})
        }

        composeTestRule.onNodeWithContentDescription("Eliminar").performClick()
        composeTestRule.onNodeWithText("No hay tareas registradas").assertExists()

    }

    @Test
    fun MostrarPendientes(){
        val servicioTarea = ServicioTarea()
        servicioTarea.crearTarea("Comprar leche", "Comprar leche en el supermercado")
        servicioTarea.crearTarea("Comprar pan", "Comprar pan en el supermercado")
        servicioTarea.completarTarea(1)
        composeTestRule.setContent {
            ListaTareasScreen(servicioTarea, onAgregarTarea = {}, onEditarTarea = {})
        }

        composeTestRule.onNodeWithText("PENDIENTES (1)").assertExists()
    }

    @Test
    fun CampoEntrada(){
        composeTestRule.setContent {
            AgregarTareaScreen(servicioTarea = ServicioTarea(), onBack = {})
        }
        composeTestRule.onNodeWithText("Título").performClick()
        composeTestRule.onNodeWithText("Descripción").performClick()
        composeTestRule.onNodeWithText("Guardar Tarea").performClick()
        composeTestRule.onNodeWithText("Título").assertExists()
        composeTestRule.onNodeWithText("Descripción").assertExists()
    }

}