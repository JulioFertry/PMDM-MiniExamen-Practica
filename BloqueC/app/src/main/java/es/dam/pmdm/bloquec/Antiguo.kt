package es.dam.pmdm.bloquec

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE C · VERSIÓN ANTIGUA (ya funciona, NO la modifiques)
 *  La cartelera de un cine hecha con DOS Activities e Intents (tema 2.2)
 * ════════════════════════════════════════════════════════════════════
 *
 *  - ListaPeliculasActivity: un botón por película. Al pulsarlo abre
 *    FichaPeliculaActivity con un Intent EXPLÍCITO que lleva el id como extra.
 *  - FichaPeliculaActivity: lee el id con getIntExtra, busca la película y
 *    la muestra. "Volver" cierra la Activity con finish().
 *
 *  Pruébala desde el menú de la app: "Versión antigua".
 *  El enunciado del ejercicio está en C1Traduccion.kt.
 * ════════════════════════════════════════════════════════════════════
 */

data class Pelicula(val id: Int, val titulo: String, val sala: Int)

val CARTELERA = listOf(
    Pelicula(1, "Dune", 3),
    Pelicula(2, "Coco", 1),
    Pelicula(3, "Up", 2),
)

const val EXTRA_ID = "id"

class ListaPeliculasActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Column(Modifier.safeDrawingPadding().padding(16.dp)) {
                    Text("Cartelera", style = MaterialTheme.typography.headlineSmall)
                    CARTELERA.forEach { p ->
                        Button(
                            onClick = {
                                val intent = Intent(this@ListaPeliculasActivity, FichaPeliculaActivity::class.java)
                                intent.putExtra(EXTRA_ID, p.id)
                                startActivity(intent)
                            },
                            modifier = Modifier.fillMaxWidth(),
                        ) { Text(p.titulo) }
                    }
                }
            }
        }
    }
}

class FichaPeliculaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val id = intent.getIntExtra(EXTRA_ID, 0)
        val pelicula = CARTELERA.firstOrNull { it.id == id }
        setContent {
            MaterialTheme {
                Column(Modifier.safeDrawingPadding().padding(16.dp)) {
                    Text(pelicula?.titulo ?: "No existe la película $id", style = MaterialTheme.typography.headlineSmall)
                    Text("Sala ${pelicula?.sala ?: "-"}")
                    Button(onClick = { finish() }) { Text("Volver") }
                }
            }
        }
    }
}
