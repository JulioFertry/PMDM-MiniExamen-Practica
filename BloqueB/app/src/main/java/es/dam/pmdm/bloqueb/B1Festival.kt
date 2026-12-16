package es.dam.pmdm.bloqueb

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE B · DEPURACIÓN                 (1,5 puntos + 0,1 extra)
 *  El cartel de un festival
 * ════════════════════════════════════════════════════════════════════
 *
 *  Esta app enseña el cartel de un festival con Navigation Compose. Así
 *  tiene que funcionar:
 *
 *  - Arranca en "CARTEL", con un botón por concierto y un botón
 *    "Concierto sorpresa" que va al concierto con id 99 (no existe).
 *  - Al pulsar un concierto se abre SU ficha: el artista y su escenario.
 *    La ruta lleva el id del concierto: concierto/1, concierto/2…
 *  - Si el concierto no existe, la ficha dice
 *    "No existe ningún concierto con id N". La app NUNCA se cierra.
 *  - "Volver al cartel" vuelve a la pantalla CARTEL.
 *
 *  El código tiene 4 ERRORES. Todos compilan, pero la app no hace lo que
 *  dice el enunciado. Por cada error: INDICA LA LÍNEA, EXPLICA QUÉ FALLA
 *  y ESCRIBE LA LÍNEA CORREGIDA.
 *  Cada error vale 0,4: si encuentras los 4 sumas 1,6.
 *
 *  Pista para probar: si la app se cierra, mira el Logcat (nivel Error).
 * ════════════════════════════════════════════════════════════════════
 */

data class Concierto(val id: Int, val artista: String, val escenario: String)

val cartel = listOf(
    Concierto(1, "Los Rayos", "Principal"),
    Concierto(2, "Marea Alta", "Playa"),
    Concierto(3, "DJ Pulpo", "Carpa"),
)

@Composable
fun AppFestival() {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = "cartel") {
        composable("cartel") {
            Column(Modifier.padding(16.dp)) {
                Text("CARTEL", style = MaterialTheme.typography.headlineSmall)
                for (c in cartel) {
                    Button(onClick = { nav.navigate("concierto/{id}") }) { Text(c.artista) }
                }
                Button(onClick = { nav.navigate("concierto/99") }) { Text("Concierto sorpresa") }
            }
        }
        composable(
            route = "concierto/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType }),
        ) { entrada ->
            val id = entrada.arguments?.getInt("idConcierto") ?: 0
            val concierto = cartel.first { it.id == id }
            Column(Modifier.padding(16.dp)) {
                Text(concierto.artista, style = MaterialTheme.typography.headlineSmall)
                Text("Escenario: ${concierto.escenario}")
                Button(onClick = { nav.popBackStack("cartel", inclusive = true) }) { Text("Volver al cartel") }
            }
        }
    }
}

/*
 * ────────────────────────────────────────────────────────────────────
 *  ✍  TUS RESPUESTAS
 * ────────────────────────────────────────────────────────────────────
 *  Nº | Línea | Qué falla                     | Línea corregida
 *  ───┼───────┼───────────────────────────────┼─────────────────────────
 *  1  |       |                               |
 *  2  |       |                               |
 *  3  |       |                               |
 *  4  |       |                               |
 * ────────────────────────────────────────────────────────────────────
 */
