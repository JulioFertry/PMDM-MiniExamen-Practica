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
 *      onCreate · savedInstanceState = null
 *      onStart
 *      onResume
 *
 *  b)
 *      Productos: 2 · añadidos en esta sesión: 1
 *      Leche
 *      Pan
 *
 *  c) Logcat:
 *      onPause
 *      onStop
 *      onDestroy
 *      onCreate · SavedInstance = con datos
 *      onStart
 *      onResume
 *
 *     Se ve:
 *      Huevos en el campo de introducir texto
 *      El botón Añadir
 *      Productos: 1 · añadidos en esta sesión: 0
 *      Leche
 *
 *     Por qué:
 *      Al girar se repinta la vista, el texto sobrevive porque usa rememberSaveable, Pan y el
 *      contador se pierden porque usan remember en vez de rememberSaveable.
 *
 *  d) El texto del campo se guarda en el Bundle, porque la variable texto tiene un
 *      rememberSaveable. Al girar el móvil la Activity se destruye, pero antes de perderse Android
 *      guarda el Bundle, y cuando se vuelve a crear se lo pasa al onCreate en savedInstanceState,
 *      por eso en el Logcat aparece "con datos" y "Huevos" sigue escrito en el campo.
 *      No guardaría ahí una lista de 5.000 productos, porque el Bundle está pensado para guardar
 *      cosas pequeñas, como el texto de un campo, y tiene un límite de tamaño. Si se pasa de ese
 *      límite la app se cerraría con un error (TransactionTooLargeException). Para una lista tan
 *      grande usaría un ViewModel, que no se pierde al girar el móvil, o una base de datos si
 *      quiero que los productos sigan ahí al cerrar la app.
 *
 * ────────────────────────────────────────────────────────────────────
 */
