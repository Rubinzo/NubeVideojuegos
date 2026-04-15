package org.example.modelos.plan;

import java.util.ArrayList;
import java.util.List;

public class Planes {

    public static class PlanBasic extends Plan {
        private ArrayList<String> catalogoBasic = new ArrayList<>(List.of("Spiderman 2", "Terraria"));


        public PlanBasic(String nombre, String velocidad, int partidasSimultaneas,ArrayList<String> catalogoBasic) {
            super("Basic", "50 Mbps", 1, catalogoBasic);
            this.nombre = nombre;
            this.velocidad = velocidad;
            this.partidasSimultaneas = partidasSimultaneas;
            this.planCatalogo = planCatalogo;
        }

    }

    public static class PlanAdvanced extends Plan {
        private ArrayList<String> catalogoBasic = new ArrayList<>(List.of("Spiderman 2", "Terraria"));


        public PlanAdvanced(String nombre, String velocidad, int partidasSimultaneas,ArrayList<String> catalogoBasic) {
            super("Advanced", "150 Mbps", 2, catalogoBasic);
            this.catalogoBasic = catalogoBasic;
        }
    }

    public static class PlanPremium extends Plan {
        private ArrayList<String> catalogoBasic = new ArrayList<>(List.of("Spiderman 2", "Terraria"));


        public PlanPremium(String nombre, String velocidad, int partidasSimultaneas,ArrayList<String> catalogoBasic) {
            super(nombre, velocidad, partidasSimultaneas, catalogoBasic);
            this.catalogoBasic = catalogoBasic;
        }
    }
}
