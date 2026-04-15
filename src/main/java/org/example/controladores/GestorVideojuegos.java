package org.example.controladores;

import org.example.modelos.videojuego.Generos;
import org.example.modelos.videojuego.Videojuego;

import java.util.ArrayList;

public class GestorVideojuegos {
    private ArrayList<Videojuego> juegosActivos = new ArrayList<>();
    private GestorPlataforma gestorPlataforma = new GestorPlataforma();

    public ArrayList<Videojuego> getJuegosActivos() {
        return juegosActivos;
    }

    public void setJuegosActivos(ArrayList<Videojuego> juegosActivos) {
        this.juegosActivos = juegosActivos;
    }

    public boolean iniciarPartida(String nombre){
        for (Videojuego videojuego : gestorPlataforma.getVideojuegos()) {
            boolean existe = false;
            if (videojuego.getNombre().equals(nombre)) {
                existe = true;
                if (existe) {
                    if(!juegosActivos.isEmpty() && juegosActivos.contains(videojuego)){
                        return false;
                    }
                    juegosActivos.add(videojuego);
                    return true;
                }
            } else {
                return false;
            }
        }
        return false;
    }

    public boolean finalizarPartida(String nombre){
        for (Videojuego videojuego : gestorPlataforma.getVideojuegos()) {
            boolean existe = false;
            if (videojuego.getNombre().equals(nombre)) {
                existe = true;
                if (existe){
                    for (Videojuego videojuego1 : juegosActivos) {
                        if(videojuego == videojuego1){
                            juegosActivos.remove(videojuego);
                            return true;
                        }
                    }
                    return false;
                }
            } else {
                return false;
            }
        }


        return false;
    }

    public boolean añadirVideojuego(String nombre, Generos genero, String velocidadMin){
        try {
            Videojuego videojuego = new Videojuego(nombre, genero, velocidadMin);
            gestorPlataforma.videojuegos.add(videojuego);
        }catch (Exception e){
            return false;
        }
        return true;
    }
}
