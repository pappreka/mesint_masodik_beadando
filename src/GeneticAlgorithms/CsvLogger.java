package GeneticAlgorithms;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;


public class CsvLogger {

	//CSV sor kiírása.
	//filename  a cél CSV fájl neve
	//header    a fejlécsor (csak új fájl esetén íródik ki)
	//row       az aktuális futás adatait tartalmazó sor
    public static synchronized void log(String filename, String header, String row) {

        File file = new File(filename);
        boolean newFile = !file.exists();   // true, ha most jön létre a fájl

        try (FileWriter fw = new FileWriter(file, true);  // append = true
             PrintWriter pw = new PrintWriter(fw)) {

            // Ha új fájl, akkor először a fejlécet írjuk ki
            if (newFile) {
                pw.println(header);
            }

            // Az aktuális futás sorának kiírása
            pw.println(row);

        } catch (IOException e) {
            System.err.println("CSV írási hiba (" + filename + "): " + e.getMessage());
        }
    }

}
