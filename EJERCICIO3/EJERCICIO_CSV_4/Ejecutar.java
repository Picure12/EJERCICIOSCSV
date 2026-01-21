package EJERCICIO_CSV_4;

import java.util.Scanner;

public class Ejecutar {
    public static void main(String[] args) {
        String ruta = "C:\\Users\\1DAW\\IdeaProjects\\CSV_EJERCICIOS\\src\\EJERCICIO_CSV_4\\datos.csv";
        String datos= "apellido, c.postal, móvil";
        Escribir.SobreEscribir(ruta,datos);
        String opcion= null;

        do{
            Scanner sc= new Scanner(System.in);
            System.out.println("Dime tú apellido");
            String apellido= sc.nextLine();
            System.out.println("Dime tú C.postal");
            String postal = sc.nextLine();
            System.out.println("Dime tu móvil");
            String movil = sc.nextLine();
            System.out.println("Quieres seguir ? S/N ");
            opcion = sc.nextLine();
            opcion = opcion.toLowerCase();
            datos = apellido + "," + postal + "," + movil + ",";
            Escribir.SobreEscribir(ruta,datos);
        }while (opcion.equals("s"));
   }
}
