package EJERCICIO_CSV_3;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Escribir {
    public static void escribir(String path, String datos) {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(path, true))){
            bw.write(datos);
            bw.newLine();
        }catch (IOException e){
            System.err.println(e.getMessage());
        }
    }
}
