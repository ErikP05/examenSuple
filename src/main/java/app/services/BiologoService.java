package app.services;

import app.models.Biologo;
import app.repositories.BiologoRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Servicio de lógica de negocio para Biólogos.
 */
public class BiologoService {
    private final BiologoRepository repository;

    public BiologoService() {
        this.repository = new BiologoRepository();
    }

    /**
     * Obtiene todos los biólogos activos.
     */
    public List<Biologo> obtenerTodosBiologos() {
        return repository.findAll();
    }

    /**
     * Obtiene un biólogo por ID.
     */
    public Optional<Biologo> obtenerBiologoPorId(String id) {
        return repository.findById(id);
    }

    /**
     * Crea un nuevo biólogo.
     */
    public Biologo crearBiologo(String nombre, String especialidad, String email, int yearsExperience) {
        Biologo biologo = new Biologo(
                UUID.randomUUID().toString(),
                nombre,
                especialidad,
                email,
                yearsExperience
        );
        repository.save(biologo);
        return biologo;
    }

    /**
     * Actualiza un biólogo existente.
     */
    public void actualizarBiologo(Biologo biologo) {
        if (repository.exists(biologo.getId())) {
            repository.update(biologo);
        } else {
            throw new IllegalArgumentException("Biólogo no encontrado: " + biologo.getId());
        }
    }

    /**
     * Elimina un biólogo.
     */
    public void eliminarBiologo(String id) {
        if (repository.exists(id)) {
            repository.delete(id);
        } else {
            throw new IllegalArgumentException("Biólogo no encontrado: " + id);
        }
    }

    /**
     * Obtiene el número total de biólogos.
     */
    public int obtenerTotalBiologos() {
        return obtenerTodosBiologos().size();
    }

    /**
     * Obtiene biólogos por especialidad.
     */
    public List<Biologo> obtenerBiologosPorEspecialidad(String especialidad) {
        return obtenerTodosBiologos().stream()
                .filter(b -> b.getEspecialidad().equalsIgnoreCase(especialidad))
                .toList();
    }
}
