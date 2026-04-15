package org.example;

import org.example.controladores.GestorPlataforma;
import org.example.modelos.usuario.Usuario;
import org.example.modelos.videojuego.Generos;
import org.example.modelos.videojuego.Videojuego;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class GestorPlataformaTest {
    GestorPlataforma gestorPlataforma = new GestorPlataforma();

    @org.junit.jupiter.api.Test
    void registrarUsuario() {
        assertTrue(gestorPlataforma.registrarUsuario("Marco","Villamediano","villamedia69@gmail.com"));
    }

    @org.junit.jupiter.api.Test
    void buscarUsuario() {
        gestorPlataforma.registrarUsuario("Marco","Villamediano","villamedia69@gmail.com");
        assertTrue(gestorPlataforma.buscarUsuario("villamedia69@gmail.com"));
        assertFalse(gestorPlataforma.buscarUsuario("Marco"));
    }

    @org.junit.jupiter.api.Test
    void listarUsuarios() {
        gestorPlataforma.registrarUsuario("Marco","Villamediana","villamedia69@gmail.com");
        gestorPlataforma.registrarUsuario("Marco2","Villamediane","villamedia70@gmail.com");
        gestorPlataforma.registrarUsuario("Marco3","Villamedian@","villamedia71@gmail.com");
        ArrayList<Usuario> lista = gestorPlataforma.listarUsuarios();
        assertTrue(lista.size() == 3);
        assertFalse(lista.size() == 4);
    }

    @org.junit.jupiter.api.Test
    void buscarVideojuegosVacio() {
        assertFalse(gestorPlataforma.buscarVideojuegos("Terraria"));
    }
    @org.junit.jupiter.api.Test
    void buscarVideojuegos() {
        ArrayList<Videojuego> videojuegos = new ArrayList<>();
        Videojuego videojuego = new Videojuego("Terraria", Generos.RPG,"130 Mbp");
        videojuegos.add(videojuego);
        gestorPlataforma.setVideojuegos(videojuegos);
        assertTrue(gestorPlataforma.buscarVideojuegos("Terraria"));
    }

    @org.junit.jupiter.api.Test
    void registrarPlan(){
        ArrayList<String> catalogo = new ArrayList<>();
        catalogo.add("Marco");
        catalogo.add("Terraria");
        catalogo.add("Marco2");
        catalogo.add("Pokemon");
        assertTrue(gestorPlataforma.registrarPlan("Basic","50 Mbps", 1, catalogo)) ;
    }
}