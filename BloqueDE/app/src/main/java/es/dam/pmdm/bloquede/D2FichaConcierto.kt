package es.dam.pmdm.bloquede

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE D · COMPONENTES PROPIOS
 *  D.2 · FichaConcierto: nulabilidad                             (1,6)
 * ════════════════════════════════════════════════════════════════════
 *
 *  Crea la pantalla con la ficha de UN concierto. Recibe solo su id,
 *  porque será el destino de una ruta con argumento (parte E):
 *
 *     @Composable
 *     fun FichaConcierto(id: Int, onVolver: () -> Unit, modifier: Modifier = Modifier)
 *
 *  Cómo funciona:
 *
 *  1. Busca el concierto en CONCIERTOS con ese id. Puede que NO exista
 *     (alguien puede abrir festival://concierto/99): la app NUNCA se cierra.
 *  2. Si NO existe, solo se ve "No existe ningún concierto con id N" y el
 *     botón "Volver".
 *  3. Si existe, se ve, de arriba abajo:
 *       - el artista, con estilo de título (MaterialTheme.typography),
 *       - "Escenario: X · Hora: Y",
 *       - la web, o "Sin web oficial" si no tiene,
 *       - los botones de tu AccionesConcierto (D.1),
 *       - el botón "Volver".
 *  4. "Volver" avisa con onVolver: la ficha NO sabe navegar, lo decide
 *     quien la usa.
 *  5. El `modifier` se aplica al contenedor de fuera.
 *
 *  Pista: firstOrNull, ?. y ?: son tus amigos. El operador !! está prohibido.
 * ════════════════════════════════════════════════════════════════════
 */

@Composable
fun FichaConcierto(id: Int, onVolver: () -> Unit, modifier: Modifier = Modifier) {
    val concierto = CONCIERTOS.firstOrNull { it.id == id }

    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (concierto == null) {
            Text("No existe ningún concierto con id $id")
        } else {
            Text(concierto.artista, style = MaterialTheme.typography.headlineSmall)
            Text("Escenario: ${concierto.escenario} · Hora: ${concierto.hora}")
            Text(concierto.web ?: "Sin web oficial")
            AccionesConcierto(concierto)
        }
        Button(onClick = onVolver) { Text("Volver") }
    }
}
