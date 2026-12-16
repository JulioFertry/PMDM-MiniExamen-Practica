package es.dam.pmdm.bloquea

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

// Menú para ejecutar cada apartado. No hace falta tocar este fichero.

/** Un apartado del menú: o una pantalla Compose, o una Activity que se abre con un Intent explícito. */
class Apartado(val titulo: String, val pantalla: (@Composable () -> Unit)? = null, val actividad: Class<*>? = null)

private val apartados = listOf(
    Apartado("A.1 · La lista de la compra (rotación)", actividad = A1RotacionActivity::class.java),
    Apartado("A.2 · El restaurante (intents)", pantalla = { Restaurante() }),
    Apartado("A.3 · La tienda (pila de navegación)", pantalla = { TiendaPila() }),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { MaterialTheme { Menu() } }
    }
}

@Composable
fun Menu() {
    val contexto = LocalContext.current
    var actual by rememberSaveable { mutableIntStateOf(-1) }
    Surface(Modifier.fillMaxSize()) {
        Column(Modifier.safeDrawingPadding()) {
            if (actual == -1) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("PMDM · Bloque A · Lectura de código", style = MaterialTheme.typography.headlineSmall)
                    apartados.forEachIndexed { i, a ->
                        FilledTonalButton(
                            onClick = {
                                if (a.actividad != null) contexto.startActivity(Intent(contexto, a.actividad))
                                else actual = i
                            },
                            modifier = Modifier.fillMaxWidth(),
                        ) { Text(a.titulo) }
                    }
                }
            } else {
                BackHandler { actual = -1 }
                TextButton(onClick = { actual = -1 }) { Text("← Volver al menú") }
                Column(Modifier.weight(1f)) { apartados[actual].pantalla?.invoke() }
            }
        }
    }
}
