package app;
import model.Persona;
import model.GuiaTuristico;
import model.Direccion;

public class Main {

    public static void main(String[] args) {

        Direccion d1 = new Direccion(
                "Av. Costanera 123",
                "Llanquihue",
                "Los Lagos"
        );

        Direccion d2 = new Direccion(
                "Calle Los Alerces 456",
                "Puerto Varas",
                "Los Lagos"
        );

        Persona cliente = new Persona(
                "12.345.678-9",
                "Ignacio Riquelme",
                "987654321",
                d1
        );

        GuiaTuristico guia1 = new GuiaTuristico(
                "11.111.111-1",
                "María Soto",
                "912345678",
                d2,
                "Tours culturales"
        );

        GuiaTuristico guia2 = new GuiaTuristico(
                "22.222.222-2",
                "Pedro González",
                "923456789",
                d1,
                "Rutas gastronómicas"
        );

        System.out.println("=== CLIENTE ===");
        System.out.println(cliente);

        System.out.println("\n=== GUÍA 1 ===");
        System.out.println(guia1);

        System.out.println("\n=== GUÍA 2 ===");
        System.out.println(guia2);
    }

}
