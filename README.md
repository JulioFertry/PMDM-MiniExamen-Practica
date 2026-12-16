# PMDM · 2.º DAM · Mini examen práctico

Una práctica con **los mismos bloques que el examen práctico**, pero de **la mitad de tamaño** (unos 90 minutos) y con los conceptos de **PMDM** que has trabajado en las prácticas:

- **U2.2** · ciclo de vida, rotación y Bundle, intents explícitos e implícitos, intent-filter
- **U2.3** · `Scaffold`, `LazyColumn` con `key`
- **U3.1** · Navigation Compose: rutas con argumento, la pila, nulabilidad y deep links

## Bloques

| Bloque | Qué hay que hacer | Puntos | Tiempo orientativo | Proyecto |
|---|---|---|---|---|
| A | Lectura de código: 3 preguntas (rotación, intents y pila de navegación) | 1,5 | 15 min | `BloqueA/` |
| B | Depuración: 4 errores en una app con Navigation | 1,5 (+0,1 extra) | 15 min | `BloqueB/` |
| C | Traducción: de dos Activities con Intents a Navigation Compose | 1 | 10 min | `BloqueC/` |
| D | 2 componentes: acciones con intents implícitos y la ficha de un concierto | 3,2 | 25 min | `BloqueDE/` |
| E | La app del festival: `Scaffold`, `LazyColumn`, ruta con argumento y deep link | 2,3 | 20 min | `BloqueDE/` |
| F | Justifica tu código: 2 preguntas | 0,5 | 5 min | `BloqueDE/` |

**Total: 10 puntos.**

## Cómo abrirlo

Este repositorio tiene **4 proyectos de Android Studio**, uno por carpeta. Se abren por separado:

1. Clona el repositorio:

   ```bash
   git clone https://github.com/IsmaelAndroid/PMDM-MiniExamen-Practica.git
   ```

2. En Android Studio: **File → Open** y elige **la carpeta del bloque** (por ejemplo, `BloqueA`), no la de todo el repositorio.

Los enunciados están dentro del código, en `app/src/main/java/es/dam/pmdm/<bloque>/`:

| Proyecto | Ficheros |
|---|---|
| `BloqueA` | `A1Rotacion.kt`, `A2Intents.kt`, `A3Pila.kt` (y el `AndroidManifest.xml`) |
| `BloqueB` | `B1Festival.kt` |
| `BloqueC` | `C1Traduccion.kt` (enunciado) y `Antiguo.kt` (la versión que hay que traducir) |
| `BloqueDE` | `Datos.kt` (ya hecho), `D1AccionesConcierto.kt`, `D2FichaConcierto.kt`, `E1AppFestival.kt`, `F_Justifica.kt` y el `AndroidManifest.xml` |

## Cómo trabajar

- **Bloques A y B:** primero responde **sin ejecutar nada**, como en el examen. Después ejecuta para comprobarlo.
  - En la A.1, abre **Logcat** y filtra por `tag:A1`. Para girar el emulador, activa *Auto-rotate* y usa los botones de rotación.
  - En el B, si la app se cierra, el motivo está en el Logcat (nivel *Error*).
- **Bloques C, D y E:** escribe el código donde pone `✍`. La app del E usa los componentes del D, así que haz el D primero.
- **Deep link (E):** pruébalo con la app cerrada, desde la pestaña **Terminal** de Android Studio:

  ```bash
  adb shell am start -a android.intent.action.VIEW -d festival://concierto/3
  ```

- Si algo sale en rojo por un import, pon el cursor encima y pulsa **Alt + Intro**.

## Requisitos

- Android Studio con el SDK 37
- Gradle 9.6 (va incluido en el wrapper de cada proyecto)
- `minSdk` 24
