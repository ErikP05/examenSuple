package app.services;

import app.models.AnimalMutado;
import app.repositories.AnimalMutadoRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Servicio de lógica de negocio para Animales Mutados.
 */
public class AnimalMutadoService {
    private final AnimalMutadoRepository repository;

    public AnimalMutadoService() {
        this.repository = new AnimalMutadoRepository();
    }

    /**
     * Obtiene todos los animales mutados.
     */
    public List<AnimalMutado> obtenerTodosAnimales() {
        return repository.findAll();
    }

    /**
     * Obtiene un animal mutado por ID.
     */
    public Optional<AnimalMutado> obtenerAnimalPorId(String id) {
        return repository.findById(id);
    }

    /**
     * Obtiene animales asignados a un biólogo.
     */
    public List<AnimalMutado> obtenerAnimalesPorBiologo(String biologoId) {
        return repository.findByBiologo(biologoId);
    }

    /**
     * Crea un nuevo animal mutado.
     */
    public AnimalMutado crearAnimal(String nombre, String especieOriginal, String mutacionADN,
                                     int tasaMortalidad, String biologoAsignado) {
        AnimalMutado animal = new AnimalMutado(
                UUID.randomUUID().toString(),
                nombre,
                especieOriginal,
                mutacionADN,
                tasaMortalidad,
                biologoAsignado
        );
        repository.save(animal);
        return animal;
    }

    /**
     * Actualiza un animal mutado existente.
     */
    public void actualizarAnimal(AnimalMutado animal) {
        if (repository.exists(animal.getId())) {
            repository.update(animal);
        } else {
            throw new IllegalArgumentException("Animal no encontrado: " + animal.getId());
        }
    }

    /**
     * Elimina un animal mutado.
     */
    public void eliminarAnimal(String id) {
        if (repository.exists(id)) {
            repository.delete(id);
        } else {
            throw new IllegalArgumentException("Animal no encontrado: " + id);
        }
    }

    /**
     * Obtiene el número total de animales.
     */
    public int obtenerTotalAnimales() {
        return obtenerTodosAnimales().size();
    }

    /**
     * Obtiene animales en experimentación.
     */
    public List<AnimalMutado> obtenerAnimalesEnExperimento() {
        return obtenerTodosAnimales().stream()
                .filter(AnimalMutado::isEnExperimento)
                .toList();
    }

    /**
     * Inicia un experimento con un animal.
     */
    public void iniciarExperimento(String animalId) {
        Optional<AnimalMutado> animal = obtenerAnimalPorId(animalId);
        if (animal.isPresent()) {
            AnimalMutado a = animal.get();
            a.setEnExperimento(true);
            a.setEstado("en_experimento");
            actualizarAnimal(a);
        }
    }

    /**
     * Finaliza un experimento con un animal.
     */
    public void finalizarExperimento(String animalId) {
        Optional<AnimalMutado> animal = obtenerAnimalPorId(animalId);
        if (animal.isPresent()) {
            AnimalMutado a = animal.get();
            a.setEnExperimento(false);
            a.setEstado("completado");
            actualizarAnimal(a);
        }
    }
}
