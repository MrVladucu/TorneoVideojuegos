package modelo;

import java.time.LocalDate;
import java.util.Objects;


public class Partida {

    private static long CONTADOR = 1;

    private final long id;
    private final Jugador jugador;
    private final Videojuego videojuego;
    private int puntuacion;
    private final LocalDate fecha;

    public Partida(Jugador jugador, Videojuego videojuego, int puntuacion) {
        Objects.requireNonNull(jugador,"El jugador no puede ser nulo.");
        Objects.requireNonNull(videojuego,"El videojuego no puede ser nulo.");
        if (puntuacion < 0)
            throw new IllegalArgumentException("La puntuación no puede ser negativa.");
        if (puntuacion > videojuego.getPuntuacionMaxima())
            throw new IllegalArgumentException(
                "Puntuación (" + puntuacion + ") supera el máximo del juego (" +
                videojuego.getPuntuacionMaxima() + ").");

        this.id = CONTADOR++;
        this.jugador = jugador;
        this.videojuego = videojuego;
        this.puntuacion = puntuacion;
        this.fecha = LocalDate.now();
    }


    public long getId() { return id;}
    public Jugador getJugador() { return jugador;}
    public Videojuego getVideojuego() { return videojuego;}
    public int getPuntuacion() { return puntuacion;}
    public LocalDate getFecha() { return fecha;}

    public void setPuntuacion(int puntuacion) {
        if (puntuacion < 0 || puntuacion > videojuego.getPuntuacionMaxima())
            throw new IllegalArgumentException("Puntuación fuera de rango.");
        this.puntuacion = puntuacion;
    }

    @Override
    public String toString() {
        return String.format("Partida[id=%d, jugador=%s, juego=%s, pts=%d, fecha=%s]",
                id, jugador.getAlias(), videojuego.getTitulo(), puntuacion, fecha);
    }
}
