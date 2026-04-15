package org.example;

import org.example.controladores.GestorPlataforma;
import org.example.modelos.plan.Planes;
import org.example.modelos.usuario.Usuario;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {
    Usuario usuario = new Usuario("Marco","Villamediano","villamedia69@gmail.com");
    GestorPlataforma gestorPlataforma = new GestorPlataforma();
    @Test
    void verVelocidadPlan() {
        gestorPlataforma.registrarUsuario("Marco","Villamediano","villamedia69@gmail.com");
        ArrayList<String> catalogo = new ArrayList<>();
        Planes.PlanBasic basic = new Planes.PlanBasic("Basic","50 Mbps", 1, catalogo);
        usuario.setPlan(basic);
        assertNotNull(usuario.verVelocidadPlan());
    }

    @Test
    void verPlan() {
        GestorPlataforma gestorPlataforma = new GestorPlataforma();
        gestorPlataforma.registrarUsuario("Marco","Villamediano","villamedia69@gmail.com");

    }
}