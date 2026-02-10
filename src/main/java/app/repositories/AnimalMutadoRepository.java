package app.repositories;

import app.models.AnimalMutado;
import app.utils.JsonUtil;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio para gestionar la persistencia de Animales Mutados.
 */
public class AnimalMutadoRepository {
    private static final String FILENAME = "animales_mutados.json";

    /**
     * Obtiene todos los animales mutados.
     */
    public List<AnimalMutado> findAll() {
        return JsonUtil.readList(FILENAME, AnimalMutado.class);
    }

    /**
     * Busca un animal mutado por ID.
     */
    public Optional<AnimalMutado> findById(String id) {
        return findAll().stream()
                .filter(a -> a.getId().equals(id))
                .findFirst();
    }

    /**
     * Busca animales por biólogo asignado.
     */
    public List<AnimalMutado> findByBiologo(String biologoId) {
        return findAll().stream()
                .filter(a -> a.getBiolocoAsignado().equals(biologoId))
                .toList();
    }

    /**
     * Guarda un nuevo animal mutado.
     */
    public void save(AnimalMutado animal) {
        List<AnimalMutado> list = findAll();
        list.add(animal);
        JsonUtil.writeList(FILENAME, list);
    }

    /**
     * Actualiza un animal mutado existente.
     */
    public void update(AnimalMutado animal) {
        List<AnimalMutado> list = findAll();
        list.removeIf(a -> a.getId().equals(animal.getId()));
        list.add(animal);
        JsonUtil.writeList(FILENAME, list);
    }

    /**
     * Elimina un animal mutado por ID.
     */
    public void delete(String id) {
        List<AnimalMutado> list = findAll();
        list.removeIf(a -> a.getId().equals(id));
        JsonUtil.writeList(FILENAME, list);
    }

    /**
     * Verifica si un animal existe.
     */
    public boolean exists(String id) {
        return findAll().stream()
                .anyMatch(a -> a.getId().equals(id));
    }
}
