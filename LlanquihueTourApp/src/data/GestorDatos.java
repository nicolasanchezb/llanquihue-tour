package data;

import model.Tour;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class GestorDatos {

    public ArrayList<Tour> leerTours(String ruta) {
        ArrayList<Tour> lista = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(ruta));
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");

                String nombre = partes[0];
                String tipo = partes[1];
                int precio = Integer.parseInt(partes[2]);

                Tour tour = new Tour(nombre, tipo, precio);
                lista.add(tour);
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }

        return lista;
    }
}