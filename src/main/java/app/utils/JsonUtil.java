package app.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Utilidad para manejar serialización/deserialización JSON.
 */
public class JsonUtil {
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private static final String DATA_DIR = "src/main/resources/data";

    static {
        // Crear directorio de datos si no existe
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
        } catch (IOException e) {
            System.err.println("Error creando directorio de datos: " + e.getMessage());
        }
    }

    /**
     * Lee una lista de objetos desde un archivo JSON.
     */
    public static <T> List<T> readList(String filename, Class<T> type) {
        Path path = Paths.get(DATA_DIR, filename);
        
        try {
            if (Files.exists(path)) {
                String content = new String(Files.readAllBytes(path));
                if (content.trim().isEmpty()) {
                    return new ArrayList<>();
                }
                T[] array = gson.fromJson(content, java.lang.reflect.Array.newInstance(type, 0).getClass());
                List<T> list = new ArrayList<>();
                if (array != null) {
                    for (T item : array) {
                        list.add(item);
                    }
                }
                return list;
            }
        } catch (IOException e) {
            System.err.println("Error leyendo archivo " + filename + ": " + e.getMessage());
        }
        return new ArrayList<>();
    }

    /**
     * Escribe una lista de objetos en un archivo JSON.
     */
    public static <T> void writeList(String filename, List<T> list) {
        Path path = Paths.get(DATA_DIR, filename);
        
        try {
            String json = gson.toJson(list);
            Files.write(path, json.getBytes());
        } catch (IOException e) {
            System.err.println("Error escribiendo archivo " + filename + ": " + e.getMessage());
        }
    }

    /**
     * Lee un objeto desde un archivo JSON.
     */
    public static <T> T readObject(String filename, Class<T> type) {
        Path path = Paths.get(DATA_DIR, filename);
        
        try {
            if (Files.exists(path)) {
                String content = new String(Files.readAllBytes(path));
                if (content.trim().isEmpty()) {
                    return null;
                }
                return gson.fromJson(content, type);
            }
        } catch (IOException e) {
            System.err.println("Error leyendo archivo " + filename + ": " + e.getMessage());
        }
        return null;
    }

    /**
     * Escribe un objeto en un archivo JSON.
     */
    public static <T> void writeObject(String filename, T object) {
        Path path = Paths.get(DATA_DIR, filename);
        
        try {
            String json = gson.toJson(object);
            Files.write(path, json.getBytes());
        } catch (IOException e) {
            System.err.println("Error escribiendo archivo " + filename + ": " + e.getMessage());
        }
    }
}
