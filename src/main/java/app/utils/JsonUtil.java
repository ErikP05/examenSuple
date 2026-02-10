package app.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Utilidad para manejar serializacion/deserializacion JSON.
 */
public class JsonUtil {
    private static final Gson epGson = new GsonBuilder().setPrettyPrinting().create();
    private static final String epDataDir = "src/main/resources/data";

    static {
        // Crear directorio de datos si no existe
        try {
            Files.createDirectories(Paths.get(epDataDir));
        } catch (IOException e) {
            System.err.println("Error creando directorio de datos: " + e.getMessage());
        }
    }

    /**
     * Lee una lista de objetos desde un archivo JSON.
     */
    public static <T> List<T> epReadList(String epFilename, Class<T> epType) {
        Path epPath = Paths.get(epDataDir, epFilename);

        try {
            if (Files.exists(epPath)) {
                String epContent = new String(Files.readAllBytes(epPath));
                if (epContent.trim().isEmpty()) {
                    return new ArrayList<>();
                }
                Type epListType = TypeToken.getParameterized(List.class, epType).getType();
                List<T> epList = epGson.fromJson(epContent, epListType);
                return epList != null ? epList : new ArrayList<>();
            }
        } catch (IOException e) {
            System.err.println("Error leyendo archivo " + epFilename + ": " + e.getMessage());
        }
        return new ArrayList<>();
    }

    /**
     * Escribe una lista de objetos en un archivo JSON.
     */
    public static <T> void epWriteList(String epFilename, List<T> epList) {
        Path epPath = Paths.get(epDataDir, epFilename);

        try {
            String epJson = epGson.toJson(epList);
            Files.write(epPath, epJson.getBytes());
        } catch (IOException e) {
            System.err.println("Error escribiendo archivo " + epFilename + ": " + e.getMessage());
        }
    }

    /**
     * Lee un objeto desde un archivo JSON.
     */
    public static <T> T epReadObject(String epFilename, Class<T> epType) {
        Path epPath = Paths.get(epDataDir, epFilename);

        try {
            if (Files.exists(epPath)) {
                String epContent = new String(Files.readAllBytes(epPath));
                if (epContent.trim().isEmpty()) {
                    return null;
                }
                return epGson.fromJson(epContent, epType);
            }
        } catch (IOException e) {
            System.err.println("Error leyendo archivo " + epFilename + ": " + e.getMessage());
        }
        return null;
    }

    /**
     * Escribe un objeto en un archivo JSON.
     */
    public static <T> void epWriteObject(String epFilename, T epObject) {
        Path epPath = Paths.get(epDataDir, epFilename);

        try {
            String epJson = epGson.toJson(epObject);
            Files.write(epPath, epJson.getBytes());
        } catch (IOException e) {
            System.err.println("Error escribiendo archivo " + epFilename + ": " + e.getMessage());
        }
    }
}
