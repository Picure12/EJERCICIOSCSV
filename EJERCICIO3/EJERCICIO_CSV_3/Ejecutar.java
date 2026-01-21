package EJERCICIO_CSV_3;

import java.util.Scanner;

public class Ejecutar {
    public static void main(String[] args) {
        String ruta= "C:\\Users\\1DAW\\IdeaProjects\\CSV_EJERCICIOS\\src\\EJERCICIO_CSV_3\\datos.csv";
        String datos= "nombre, edad, ciudad";
        Escribir.escribir(ruta, datos);
        String opcion = null;
        do {
            Scanner sc = new Scanner(System.in);
            System.out.println("Dime el nombre");
            String nombre = sc.nextLine();
            System.out.println("Dime la edad");
            String edad = sc.nextLine();
            System.out.println("Dime la cuidad");
            String cuidad = sc.nextLine();
            System.out.println("Quieres seguir ? S/N ");
            opcion = sc.nextLine();
            opcion = opcion.toLowerCase();
            datos = nombre + "," + edad + "," + cuidad + ",";
            Escribir.escribir(ruta, datos);
        }while (opcion.equals("s"));
    }

}
