package es.dam.pmdm.bloquea

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE A · LECTURA DE CÓDIGO
 *  A.2 · El restaurante: intents                                   (0,5)
 * ════════════════════════════════════════════════════════════════════
 *
 *  Indica QUÉ SE MUESTRA o QUÉ OCURRE y EXPLICA POR QUÉ.
 *  No basta con dar el resultado.
 *
 *  El AndroidManifest declara A2PedidoActivity SIN ningún intent-filter.
 *
 *  a) Para cada botón (1, 2, 3 y 4): ¿el intent es explícito o implícito?
 *     ¿Qué ve el usuario al pulsarlo?
 *
 *  b) El botón 3 no pide ningún permiso. ¿Por qué? ¿Qué cambiaría si
 *     usara Intent.ACTION_CALL?
 *
 *  c) ¿Qué pasaría al pulsar el botón 4 si quitas el try/catch?
 *     ¿Qué habría que añadir, y dónde, para que el botón 4 abras
 *     A2PedidoActivity?
 * ════════════════════════════════════════════════════════════════════
 */

const val EXTRA_PLATO = "plato"

@Composable
fun Restaurante() {
    val contexto = LocalContext.current
    var aviso by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // Botón 1
        Button(onClick = {
            val intent = Intent(contexto, A2PedidoActivity::class.java)
            intent.putExtra(EXTRA_PLATO, "Paella")
            contexto.startActivity(intent)
        }, Modifier.fillMaxWidth()) { Text("1 · Pedir paella") }

        // Botón 2
        Button(onClick = {
            val intent = Intent(contexto, A2PedidoActivity::class.java)
            intent.putExtra("Plato", "Tortilla")
            contexto.startActivity(intent)
        }, Modifier.fillMaxWidth()) { Text("2 · Pedir tortilla") }

        // Botón 3
        Button(onClick = {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:956111222"))
            contexto.startActivity(intent)
        }, Modifier.fillMaxWidth()) { Text("3 · Llamar para reservar") }

        // Botón 4
        Button(onClick = {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("restaurante://carta/postres"))
            try {
                contexto.startActivity(intent)
            } catch (e: ActivityNotFoundException) {
                aviso = "Nadie sabe abrir ${intent.data}"
            }
        }, Modifier.fillMaxWidth()) { Text("4 · Ver la carta de postres") }

        Text(aviso)
    }
}

/** La pantalla que recibe el pedido. */
class A2PedidoActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val plato = intent.getStringExtra(EXTRA_PLATO) ?: "nada"
        setContent {
            MaterialTheme {
                Column(Modifier.safeDrawingPadding().padding(16.dp)) {
                    Text("Has pedido: $plato", style = MaterialTheme.typography.headlineSmall)
                    Button(onClick = { finish() }) { Text("Volver") }
                }
            }
        }
    }
}

/*
 * —─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─
 *  ✍  TUS RESPUESTAS
 * —─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─
 *  a) Botón 1: Explícito - Se abre otra pantalla y se ve "Has pedido: Paella"
 *     Botón 2: Explícito - Se abre otra pantalla y se ve "Has pedido: Nada"
 *     Botón 3: Implícito - Se abre el teléfono con el número 956111222
 *     Botón 4: Implícito - No se abre nada, aparece Nadie sabe abrir restaurante://carta/postres
 *
 *  b) Porque solamente abre el teléfono y coloca el número, pero no llama.
 *
 *  c) Si se quita el try catch se seguiría lanzando la excepción ActivityNotFoundException, por lo
 *      que la app se cerraría.
 *      Para que abra el cuarto botón habría que poner un intent-filter en el Android Manifest.
 *      He añadido el código
 *
 * —─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─—─
 */
