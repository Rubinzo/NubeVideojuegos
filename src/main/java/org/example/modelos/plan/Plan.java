package org.example.modelos.plan;

import java.util.ArrayList;

public abstract class Plan {
    protected String nombre;
    protected String velocidad;
    protected int partidasSimultaneas;
    protected ArrayList<String> planCatalogo = new ArrayList<>();

    public Plan(String nombre, String velocidad, int partidasSimultaneas, ArrayList<String> planCatalogo) {
        this.nombre = nombre;
        this.velocidad = velocidad;
        this.partidasSimultaneas = partidasSimultaneas;
        this.planCatalogo = planCatalogo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(String velocidad) {
        this.velocidad = velocidad;
    }

    public int getPartidasSimultaneas() {
        return partidasSimultaneas;
    }

    public void setPartidasSimultaneas(int partidasSimultaneas) {
        this.partidasSimultaneas = partidasSimultaneas;
    }

    public ArrayList<String> getPlanCatalogo() {
        return planCatalogo;
    }

    public void setPlanCatalogo(ArrayList<String> planCatalogo) {
        this.planCatalogo = planCatalogo;
    }

    public String verPlan(){
        return nombre;
    }

    public String verVelocidadPlan(){
        return velocidad;
    }

    interface plan{
        String verPlan();
        String verVelocidadPlan();
    }

}
