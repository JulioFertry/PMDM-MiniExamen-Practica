package es.dam.pmdm.bloquea

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE A · LECTURA DE CÓDIGO
 *  A.3 · La tienda: la pila de navegación                          (0,5)
 * ════════════════════════════════════════════════════════════════════
 *
 *  Indica QUÉ SE MUESTRA o QUÉ OCURRE y EXPLICA POR QUÉ.
 *  No basta con dar el resultado.
 *
 *  Arriba se pinta la pila con las rutas de sus pantallas (sin el grafo).
 *
 *  a) El usuario pulsa, en este orden: "Ver producto 1", "Siguiente",
 *     "Siguiente" y "Al carrito". ¿Qué pantalla se ve y qué dice "Pila:"?
 *     ¿Por qué en la pila sale "producto/{id}" y no "producto/3"?
 *
 *  b) Ahora pulsa DOS veces el botón Atrás del sistema. ¿Qué pantalla se
 *     ve después de cada pulsación?
 *
 *  c) Desde ahí pulsa "Al carrito" y después "Pagar". ¿Qué dice ahora
 *     "Pila:"? Si a continuación pulsa Atrás, ¿a qué pantalla vuelve?
 *     ¿Qué hace popUpTo("portada")?
 * ════════════════════════════════════════════════════════════════════
 */

@Composable
fun TiendaPila() {
    val nav = rememberNavController()
    val pila by nav.currentBackStack.collectAsState()

    Column(Modifier.padding(16.dp)) {
        Text("Pila: " + pila.mapNotNull { it.destination.route }.joinToString(" > "))

        NavHost(navController = nav, startDestination = "portada", modifier = Modifier.weight(1f)) {
            composable("portada") {
                Column {
                    Text("PORTADA", style = MaterialTheme.typography.headlineSmall)
                    Button(onClick = { nav.navigate("producto/1") }) { Text("Ver producto 1") }
                }
            }
            composable(
                route = "producto/{id}",
                arguments = listOf(navArgument("id") { type = NavType.IntType }),
            ) { entrada ->
                val id = entrada.arguments?.getInt("id") ?: 0
                Column {
                    Text("PRODUCTO $id", style = MaterialTheme.typography.headlineSmall)
                    Button(onClick = { nav.navigate("producto/${id + 1}") }) { Text("Siguiente") }
                    Button(onClick = { nav.navigate("carrito") }) { Text("Al carrito") }
                }
            }
            composable("carrito") {
                Column {
                    Text("CARRITO", style = MaterialTheme.typography.headlineSmall)
                    Button(onClick = { nav.navigate("gracias") { popUpTo("portada") } }) { Text("Pagar") }
                }
            }
            composable("gracias") {
                Text("¡GRACIAS POR TU COMPRA!", style = MaterialTheme.typography.headlineSmall)
            }
        }
    }
}

/*
 * ────────────────────────────────────────────────────────────────────
 *  ✍  TUS RESPUESTAS
 * ────────────────────────────────────────────────────────────────────
 *  a) Pantalla:
 *     Pila:
 *     Por qué {id}:
 *
 *  b) 1.er Atrás:
 *     2.º Atrás:
 *
 *  c) Pila:
 *     Atrás:
 *     popUpTo:
 *
 * ────────────────────────────────────────────────────────────────────
 */
