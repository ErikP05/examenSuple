package app.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.File;

public class CMD {
    private static final String epTracerFile = "storage/DataFiles/MutaGenoTracer.txt";

    public static void epLog(String epType, String epMessage) {
        String epFormattedMessage = String.format("%s: %s", epType, epMessage);
        System.out.println(epFormattedMessage);

        try {
            File epFile = new File(epTracerFile);
            epFile.getParentFile().mkdirs(); // Ensure directory exists

            try (FileWriter epFw = new FileWriter(epFile, true);
                    PrintWriter epPw = new PrintWriter(epFw)) {
                epPw.println(epFormattedMessage);
            }
        } catch (IOException e) {
            System.err.println("Error writing to tracer file: " + e.getMessage());
        }
    }
}
