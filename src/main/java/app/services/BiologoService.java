package app.services;

import app.models.EPBiologo;
import app.repositories.BiologoRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Servicio de logica de negocio para Biologos.
 * //Refactorización: Uso de EPBiologo y eliminación de años de experiencia.
 */
public class BiologoService {
    private final BiologoRepository epRepository;

    public BiologoService() {
        this.epRepository = new BiologoRepository();
    }

    /**
     * Obtiene todos los biologos activos.
     */
    public List<EPBiologo> epObtenerTodosBiologos() {
        return epRepository.epFindAll();
    }

    /**
     * Obtiene un biologo por ID.
     */
    public Optional<EPBiologo> epObtenerBiologoPorId(String epCedula) {
        return epRepository.epFindById(epCedula);
    }

    /**
     * Crea un nuevo biologo.
     */
    public EPBiologo epCrearBiologo(String epNombre, String epEspecialidad, String epEmail, int epYearsExperience) {
        // epYearsExperience se ignora en el modelo EPBiologo
        EPBiologo epBiologo = new EPBiologo(
                UUID.randomUUID().toString(), // Generamos una cedula/ID unico
                epNombre,
                epEspecialidad,
                epEmail);
        epRepository.epSave(epBiologo);
        return epBiologo;
    }

    /**
     * Actualiza un biologo existente.
     */
    public void epActualizarBiologo(EPBiologo epBiologo) {
        if (epRepository.epExists(epBiologo.epGetCedula())) {
            epRepository.epUpdate(epBiologo);
        } else {
            throw new IllegalArgumentException("Biologo no encontrado: " + epBiologo.epGetCedula());
        }
    }

    /**
     * Elimina un biologo.
     */
    public void epEliminarBiologo(String epCedula) {
        if (this.epExists(epCedula)) {
            epRepository.epDelete(epCedula);
        } else {
            throw new IllegalArgumentException("Biologo no encontrado: " + epCedula);
        }
    }

    /**
     * Verifica si un biologo existe.
     */
    public boolean epExists(String epCedula) {
        if (epCedula == null)
            return false;
        return epObtenerTodosBiologos().stream()
                .anyMatch(epB -> epB.epGetCedula() != null && epB.epGetCedula().equals(epCedula));
    }

    /**
     * Obtiene el numero total de biologos.
     */
    public int epObtenerTotalBiologos() {
        return epObtenerTodosBiologos().size();
    }

    /**
     * Obtiene biologos por especialidad.
     */
    public List<EPBiologo> epObtenerBiologosPorEspecialidad(String epEspecialidad) {
        return epObtenerTodosBiologos().stream()
                .filter(epB -> epB.epGetEspecialidad().equalsIgnoreCase(epEspecialidad))
                .toList();
    }
}