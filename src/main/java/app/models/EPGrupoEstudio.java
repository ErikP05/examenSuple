package app.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que gestiona el grupo de estudio (UML: GrupoEstudio).
 * //Refactorización: Validacion de tamaño exacto de 5.
 */
public class EPGrupoEstudio implements Serializable {
    private static final long serialVersionUID = 1L;

    @SerializedName("animales")
    private List<EPAnimal> epAnimales;

    public EPGrupoEstudio() {
        this.epAnimales = new ArrayList<>();
    }

    public List<EPAnimal> epGetAnimales() {
        return epAnimales;
    }

    public void epSetAnimales(List<EPAnimal> epAnimales) {
        if (epAnimales.size() > 5) {
            throw new IllegalArgumentException("El grupo de estudio no puede tener mas de 5 animales.");
        }
        this.epAnimales = epAnimales;
    }

    /**
     * Segun UML: agregarAnimal(EPAnimal) : void
     */
    public void epAgregarAnimal(EPAnimal epAnimal) {
        if (epAnimales.size() >= 5) {
            throw new IllegalStateException("El grupo de estudio ya esta completo (5 animales).");
        }
        epAnimales.add(epAnimal);
    }

    public void epValidarGrupo() {
        if (epAnimales.size() != 5) {
            throw new IllegalStateException("El grupo de estudio debe tener exactamente 5 animales.");
        }
    }
}
