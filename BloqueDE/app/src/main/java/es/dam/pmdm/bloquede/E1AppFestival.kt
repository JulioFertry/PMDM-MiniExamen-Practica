package es.dam.pmdm.bloquede

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE E · LA APP COMPLETA                           (2,3 puntos)
 *  E.1 · AppFestival
 * ════════════════════════════════════════════════════════════════════
 *
 *  Programa la app del festival USANDO TUS COMPONENTES DE LA PARTE D.
 *  MainActivity ya llama a AppFestival(): no hace falta tocarla.
 *
 *  1. Un Scaffold con una barra superior (TopAppBar) con el título
 *     "Festival DAM". Aplica el padding que da el Scaffold.
 *
 *  2. Navigation: un NavHost que empieza en "cartel".
 *
 *  3. Destino "cartel": una LazyColumn con UN elemento por concierto de
 *     CONCIERTOS, usando su id como `key`. Cada elemento muestra
 *     "hora · artista" y debajo el escenario. Al tocarlo se navega a la
 *     ficha de ESE concierto.
 *
 *  4. Destino "concierto/{id}": el id es un Int declarado con navArgument.
 *     Se lee con un valor por defecto y se muestra tu FichaConcierto (D.2).
 *     Su "Volver" desapila la ficha.
 *
 *  5. Deep link: el enlace festival://concierto/{id} abre la app
 *     DIRECTAMENTE en la ficha de ese concierto. Necesita DOS cosas:
 *       - en el grafo: deepLinks = listOf(navDeepLink { uriPattern = "…" })
 *       - en el AndroidManifest (MainActivity): un <intent-filter> con la
 *         action VIEW, las categories DEFAULT y BROWSABLE y un
 *         <data android:scheme="festival" android:host="concierto" />
 *
 *  Para probar el deep link con la app cerrada, en la pestaña Terminal de
 *  Android Studio:
 *
 *     adb shell am start -a android.intent.action.VIEW -d festival://concierto/3
 *
 *  (Si "adb" no se reconoce: %LOCALAPPDATA%\Android\Sdk\platform-tools\adb)
 *  Prueba también con el id 99: la app no se tiene que cerrar.
 * ════════════════════════════════════════════════════════════════════
 */

@Composable
fun AppFestival() {
    // ✍ Escribe aquí tu app (borra esta línea de ejemplo)
    Text("Escribe aquí la app del festival", Modifier.safeDrawingPadding().padding(16.dp))
}
