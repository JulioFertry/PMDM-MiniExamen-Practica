package es.dam.pmdm.bloquede

/*
 * ════════════════════════════════════════════════════════════════════
 *  BLOQUE F · JUSTIFICA TU CÓDIGO            (0,5 puntos · 0,25 cada una)
 * ════════════════════════════════════════════════════════════════════
 *
 *  Responde en 3 o 4 líneas cada una, refiriéndote a TU PROPIO CÓDIGO de
 *  las partes D y E.
 *
 *  F.1. Tu ruta lleva el id del concierto y no el objeto Concierto entero.
 *       ¿Por qué? Si alguien abre festival://concierto/99, ¿qué partes de
 *       tu código evitan que la app se cierre?
 *
 *  F.2. Tu deep link necesita dos declaraciones. ¿Cuáles son? ¿Quién lee
 *       cada una (Android o Navigation)? ¿Qué pasa si falta cada una?
 * ════════════════════════════════════════════════════════════════════
 */

/*
 * ────────────────────────────────────────────────────────────────────
 *  ✍  TUS RESPUESTAS
 * ────────────────────────────────────────────────────────────────────
 *  F.1. La ruta es un texto, por lo que solo puede llevar cosas simples como un número, no un
 *   objeto Concierto entero. Con el id me basta, porque la ficha ya busca el concierto en
 *   CONCIERTOS, y de esta forma también se puede abrir desde un enlace.
 *
 *   Con el id 99 la app no se cierra porque en FichaConcierto uso firstOrNull, que devuelve null
 *   si no lo encuentra en vez de lanzar una excepción. Después entra en el if (concierto == null)
 *   y muestra "No existe ningún concierto con id 99" con el botón Volver. También tengo
 *   getInt("id") ?: 0, por si no llegan los arguments.
 *
 *  F.2. Las 2 declaraciones son el intent-filter del AndroidManifest y el navDeepLink del NavHost.
 *
 *   El intent-filter lo lee Android para saber que mi app puede abrir los enlaces
 *   festival://concierto. Si falta, Android no encuentra ninguna app para ese enlace, por lo que
 *   da error en la terminal y la app no se abre.
 *
 *   El navDeepLink lo lee Navigation para saber a qué pantalla ir y coger el id del enlace. Si
 *   falta, la app se abre pero se queda en el cartel, porque no sabe que ese enlace es de la ficha.
 *
 * ────────────────────────────────────────────────────────────────────
 */
