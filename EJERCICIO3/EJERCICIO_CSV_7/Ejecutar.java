package EJERCICIO_CSV_7;

public class Ejecutar {
    public static void main(String[] args) {

        String origen = "C:\\Users\\1DAW\\IdeaProjects\\CSV_EJERCICIOS\\src\\EJERCICIO_CSV_7\\datos.csv";
        String destino = "C:\\Users\\1DAW\\IdeaProjects\\CSV_EJERCICIOS\\src\\EJERCICIO_CSV_7\\copiadatos.csv";

        Leer.copiar(origen, destino);
    }
}