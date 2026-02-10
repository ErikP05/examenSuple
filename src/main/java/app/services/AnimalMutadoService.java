package app.services;

import app.models.*;
import app.repositories.AnimalMutadoRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Servicio de logica de negocio para Animales Mutados (Perros Pilatuña).
 * //Refactorización: Solo perros, inicialización obligatoria de 5, reglas
 * automáticas.
 */
public class AnimalMutadoService {
    private final AnimalMutadoRepository epRepository;
    private final app.repositories.MunicionRepository epMunicionRepository;
    private final EPGrupoEstudio epGrupoEstudio;

    public AnimalMutadoService() {
        this.epRepository = new AnimalMutadoRepository();
        this.epMunicionRepository = new app.repositories.MunicionRepository();
        this.epGrupoEstudio = new EPGrupoEstudio();
        epInicializarGrupoEstudio();
    }

    private void epInicializarGrupoEstudio() {
        // Obtenemos los animales actuales del repositorio
        List<EPPerroPilatuña> epActuales = (List) epRepository.epFindAll();

        if (epActuales.size() != 5) {
            epRepository.epDeleteAll();
            // Nombres de perros segun requerimientos (5 perros)
            String[] epNombres = { "Perro A", "Perro B", "Perro C", "Perro D", "Perro E" };
            for (String epNombre : epNombres) {
                epCrearPerroInterno(epNombre);
            }
        }
    }

    private void epCrearPerroInterno(String epNombre) {
        // REGLAS AUTOMATICAS (Erik Pilatuña, 1752290591)

        // 1. Cédula 1752290591 (impar) -> MACHO
        String epSexo = "MACHO";

        // 2. Nombre Erik (termina en consonante) -> CON extremidad
        // 3. Primer dígito CI (1) impar -> DOS armas
        // 4. Nombre Erik (termina cons) -> DOS entrenamientos

        EPPerroPilatuña epPerro = new EPPerroPilatuña(UUID.randomUUID().toString(), epNombre, epSexo);
        epPerro.epSetApellidoVocal("Vocal"); // Placeholder
        epPerro.epSetApellidoConsonante("Consonante"); // Placeholder
        epPerro.epSetIntegraExtremidad(1); // 1 = CON extremidad
        epPerro.epSetIntegraArma(2); // CI empieza con 1 (impar)
        epPerro.epSetIntegraEntrenamiento(2); // Termina en consonante

        // Atributos de apoyo
        epPerro.epSetEpChip(new EPChip(1, true));
        epPerro.epSetEpGen(new EPGen(0, 0));

        epRepository.epSave(epPerro);
    }

    public List<EPPerroPilatuña> epObtenerTodosAnimales() {
        return (List) epRepository.epFindAll();
    }

    public Optional<EPPerroPilatuña> epObtenerAnimalPorId(String epId) {
        return (Optional) epRepository.epFindById(epId);
    }

    public EPPerroPilatuña epCrearAnimal(String epNombre, String epEspecieOriginal, String epMutacionADN,
            int epTasaMortalidad, String epBiologoAsignado) {
        throw new UnsupportedOperationException("No se permite creacion manual fuera del grupo de estudio.");
    }

    public void epActualizarAnimal(EPPerroPilatuña epAnimal) {
        epRepository.epUpdate(epAnimal);
    }

    public void epEliminarAnimal(String epId) {
        throw new UnsupportedOperationException("No se permite eliminar animales del grupo de estudio.");
    }

    public int epObtenerTotalAnimales() {
        return epObtenerTodosAnimales().size();
    }

    public List<EPPerroPilatuña> epObtenerAnimalesEnExperimento() {
        return epObtenerTodosAnimales().stream()
                .filter(epA -> "en_experimento".equals(epA.epGetEstado()) || "mutado_exito".equals(epA.epGetEstado()))
                .toList();
    }

    public void epEjecutarMutacion(String epAnimalId) {
        Optional<EPPerroPilatuña> epOptionalAnimal = epObtenerAnimalPorId(epAnimalId);
        if (epOptionalAnimal.isPresent()) {
            EPPerroPilatuña epAnimal = epOptionalAnimal.get();

            String epAmmo = epMunicionRepository.epGetNextAmmo();

            if (epAmmo != null) {
                String epMsg = "EPPerro disparó Arma(s) con " + epAmmo;
                app.utils.CMD.epLog("GOOD", epMsg);
                epAnimal.epSetEstado("mutado_exito");
            } else {
                app.utils.CMD.epLog("ERROR", "No hay municion para " + epAnimal.epGetNombre());
                epAnimal.epSetEstado("error_municion");
                throw new RuntimeException("No hay municiones disponibles");
            }
            epActualizarAnimal(epAnimal);
        }
    }

    public void epEntrenarPerro(String epAnimalId) {
        Optional<EPPerroPilatuña> epOptionalAnimal = epObtenerAnimalPorId(epAnimalId);
        if (epOptionalAnimal.isPresent()) {
            EPPerroPilatuña epAnimal = epOptionalAnimal.get();
            epAnimal.epEntrenar();
            String epMsg = "EPPerro entrenado. Nivel: " + epAnimal.epGetIntegraEntrenamiento();
            app.utils.CMD.epLog("GOOD", epMsg);
            epActualizarAnimal(epAnimal);
        }
    }

    public void epIniciarExperimento(String epAnimalId) {
        epEjecutarMutacion(epAnimalId);
    }
}
