package modelo;

import java.util.Objects;


public class Videojuego {

    private final String titulo;
    private String genero;
    private int puntuacionMaxima;

    public Videojuego(String titulo, String genero, int puntuacionMaxima) {
        if (titulo == null || titulo.isBlank())
            throw new IllegalArgumentException("El título no puede estar vacío.");
        if (puntuacionMaxima <= 0)
            throw new IllegalArgumentException("La puntuación máxima debe ser positiva.");
        this.titulo = titulo;
        this.genero = genero != null ? genero : "Sin género";
        this.puntuacionMaxima = puntuacionMaxima;
    }


    public String getTitulo(){
        return titulo;}
    public String getGenero(){
        return genero;}
    public int getPuntuacionMaxima(){
        return puntuacionMaxima;}


    public void setGenero(String genero) {
        this.genero = genero; }
    public void setPuntuacionMaxima(int puntuacionMaxima) {
        this.puntuacionMaxima = puntuacionMaxima; }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Videojuego v)) return false;
        return titulo.equalsIgnoreCase(v.titulo);
    }

    @Override
    public int hashCode() { return Objects.hash(titulo.toLowerCase()); }

    @Override
    public String toString() {
        return String.format("Videojuego[titulo=%s, genero=%s, maxPts=%d]",
                titulo, genero, puntuacionMaxima);
    }
}
