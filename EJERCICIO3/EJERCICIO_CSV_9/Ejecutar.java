package EJERCICIO_CSV_9;

import java.util.Scanner;
public class Ejecutar {
    static void main() {
        String origen = "C:\\Users\\1DAW\\IdeaProjects\\CSV_EJERCICIOS\\src\\EJERCICIO_CSV_9\\datos.csv";
        String destino = "C:\\Users\\1DAW\\IdeaProjects\\CSV_EJERCICIOS\\src\\EJERCICIO_CSV_9\\Destino.csv";
        Leer.OrdenarPorPrimerCampo(origen, destino);
        System.out.println("Archivo ordenado.csv creado correctamente");
    }
}