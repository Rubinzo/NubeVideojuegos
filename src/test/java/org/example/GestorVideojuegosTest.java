package org.example;

import org.example.controladores.GestorVideojuegos;
import org.example.modelos.videojuego.Generos;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GestorVideojuegosTest {

    GestorVideojuegos gestorVideojuegos = new GestorVideojuegos();
    @Test
    void iniciarPartidaNull() {
        assertFalse(gestorVideojuegos.iniciarPartida("Terraria"));
    }

    @Test
    void finalizarPartidaNull() {
        assertFalse(gestorVideojuegos.finalizarPartida("Terraria"));
    }

    @Test
    void añadirVideojuego() {
        assertTrue(gestorVideojuegos.añadirVideojuego("Terraria", Generos.RPG,"130 Mbp"));
    }

    @Test
    void iniciarPartida() {
        assertTrue(gestorVideojuegos.añadirVideojuego("Terraria",Generos.RPG,"130 Mbp"));

        assertTrue(gestorVideojuegos.iniciarPartida("Terraria"));
    }

    @Test
    void finalizarPartida() {
        assertTrue(gestorVideojuegos.añadirVideojuego("Terraria",Generos.RPG,"130 Mbp"));
        assertTrue(gestorVideojuegos.iniciarPartida("Terraria"));

        assertTrue(gestorVideojuegos.finalizarPartida("Terraria"));
    }
}