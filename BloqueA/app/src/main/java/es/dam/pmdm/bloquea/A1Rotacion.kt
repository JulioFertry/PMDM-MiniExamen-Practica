package es.dam.pmdm.bloquea

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE A · LECTURA DE CÓDIGO                    (1,5 puntos en total)
 *  A.1 · La lista de la compra: ciclo de vida y rotación          (0,5)
 * ════════════════════════════════════════════════════════════════════
 *
 *  Indica QUÉ SE MUESTRA o QUÉ OCURRE y EXPLICA POR QUÉ.
 *  No basta con dar el resultado.
 *
 *  a) Abres esta pantalla. ¿Qué se ve y qué líneas escribe el Logcat
 *     (filtro: tag:A1)?
 *
 *  b) Escribes "Pan" y pulsas "Añadir". Después escribes "Huevos", pero
 *     NO pulsas "Añadir". ¿Qué se ve?
 *
 *  c) Ahora giras el móvil. Escribe, en orden, las líneas que aparecen en
 *     el Logcat. ¿Qué se ve después del giro? Explica qué ha sobrevivido,
 *     qué se ha perdido y por qué.
 *
 *  d) ¿Dónde guarda Android el texto del campo mientras la Activity se
 *     destruye y se vuelve a crear? ¿Guardarías ahí una lista de 5.000
 *     productos? ¿Por qué?
 * ════════════════════════════════════════════════════════════════════
 */

class A1RotacionActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("A1", "onCreate · savedInstanceState = ${if (savedInstanceState == null) "null" else "con datos"}")
        setContent { MaterialTheme { ListaCompra() } }
    }

    override fun onStart() { super.onStart(); Log.d("A1", "onStart") }
    override fun onResume() { super.onResume(); Log.d("A1", "onResume") }
    override fun onPause() { super.onPause(); Log.d("A1", "onPause") }
    override fun onStop() { super.onStop(); Log.d("A1", "onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d("A1", "onDestroy") }
}

@Composable
fun ListaCompra() {
    var texto by rememberSaveable { mutableStateOf("") }
    val productos = remember { mutableStateListOf("Leche") }
    var anadidos by remember { mutableIntStateOf(0) }

    Column(Modifier.safeDrawingPadding().padding(16.dp)) {
        TextField(value = texto, onValueChange = { texto = it }, label = { Text("Producto") })
        Button(
            onClick = {
                productos.add(texto)
                anadidos++
                texto = ""
            },
            enabled = texto.isNotBlank(),
        ) { Text("Añadir") }
        Text("Productos: ${productos.size} · añadidos en esta sesión: $anadidos")
        productos.forEach { Text("• $it") }
    }
}

/*
 * ────────────────────────────────────────────────────────────────────
 *  ✍  TUS RESPUESTAS
 * ────────────────────────────────────────────────────────────────────
 *  a)
 *
 *  b)
 *
 *  c) Logcat:
 *     Se ve:
 *     Por qué:
 *
 *  d)
 *
 * ────────────────────────────────────────────────────────────────────
 */
