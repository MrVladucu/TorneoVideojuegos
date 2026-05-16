#  Sistema de Torneos de Videojuegos

Mini aplicación Java de consola desarrollada como trabajo evaluable de la UT2.  
Gestiona jugadores, videojuegos y partidas de un torneo, aplicando colecciones, genéricos, `Optional` y `Stream`.

---

## Estructura del proyecto

```
src/main/java/torneo/
├── Main.java
├── modelo/
│   ├── Jugador.java
│   ├── Videojuego.java
│   └── Partida.java
├── repositorio/
│   └── Repositorio.java      ← clase genérica <T>
├── servicio/
│   └── TorneoService.java    ← lógica de negocio + Streams
└── ui/
    └── Menu.java             ← menú de consola
```

---

## Compilar y ejecutar

```bash
# Compilar
find src -name "*.java" | xargs javac -d out

# Ejecutar
java -cp out torneo.Main
```

Requiere **Java 16 o superior** (se usa `.toList()` y pattern matching).

---

## Colecciones utilizadas

| Colección | Dónde | Por qué |
|---|---|---|
| `Map<String, Jugador>` | `TorneoService` | Acceso O(1) por alias |
| `Set<Videojuego>` | `TorneoService` | Impide juegos duplicados |
| `List<Partida>` | `Repositorio<T>` | Preserva orden cronológico |

---

## Contenidos UT2 aplicados

- **Genéricos** → clase `Repositorio<T>` con métodos `agregar`, `eliminar`, `buscarPrimero` y `filtrar`
- **Optional** → `buscarJugador()` y `buscarVideojuego()` devuelven `Optional<T>` en lugar de `null`
- **Stream** → 4 operaciones en `TorneoService`:
  - `filter` — partidas de un jugador concreto
  - `map` — transformar partidas en alias en mayúsculas
  - `count / average / sum` — estadísticas globales
  - `groupingBy + sorted` — ranking por puntuación total

---

## Demo rápida

Al arrancar la aplicación, escoge la opción **0** para cargar datos de ejemplo y poder probar todas las funciones sin introducir datos manualmente.
