package servicio;

import modelo.Jugador;
import modelo.Partida;
import modelo.Videojuego;
import repositorio.Repositorio;

import java.util.*;
import java.util.stream.Collectors;


public class TorneoService {


    private final Map<String, Jugador> jugadores = new LinkedHashMap<>();


    private final Set<Videojuego> catalogo = new LinkedHashSet<>();


    private final Repositorio<Partida> repoPartidas = new Repositorio<>();

    public void registrarJugador(String alias, String nombre, String pais) {
        String clave = alias.toLowerCase();
        if (jugadores.containsKey(clave))
            throw new IllegalStateException("Ya existe un jugador con alias: " + alias);
        jugadores.put(clave, new Jugador(clave, nombre, pais));
        System.out.println(" Jugador '" + alias + "' registrado.");
    }


    public Optional<Jugador> buscarJugador(String alias) {
        return Optional.ofNullable(jugadores.get(alias.toLowerCase()));
    }

    public void actualizarNombreJugador(String alias, String nuevoNombre) {
        buscarJugador(alias)
            .orElseThrow(() -> new NoSuchElementException("Jugador no encontrado: " + alias))
            .setNombre(nuevoNombre);
        System.out.println(" Nombre actualizado.");
    }

    public void eliminarJugador(String alias) {
        String clave = alias.toLowerCase();
        if (jugadores.remove(clave) == null)
            throw new NoSuchElementException("Jugador no encontrado: " + alias);
        repoPartidas.eliminar(p -> p.getJugador().getAlias().equals(clave));
        System.out.println(" Jugador '" + alias + "' y sus partidas eliminados.");
    }

    public void listarJugadores() {
        if (jugadores.isEmpty()) { System.out.println("  (Sin jugadores)"); return; }
        jugadores.values().forEach(j ->
            System.out.printf("  · %-15s %-20s %s%n",
                j.getAlias(), j.getNombre(), j.getPais()));
    }


    public void agregarVideojuego(String titulo, String genero, int ptsMax) {
        Videojuego vj = new Videojuego(titulo, genero, ptsMax);
        if (!catalogo.add(vj))
            throw new IllegalStateException("El juego '" + titulo + "' ya está en el catálogo.");
        System.out.println(" Videojuego '" + titulo + "' añadido.");
    }


    public Optional<Videojuego> buscarVideojuego(String titulo) {
        return catalogo.stream()
                .filter(v -> v.getTitulo().equalsIgnoreCase(titulo))
                .findFirst();
    }

    public void listarVideojuegos() {
        if (catalogo.isEmpty()) { System.out.println("  (Sin videojuegos)"); return; }
        catalogo.forEach(v ->
            System.out.printf("  · %-25s %-15s (max %d pts)%n",
                v.getTitulo(), v.getGenero(), v.getPuntuacionMaxima()));
    }


    public void registrarPartida(String alias, String tituloJuego, int puntuacion) {
        Jugador jugador = buscarJugador(alias)
            .orElseThrow(() -> new NoSuchElementException("Jugador no encontrado: " + alias));
        Videojuego vj = buscarVideojuego(tituloJuego)
            .orElseThrow(() -> new NoSuchElementException("Juego no encontrado: " + tituloJuego));
        repoPartidas.agregar(new Partida(jugador, vj, puntuacion));
        System.out.println(" Partida registrada.");
    }

    public void listarPartidas() {
        List<Partida> todas = repoPartidas.obtenerTodos();
        if (todas.isEmpty()) { System.out.println("  (Sin partidas)"); return; }
        todas.forEach(p -> System.out.printf(
            "  [%d] %-15s %-25s %6d pts  %s%n",
            p.getId(), p.getJugador().getAlias(),
            p.getVideojuego().getTitulo(),
            p.getPuntuacion(), p.getFecha()));
    }


    public void mostrarPartidasDeJugador(String alias) {
        String clave = alias.toLowerCase();
        List<Partida> resultado = repoPartidas.obtenerTodos().stream()
                .filter(p -> p.getJugador().getAlias().equals(clave))
                .toList();

        if (resultado.isEmpty()) {
            System.out.println("  El jugador '" + alias + "' no tiene partidas.");
            return;
        }
        System.out.println("  Partidas de " + alias + ":");
        resultado.forEach(p -> System.out.printf(
            "    %-25s %6d pts  %s%n",
            p.getVideojuego().getTitulo(), p.getPuntuacion(), p.getFecha()));
    }


    public void mostrarAliasEnMayusculas() {
        List<String> alias = repoPartidas.obtenerTodos().stream()
                .map(p -> p.getJugador().getAlias().toUpperCase())
                .distinct()
                .sorted()
                .toList();

        if (alias.isEmpty()) { System.out.println("  (Sin partidas registradas)"); return; }
        System.out.println("  Jugadores con partidas: " + alias);
    }


    public void mostrarEstadisticasGlobales() {
        List<Partida> todas = repoPartidas.obtenerTodos();

        long totalPartidas = todas.stream().count();

        OptionalDouble media = todas.stream().mapToInt(Partida::getPuntuacion).average();

        int totalPuntos = todas.stream().mapToInt(Partida::getPuntuacion).sum();

        System.out.printf("  Total de partidas : %d%n", totalPartidas);
        System.out.printf("  Puntuación total  : %d pts%n", totalPuntos);
        System.out.printf("  Media por partida : %.2f pts%n", media.orElse(0.0));
    }


    public void mostrarRanking() {
        List<Partida> todas = repoPartidas.obtenerTodos();
        if (todas.isEmpty()) { System.out.println("  (Sin partidas)"); return; }

        Map<String, Integer> puntosPorJugador = todas.stream()
                .collect(Collectors.groupingBy(
                        p -> p.getJugador().getAlias(),
                        Collectors.summingInt(Partida::getPuntuacion)
                ));

        System.out.println(" RANKING ");
        int[] posicion = {1};
        puntosPorJugador.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue()
                        .reversed())
                .forEach(e -> System.out.printf(
                    "  %2d. %-15s %6d pts%n",
                    posicion[0]++, e.getKey(), e.getValue()));
    }


    public void mostrarEstadisticasPorJuego() {
        List<Partida> todas = repoPartidas.obtenerTodos();
        if (todas.isEmpty()) { System.out.println("  (Sin partidas)"); return; }

        Map<String, Double> mediaPorJuego = todas.stream()
                .collect(Collectors.groupingBy(
                        p -> p.getVideojuego().getTitulo(),
                        Collectors.averagingInt(Partida::getPuntuacion)
                ));

        System.out.println("  Media de puntuación por videojuego:");
        mediaPorJuego.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(e -> System.out.printf("    %-25s %.2f pts%n",
                        e.getKey(), e.getValue()));
    }


    public void cargarDatosDemo() {
        registrarJugador("xXdragon99", "Carlos López",  "España");
        registrarJugador("starfire",   "Ana Martínez",  "México");
        registrarJugador("neo2025",    "Luca Bianchi",  "Italia");
        registrarJugador("pixel_kai",  "Kaito Tanaka",  "Japón");

        agregarVideojuego("Street Fighter VI", "Lucha",      100_000);
        agregarVideojuego("Tetris Effect",     "Puzzle",      999_999);
        agregarVideojuego("Rocket League",     "Deportes",    10_000);
        agregarVideojuego("Hades II",          "Acción-RPG",  50_000);

        registrarPartida("xXdragon99", "Street Fighter VI",  87_400);
        registrarPartida("xXdragon99", "Street Fighter VI",  91_200);
        registrarPartida("starfire",   "Tetris Effect",     750_000);
        registrarPartida("starfire",   "Street Fighter VI",  65_300);
        registrarPartida("neo2025",    "Rocket League",       8_750);
        registrarPartida("neo2025",    "Hades II",           42_000);
        registrarPartida("pixel_kai",  "Tetris Effect",     880_000);
        registrarPartida("pixel_kai",  "Rocket League",       9_900);
        registrarPartida("xXdragon99", "Hades II",           48_500);

        System.out.println(" Datos de demo cargados.");
    }
}
