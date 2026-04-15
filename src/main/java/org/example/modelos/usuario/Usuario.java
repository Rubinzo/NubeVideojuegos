package org.example.modelos.usuario;

import org.example.modelos.plan.Plan;

public class Usuario {

    private String nombre;
    private String apellido;
    private String email;
    private Plan plan;


    public Usuario(String nombre, String apellido, String email) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Plan getPlan() {
        return plan;
    }

    public void setPlan(Plan plan) {
        this.plan = plan;
    }

    public void asignarPlan(Plan plan){
        setPlan(plan);
    }

    public String verVelocidadPlan(){
        if(getPlan()!=null){
            String velocidad = plan.getVelocidad();
            return velocidad;
        }else return null;
    }

    public void asignarPlan(String velocidad){
        setPlan(plan);
    }
}