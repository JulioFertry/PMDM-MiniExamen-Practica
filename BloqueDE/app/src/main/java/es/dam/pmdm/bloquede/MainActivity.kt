package es.dam.pmdm.bloquede

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme

// La única Activity de la app: monta tu AppFestival(). No hace falta tocar este fichero.
// El intent-filter del deep link va en el AndroidManifest, en esta Activity.

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { MaterialTheme { AppFestival() } }
    }
}
