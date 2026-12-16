package es.dam.pmdm.bloquec

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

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
    // ✍ Escribe aquí tu código (borra esta línea de ejemplo)
    Text("Escribe aquí tu versión con Navigation")
}

/*
 * ────────────────────────────────────────────────────────────────────
 *  ✍  EXPLICACIÓN
 * ────────────────────────────────────────────────────────────────────
 *
 *
 *
 * ────────────────────────────────────────────────────────────────────
 */
