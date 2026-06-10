package ni.edu.uam.practicatestenandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController
import ni.edu.uam.practicatestenandroid.services.ServicioTarea
import ni.edu.uam.practicatestenandroid.ui.navigation.SetupNavGraph
import ni.edu.uam.practicatestenandroid.ui.theme.PracticaTestEnAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
           val servicioTarea = ServicioTarea()
        
        enableEdgeToEdge()
        setContent {
            PracticaTestEnAndroidTheme {
                val navController = rememberNavController()
                SetupNavGraph(
                    navController = navController,
                    servicioTarea = servicioTarea
                )
            }
        }
    }
}
