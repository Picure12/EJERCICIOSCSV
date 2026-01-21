package EJERCICIO_CSV_1;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Escritura {
    public static void escritura(String path, String datos) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(path));
            bw.write(datos);
            bw.newLine();
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}