package org.example.modelos.plan;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PlanesTest {

    @Test
    void getCatalogoBasic() {
        ArrayList<String> catalogoBasic = new ArrayList<>(List.of("Spiderman 2", "Terraria"));
        Planes.PlanBasic plan = new Planes.PlanBasic("Basic", "50 Mbps", 1, catalogoBasic);
        assertEquals("50 Mbps",plan.verVelocidadPlan());
        assertNotEquals("150 Mbps", plan.verVelocidadPlan());
    }
    @Test
    void getCatalogoAdvanced() {
        ArrayList<String> catalogoAdvanced = new ArrayList<>(List.of("Spiderman 2", "Terraria"));
        Planes.PlanAdvanced plan = new Planes.PlanAdvanced("Advanced", "150 Mbps", 2, catalogoAdvanced);
        assertEquals("150 Mbps",plan.verVelocidadPlan());
        assertNotEquals("500 Mbps", plan.verVelocidadPlan());

    }

    @Test
    void getCatalogoPremium() {
        ArrayList<String> catalogoPremium = new ArrayList<>(List.of("Spiderman 2", "Terraria"));
        Planes.PlanPremium plan = new Planes.PlanPremium("Basic", "500 Mbps", 4, catalogoPremium);
        assertEquals("500 Mbps",plan.verVelocidadPlan());
        assertNotEquals("150 Mbps", plan.verVelocidadPlan());

    }
}