package app.repositories;

import app.models.EPPerroPilatuña;
import app.utils.JsonUtil;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio para gestionar la persistencia de Perros Pilatuña (Animales
 * Mutados).
 * //Refactorización: Uso de EPPerroPilatuña.
 */
public class AnimalMutadoRepository {
    private static final String epFilename = "animales_mutados.json";

    /**
     * Obtiene todos los perros.
     */
    public List<EPPerroPilatuña> epFindAll() {
        return JsonUtil.epReadList(epFilename, EPPerroPilatuña.class);
    }

    /**
     * Busca un perro por ID.
     */
    public Optional<EPPerroPilatuña> epFindById(String epId) {
        return epFindAll().stream()
                .filter(epA -> epA.epGetId().equals(epId))
                .findFirst();
    }

    /**
     * Guarda un nuevo perro.
     */
    public void epSave(EPPerroPilatuña epAnimal) {
        List<EPPerroPilatuña> epList = epFindAll();
        epList.add(epAnimal);
        JsonUtil.epWriteList(epFilename, epList);
    }

    /**
     * Actualiza un perro existente.
     */
    public void epUpdate(EPPerroPilatuña epAnimal) {
        List<EPPerroPilatuña> epList = epFindAll();
        epList.removeIf(epA -> epA.epGetId().equals(epAnimal.epGetId()));
        epList.add(epAnimal);
        JsonUtil.epWriteList(epFilename, epList);
    }

    /**
     * Elimina un perro por ID.
     */
    public void epDelete(String epId) {
        List<EPPerroPilatuña> epList = epFindAll();
        epList.removeIf(epA -> epA.epGetId().equals(epId));
        JsonUtil.epWriteList(epFilename, epList);
    }

    /**
     * Inicia un experimento de mutación para un animal.
     */
    public void epIniciarExperimento(String epAnimalId) {
        // Lógica para iniciar el experimento, por ejemplo, llamando a un servicio de
        // mutación
        // Por ahora, es un placeholder.
        // ejecutarMutacion(animalId); // Descomentar y definir 'ejecutarMutacion' si es
        // necesario
        System.out.println("Iniciando experimento para el animal con ID: " + epAnimalId);
    }

    /**
     * Verifica si un animal existe.
     */
    public boolean epExists(String epId) {
        return epFindAll().stream()
                .anyMatch(epA -> epA.epGetId().equals(epId));
    }

    /**
     * Elimina todos los animales.
     */
    public void epDeleteAll() {
        JsonUtil.epWriteList(epFilename, java.util.Collections.emptyList());
    }
}
