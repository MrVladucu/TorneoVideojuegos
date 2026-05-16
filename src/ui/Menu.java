package ui;

import servicio.TorneoService;

import java.util.NoSuchElementException;
import java.util.Scanner;


public class Menu {

    private final Scanner scanner = new Scanner(System.in);
    private final TorneoService servicio;

    public Menu(TorneoService servicio) {
        this.servicio = servicio;
    }


    public void iniciar() {
        System.out.println("   SISTEMA DE TORNEOS DE VIDEOJUEGOS  ");

        boolean ejecutando = true;
        while (ejecutando) {
            mostrarMenuPrincipal();
            int opcion = leerEntero("  Opción: ");
            System.out.println();
            try {
                ejecutando = procesarOpcion(opcion);
            } catch (IllegalArgumentException | IllegalStateException |
                     NoSuchElementException e) {
                System.out.println("  Error: " + e.getMessage());
            }
            System.out.println();
        }
        System.out.println("  ¡Hasta la próxima!");
        scanner.close();
    }


    private void mostrarMenuPrincipal() {
        System.out.println("──────────────────────────────────────");
        System.out.println("  JUGADORES");
        System.out.println("   1. Registrar jugador");
        System.out.println("   2. Buscar jugador por alias");
        System.out.println("   3. Actualizar nombre de jugador");
        System.out.println("   4. Eliminar jugador");
        System.out.println("   5. Listar todos los jugadores");
        System.out.println("  VIDEOJUEGOS");
        System.out.println("   6. Añadir videojuego al catálogo");
        System.out.println("   7. Buscar videojuego por título");
        System.out.println("   8. Listar catálogo");
        System.out.println("  PARTIDAS");
        System.out.println("   9. Registrar partida");
        System.out.println("  10. Listar todas las partidas");
        System.out.println("  ESTADÍSTICAS (Stream)");
        System.out.println("  11. Partidas de un jugador  [filter]");
        System.out.println("  12. Alias en mayúsculas     [map]");
        System.out.println("  13. Estadísticas globales   [count / average / sum]");
        System.out.println("  14. Ranking de jugadores    [groupingBy + sorted]");
        System.out.println("  15. Estadísticas por juego  [groupingBy + averagingInt]");
        System.out.println("  DEMO");
        System.out.println("   0. Cargar datos de demo");
        System.out.println("  99. Salir");
        System.out.println("──────────────────────────────────────");
    }


    private boolean procesarOpcion(int opcion) {
        switch (opcion) {

            case 1 -> {
                String alias  = leerTexto("  Alias   : ");
                String nombre = leerTexto("  Nombre  : ");
                String pais   = leerTexto("  País    : ");
                servicio.registrarJugador(alias, nombre, pais);
            }
            case 2 -> {
                String alias = leerTexto("  Alias: ");
                servicio.buscarJugador(alias).ifPresentOrElse(
                    j -> System.out.printf("  Encontrado → %s (%s)%n",
                            j.getNombre(), j.getPais()),
                    () -> System.out.println("  Jugador no encontrado.")
                );
            }
            case 3 -> {
                String alias  = leerTexto("  Alias        : ");
                String nombre = leerTexto("  Nuevo nombre : ");
                servicio.actualizarNombreJugador(alias, nombre);
            }
            case 4 -> {
                String alias = leerTexto("  Alias del jugador a eliminar: ");
                System.out.print("  ¿Confirmar eliminación? (s/n): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("s"))
                    servicio.eliminarJugador(alias);
                else
                    System.out.println("  Operación cancelada.");
            }
            case 5 -> servicio.listarJugadores();

            case 6 -> {
                String titulo  = leerTexto("  Título              : ");
                String genero  = leerTexto("  Género              : ");
                int    ptsMax  = leerEntero("  Puntuación máxima  : ");
                servicio.agregarVideojuego(titulo, genero, ptsMax);
            }
            case 7 -> {
                String titulo = leerTexto("  Título: ");
                servicio.buscarVideojuego(titulo).ifPresentOrElse(
                    v -> System.out.printf("  Encontrado → %s | %s | max %d pts%n",
                            v.getTitulo(), v.getGenero(), v.getPuntuacionMaxima()),
                    () -> System.out.println("  Videojuego no encontrado.")
                );
            }
            case 8  -> servicio.listarVideojuegos();

            case 9 -> {
                String alias      = leerTexto("  Alias del jugador : ");
                String titulo     = leerTexto("  Título del juego  : ");
                int    puntuacion = leerEntero("  Puntuación        : ");
                servicio.registrarPartida(alias, titulo, puntuacion);
            }
            case 10 -> servicio.listarPartidas();

            case 11 -> {
                String alias = leerTexto("  Alias del jugador: ");
                servicio.mostrarPartidasDeJugador(alias);
            }
            case 12 -> servicio.mostrarAliasEnMayusculas();
            case 13 -> servicio.mostrarEstadisticasGlobales();
            case 14 -> servicio.mostrarRanking();
            case 15 -> servicio.mostrarEstadisticasPorJuego();

            case 0  -> servicio.cargarDatosDemo();

            case 99 -> { return false; }

            default -> System.out.println("  Opción no válida.");
        }
        return true;
    }


    private String leerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println(" Introduce un número entero válido.");
            }
        }
    }
}
