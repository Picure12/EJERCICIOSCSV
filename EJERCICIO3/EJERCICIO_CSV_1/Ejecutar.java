package EJERCICIO_CSV_1;

import java.util.Scanner;

public class Ejecutar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ruta = "C:\\Users\\1DAW\\IdeaProjects\\CSV_EJERCICIOS\\src\\EJERCICIO_CSV_1\\datos.csv";
        System.out.println("Introduce tu nombre, edad y ciudad");
        String datos = sc.nextLine();
        Escritura.escritura(ruta,datos);
    }
}
