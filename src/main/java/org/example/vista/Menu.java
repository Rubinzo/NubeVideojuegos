package org.example.vista;

import org.example.controladores.GestorPlataforma;
import org.example.controladores.GestorVideojuegos;

public class Menu {

    public void menuPrincipal(int i, String email, String nombre, String apellido, String nombreVideojuego) {
        GestorPlataforma gestorPlataforma = new GestorPlataforma();
        GestorVideojuegos gestorVideojuegos = new GestorVideojuegos();
        switch (i) {
            case 1:
                gestorPlataforma.registrarUsuario(nombre, apellido, email);
                break;
            case 2:
                gestorPlataforma.buscarUsuario(email);
                break;
            case 3:
                gestorPlataforma.listarUsuarios();
                break;
            case 4:
                gestorPlataforma.buscarVideojuegos(nombreVideojuego);
                break;

        }
    }

}
