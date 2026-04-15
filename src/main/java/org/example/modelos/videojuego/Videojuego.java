package org.example.modelos.videojuego;

public class Videojuego {
    private String nombre;
    private Generos generos;
    private String velocidadMin;
    private Boolean estado;

    public Videojuego(String nombre, Generos generos, String velocidadMin) {
        this.nombre = nombre;
        this.generos = generos;
        this.velocidadMin = velocidadMin;
        this.estado = false;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Generos getGeneros() {
        return generos;
    }

    public void setGeneros(Generos generos) {
        this.generos = generos;
    }

    public String getVelocidadMin() {
        return velocidadMin;
    }

    public void setVelocidadMin(String velocidadMin) {
        this.velocidadMin = velocidadMin;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
}
