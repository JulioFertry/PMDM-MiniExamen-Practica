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
                    Button(onClick = { nav.navigate("concierto/${c.id}") }) { Text(c.artista) }
                }
                Button(onClick = { nav.navigate("concierto/99") }) { Text("Concierto sorpresa") }
            }
        }
        composable(
            route = "concierto/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType }),
        ) { entrada ->
            val id = entrada.arguments?.getInt("id") ?: 0
            val concierto = cartel.firstOrNull { it.id == id }
            Column(Modifier.padding(16.dp)) {
                Text(concierto?.artista ?: "No existe ningún concierto con id $id", style = MaterialTheme.typography.headlineSmall)
                if (concierto != null) Text("Escenario: ${concierto.escenario}")
                Button(onClick = { nav.popBackStack("cartel", inclusive = false) }) { Text("Volver al cartel") }
            }
        }
    }
}

/*
 * ────────────────────────────────────────────────────────────────────
 *  ✍  TUS RESPUESTAS
 * ────────────────────────────────────────────────────────────────────
 *  1. Línea 60
 *     Qué falla: Navega a "concierto/{id}" tal cual, con las llaves, en vez de poner el id del
 *      concierto. Como {id} no es un Int, no encuentra ninguna pantalla con esa ruta y la app se
 *      cierra al pulsar cualquier concierto.
 *     Línea corregida:
 *      Button(onClick = { nav.navigate("concierto/${c.id}") }) { Text(c.artista) }
 *
 *  2. Línea 69
 *     Qué falla: Busca el argumento como "idConcierto", pero en la ruta y en el navArgument se
 *      llama "id". Al no encontrarlo siempre da 0, y no hay ningún concierto con id 0.
 *     Línea corregida:
 *      val id = entrada.arguments?.getInt("id") ?: 0
 *
 *  3. Línea 70
 *     Qué falla: first lanza una excepción (NoSuchElementException) si no encuentra ningún
 *      concierto, por lo que con el 99 la app se cierra. Con firstOrNull devuelve null y la app
 *      no se cierra.
 *     Línea corregida:
 *      val concierto = cartel.firstOrNull { it.id == id }
 *     Como ahora concierto puede ser null, también hay que cambiar las líneas 72 y 73 para que
 *      muestre "No existe ningún concierto con id N" cuando no lo encuentra.
 *
 *  4. Línea 74
 *     Qué falla: Con inclusive = true también se quita el cartel de la pila, se queda vacía y la
 *      pantalla se ve en blanco.
 *     Línea corregida:
 *      Button(onClick = { nav.popBackStack("cartel", inclusive = false) }) { Text("Volver al cartel") }
 * ────────────────────────────────────────────────────────────────────
 */
