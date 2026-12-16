package es.dam.pmdm.bloquec

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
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
 *  BLOQUE C · TRADUCCIÓN                                       (1 punto)
 *  C.1 · De dos Activities con Intents a Navigation Compose
 * ════════════════════════════════════════════════════════════════════
 *
 *  En Antiguo.kt tienes la cartelera de un cine hecha con DOS Activities
 *  (tema 2.2). Escribe AppCine(): la MISMA app en UNA sola pantalla
 *  Compose con Navigation (tema 3.1). Usa la lista CARTELERA de Antiguo.kt.
 *
 *  Equivalencias que tienes que hacer:
 *
 *    Versión antigua                              →  Tu versión
 *    ───────────────────────────────────────────     ──────────────────────
 *    1. ListaPeliculasActivity                    →  destino "cartelera"
 *    2. Intent(…, FichaPeliculaActivity::class)   →  ¿?
 *       + putExtra(EXTRA_ID, p.id) + startActivity
 *       FichaPeliculaActivity + getIntExtra(…, 0) →  destino con argumento ¿?
 *    3. finish()                                  →  ¿?
 *
 *  Condiciones:
 *  - El id viaja en la RUTA, con su tipo Int declarado.
 *  - Si llega un id que no existe, la ficha dice "No existe la película N"
 *    (igual que la versión antigua). La app no se cierra.
 *  - "Volver" y el botón Atrás del sistema vuelven a la cartelera.
 *
 *  Además, explica en dos o tres líneas:
 *  - En la versión antigua el id viaja como extra dentro de un Intent.
 *    ¿Por dónde viaja en la tuya?
 *  - ¿Por qué se pasa el id y no el objeto Pelicula entero?
 *  - En la versión antigua, ¿qué hay que declarar en el AndroidManifest
 *    para cada pantalla? ¿Y en la tuya?
 * ════════════════════════════════════════════════════════════════════
 */

@Composable
fun AppCine() {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = "cartelera") {
        composable("cartelera") {
            Column(Modifier.padding(16.dp)) {
                Text("Cartelera", style = MaterialTheme.typography.headlineSmall)
                for (p in CARTELERA) {
                    Button(
                        onClick = { nav.navigate("pelicula/${p.id}") },
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text(p.titulo) }
                }
            }
        }
        composable(
            route = "pelicula/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType }),
        ) { entrada ->
            val id = entrada.arguments?.getInt("id") ?: 0
            val pelicula = CARTELERA.firstOrNull { it.id == id }
            Column(Modifier.padding(16.dp)) {
                Text(pelicula?.titulo ?: "No existe la película $id", style = MaterialTheme.typography.headlineSmall)
                Text("Sala ${pelicula?.sala ?: "-"}")
                Button(onClick = { nav.popBackStack() }) { Text("Volver") }
            }
        }
    }
}

/*
 * ────────────────────────────────────────────────────────────────────
 *  ✍  EXPLICACIÓN
 * ────────────────────────────────────────────────────────────────────
 *  En mi versión el id viaja en la ruta, por ejemplo al pulsar Coco se navega a "pelicula/2", y
 *   la otra pantalla lo recoge de los arguments con getInt("id").
 *
 *  Se pasa el id y no la película entera porque la ruta es un texto y solo se le pueden poner
 *   cosas simples, como un número. Además con el id ya se puede buscar la película en CARTELERA,
 *   así no hay que tener los datos repetidos.
 *
 *  En la versión antigua hay que declarar una activity en el AndroidManifest por cada pantalla,
 *   en este caso ListaPeliculasActivity y FichaPeliculaActivity. En la mía no hay que declarar
 *   las pantallas porque son destinos del NavHost, solo hace falta la MainActivity.
 *
 * ────────────────────────────────────────────────────────────────────
 */
