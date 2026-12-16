package es.dam.pmdm.bloquede

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppFestival() {
    val nav = rememberNavController()

    Scaffold(topBar = { TopAppBar(title = { Text("Festival DAM") }) }) { padding ->
        NavHost(
            navController = nav,
            startDestination = "cartel",
            modifier = Modifier.padding(padding),
        ) {
            composable("cartel") {
                LazyColumn(Modifier.fillMaxSize()) {
                    items(CONCIERTOS, key = { it.id }) { concierto ->
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .clickable { nav.navigate("concierto/${concierto.id}") }
                                .padding(16.dp)
                        ) {
                            Text("${concierto.hora} · ${concierto.artista}", style = MaterialTheme.typography.titleMedium)
                            Text(concierto.escenario)
                        }
                    }
                }
            }
            composable(
                route = "concierto/{id}",
                arguments = listOf(navArgument("id") { type = NavType.IntType }),
                deepLinks = listOf(navDeepLink { uriPattern = "festival://concierto/{id}" }),
            ) { entrada ->
                val id = entrada.arguments?.getInt("id") ?: 0
                FichaConcierto(
                    id = id,
                    onVolver = { nav.popBackStack() },
                    modifier = Modifier.padding(16.dp),
                )
            }
        }
    }
}
