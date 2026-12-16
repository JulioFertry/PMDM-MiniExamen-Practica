package es.dam.pmdm.bloquede

/*
 * ════════════════════════════════════════════════════════════════════
 *  DATOS DE LA APP · YA ESTÁN HECHOS, NO LOS MODIFIQUES
 * ════════════════════════════════════════════════════════════════════
 *
 *  Vas a programar la app de un FESTIVAL DE MÚSICA: un cartel con los
 *  conciertos y la ficha de cada uno, que se puede abrir también desde
 *  fuera de la app con un enlace festival://concierto/{id}.
 */

/** Un concierto. La web es opcional: hay conciertos que no tienen. */
data class Concierto(
    val id: Int,
    val artista: String,
    val escenario: String,
    val hora: String,
    val web: String?,
)

/** El cartel del festival. Los ids van del 1 al 4. */
val CONCIERTOS = listOf(
    Concierto(1, "Los Rayos", "Principal", "20:00", "https://example.com/losrayos"),
    Concierto(2, "Marea Alta", "Playa", "21:30", null),
    Concierto(3, "DJ Pulpo", "Carpa", "23:00", "https://example.com/djpulpo"),
    Concierto(4, "Coro Gaditano", "Principal", "18:30", null),
)
