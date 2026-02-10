package app.repositories;

import app.models.EPBiologo;
import app.utils.JsonUtil;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio para gestionar la persistencia de Biologos.
 * //Refactorización: Uso de EPBiologo y cedula como ID.
 */
public class BiologoRepository {
    private static final String epFilename = "biologos.json";

    /**
     * Obtiene todos los biologos.
     */
    public List<EPBiologo> epFindAll() {
        return JsonUtil.epReadList(epFilename, EPBiologo.class);
    }

    /**
     * Busca un biologo por cedula.
     */
    public Optional<EPBiologo> epFindById(String epCedula) {
        if (epCedula == null)
            return Optional.empty();
        return epFindAll().stream()
                .filter(epB -> epB.epGetCedula() != null && epB.epGetCedula().equals(epCedula))
                .findFirst();
    }

    /**
     * Guarda un nuevo biologo.
     */
    public void epSave(EPBiologo epBiologo) {
        List<EPBiologo> epList = epFindAll();
        epList.add(epBiologo);
        JsonUtil.epWriteList(epFilename, epList);
    }

    /**
     * Actualiza un biologo existente.
     */
    public void epUpdate(EPBiologo epBiologo) {
        if (epBiologo == null || epBiologo.epGetCedula() == null)
            return;
        List<EPBiologo> epList = epFindAll();
        epList.removeIf(epB -> epB.epGetCedula() != null && epB.epGetCedula().equals(epBiologo.epGetCedula()));
        epList.add(epBiologo);
        JsonUtil.epWriteList(epFilename, epList);
    }

    /**
     * Elimina un biologo por cedula.
     */
    public void epDelete(String epCedula) {
        if (epCedula == null)
            return;
        List<EPBiologo> epList = epFindAll();
        epList.removeIf(epB -> epB.epGetCedula() != null && epB.epGetCedula().equals(epCedula));
        JsonUtil.epWriteList(epFilename, epList);
    }

    /**
     * Verifica si un biologo existe.
     */
    public boolean epExists(String epCedula) {
        return epFindAll().stream()
                .anyMatch(epB -> epB.epGetCedula().equals(epCedula));
    }
}
