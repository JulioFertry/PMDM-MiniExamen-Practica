package es.dam.pmdm.bloquede

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE D · COMPONENTES PROPIOS                       (3,2 puntos)
 *  D.1 · AccionesConcierto: intents implícitos                   (1,6)
 * ════════════════════════════════════════════════════════════════════
 *
 *  Crea un componente con los botones de acción de UN concierto:
 *
 *     [ 🌐 Web ]  [ 📤 Compartir ]
 *
 *  Cabecera:
 *
 *     @Composable
 *     fun AccionesConcierto(concierto: Concierto, modifier: Modifier = Modifier)
 *
 *  a) El botón "Compartir" ya tiene escrito el intent, pero le faltan
 *     palabras. Completa cada hueco (______) y úsalo en tu componente:
 *
 *     val intent = Intent(Intent.______).apply {
 *         type = "______"
 *         putExtra(Intent.______, "Voy a ver a ${concierto.artista} a las ${concierto.hora}")
 *     }
 *     contexto.startActivity(Intent.______(intent, "Compartir con…"))
 *
 *  b) Escribe el componente completo:
 *
 *     1. Los botones van en una fila y el `modifier` se aplica a la fila.
 *     2. "🌐 Web" abre la web del concierto en el navegador con un intent
 *        implícito (ACTION_VIEW + la URL). SOLO aparece si el concierto
 *        TIENE web (recuerda que `web` es String?).
 *     3. "📤 Compartir" lanza el intent del apartado a).
 *     4. El contexto para lanzar los intents se obtiene dentro del
 *        componente con LocalContext.current.
 *     5. Si ninguna app sabe atender un intent, la app NO se cierra:
 *        se muestra un Toast "Ninguna app puede abrirlo".
 *
 *  Pista: Uri.parse(texto) convierte un String en Uri.
 * ════════════════════════════════════════════════════════════════════
 */

@Composable
fun AccionesConcierto(concierto: Concierto, modifier: Modifier = Modifier) {
    val contexto = LocalContext.current

    Row(modifier, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        if (concierto.web != null) {
            Button(onClick = {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(concierto.web))
                try {
                    contexto.startActivity(intent)
                } catch (e: ActivityNotFoundException) {
                    Toast.makeText(contexto, "Ninguna app puede abrirlo", Toast.LENGTH_SHORT).show()
                }
            }) { Text("🌐 Web") }
        }
        Button(onClick = {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Voy a ver a ${concierto.artista} a las ${concierto.hora}")
            }
            try {
                contexto.startActivity(Intent.createChooser(intent, "Compartir con…"))
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(contexto, "Ninguna app puede abrirlo", Toast.LENGTH_SHORT).show()
            }
        }) { Text("📤 Compartir") }
    }
}
