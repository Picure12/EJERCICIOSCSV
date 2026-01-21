package EJERCICIO_CSV_2;

import java.io.*;

public class Leer {
    public static void leer(String ruta){
        try {
            BufferedReader br = new BufferedReader(new FileReader(ruta));
            String linea;
            while ((linea= br.readLine()) != null){
                System.out.println(linea);
            }
        } catch (IOException e){
            System.err.println(e.getMessage());
        }
    }
}
