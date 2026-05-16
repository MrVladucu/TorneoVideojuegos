package modelo;

import java.util.Objects;


public class Jugador {

    private final String alias;
    private String nombre;
    private String pais;

    public Jugador(String alias, String nombre, String pais) {
        if (alias == null || alias.isBlank())
            throw new IllegalArgumentException("El alias no puede estar vacío.");
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        this.alias = alias.toLowerCase();
        this.nombre = nombre;
        this.pais = pais != null ? pais : "Desconocido";
    }


    public String getAlias(){ return alias;}
    public String getNombre(){ return nombre;}
    public String getPais(){ return pais;}


    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        this.nombre = nombre;
    }

    public void setPais(String pais) { this.pais = pais; }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Jugador j)) return false;
        return alias.equals(j.alias);
    }

    @Override
    public int hashCode() { return Objects.hash(alias); }

    @Override
    public String toString() {
        return String.format("Jugador[alias=%s, nombre=%s, pais=%s]",
                alias, nombre, pais);
    }
}
