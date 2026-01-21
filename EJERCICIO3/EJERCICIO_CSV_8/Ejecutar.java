package EJERCICIO_CSV_8;

public class Ejecutar {
    public static void main(String[] args) {

        String origen = "C:\\Users\\1DAW\\IdeaProjects\\CSV_EJERCICIOS\\src\\EJERCICIO_CSV_8\\datos.csv";
        String destino = "C:\\Users\\1DAW\\IdeaProjects\\CSV_EJERCICIOS\\src\\EJERCICIO_CSV_8\\adultos.csv";
        Leer.FiltrarAdultos(origen, destino);
        System.out.println("Archivo adultos.csv generado correctamente");

    }
}