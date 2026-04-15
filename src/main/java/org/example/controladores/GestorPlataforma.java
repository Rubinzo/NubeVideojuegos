package org.example.controladores;

import org.example.modelos.plan.Planes;
import org.example.modelos.usuario.Usuario;
import org.example.modelos.videojuego.Videojuego;

import java.util.ArrayList;

public class GestorPlataforma {

    ArrayList<Usuario> usuarios = new ArrayList<>();
    ArrayList<Videojuego> videojuegos = new ArrayList<>();

    public ArrayList<Videojuego> getVideojuegos() {
        return videojuegos;
    }

    public void setVideojuegos(ArrayList<Videojuego> videojuegos) {
        this.videojuegos = videojuegos;
    }

    public boolean registrarUsuario(String nombre, String appellido, String email){
        Usuario usuario = new Usuario(nombre, appellido, email);
        usuarios.add(usuario);
        return true;
    }

    public boolean buscarUsuario(String email){
        for(Usuario usuario : usuarios){
            if(usuario.getEmail().equals(email)){
                return true;
            }
        }
        return false;
    }

    public ArrayList<Usuario> listarUsuarios(){
        return usuarios;
    }

    public boolean buscarVideojuegos(String nombre){
        for(Videojuego videojuego : videojuegos){
            if (videojuego.getNombre().equals(nombre)){
                return true;
            }
        }
        return false;
    }

    public boolean registrarPlan(String nombre, String velocidad, int partidasSimultaneas, ArrayList<String> catalogoBasic){
        if(nombre.equals("Basic")){
            Planes.PlanBasic planBasic = new Planes.PlanBasic(nombre,velocidad,partidasSimultaneas,catalogoBasic);
            return true;
        }else {
            return false;
        }
    }

}
