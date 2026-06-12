package ui;

import data.GestorDatos;
import model.Tour;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        GestorDatos gestor = new GestorDatos();

        // Ruta del archivo
        String ruta = "src/resources/tours.txt";

        ArrayList<Tour> tours = gestor.leerTours(ruta);

        // 1. Mostrar todos
        System.out.println("=== TODOS LOS TOURS ===");
        for (Tour t : tours) {
            System.out.println(t);
        }

        // 2. Filtrar (precio > 1000)
        System.out.println("\n=== TOURS CON PRECIO MAYOR A 1000 ===");
        for (Tour t : tours) {
            if (t.getPrecio() > 1000) {
                System.out.println(t);
            }
        }
    }
}