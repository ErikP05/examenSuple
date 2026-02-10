package app.repositories;

import app.models.Biologo;
import app.utils.JsonUtil;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio para gestionar la persistencia de Biólogos.
 */
public class BiologoRepository {
    private static final String FILENAME = "biologos.json";

    /**
     * Obtiene todos los biólogos.
     */
    public List<Biologo> findAll() {
        return JsonUtil.readList(FILENAME, Biologo.class);
    }

    /**
     * Busca un biólogo por ID.
     */
    public Optional<Biologo> findById(String id) {
        return findAll().stream()
                .filter(b -> b.getId().equals(id))
                .findFirst();
    }

    /**
     * Guarda un nuevo biólogo.
     */
    public void save(Biologo biologo) {
        List<Biologo> list = findAll();
        list.add(biologo);
        JsonUtil.writeList(FILENAME, list);
    }

    /**
     * Actualiza un biólogo existente.
     */
    public void update(Biologo biologo) {
        List<Biologo> list = findAll();
        list.removeIf(b -> b.getId().equals(biologo.getId()));
        list.add(biologo);
        JsonUtil.writeList(FILENAME, list);
    }

    /**
     * Elimina un biólogo por ID.
     */
    public void delete(String id) {
        List<Biologo> list = findAll();
        list.removeIf(b -> b.getId().equals(id));
        JsonUtil.writeList(FILENAME, list);
    }

    /**
     * Verifica si un biólogo existe.
     */
    public boolean exists(String id) {
        return findAll().stream()
                .anyMatch(b -> b.getId().equals(id));
    }
}
