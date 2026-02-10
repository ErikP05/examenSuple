package app.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/**
 * Clase base abstracta para animales (UML: EPAnimal).
 */
public abstract class EPAnimal implements Serializable {
    private static final long serialVersionUID = 1L;

    @SerializedName("id")
    protected String epId; // ID unico para persistencia

    @SerializedName("nombre")
    protected String epNombre;

    @SerializedName("apellidoVocal")
    protected String epApellidoVocal;

    @SerializedName("apellidoConsonante")
    protected String epApellidoConsonante;

    @SerializedName("integraExtremidad")
    protected int epIntegraExtremidad; // Segun UML: int (0 o 1 / cantidad)

    public EPAnimal() {
    }

    public EPAnimal(String epId, String epNombre) {
        this.epId = epId;
        this.epNombre = epNombre;
    }

    // Getters y Setters
    public String epGetId() {
        return epId;
    }

    public void epSetId(String epId) {
        this.epId = epId;
    }

    public String epGetNombre() {
        return epNombre;
    }

    public void epSetNombre(String epNombre) {
        this.epNombre = epNombre;
    }

    public String epGetApellidoVocal() {
        return epApellidoVocal;
    }

    public void epSetApellidoVocal(String epApellidoVocal) {
        this.epApellidoVocal = epApellidoVocal;
    }

    public String epGetApellidoConsonante() {
        return epApellidoConsonante;
    }

    public void epSetApellidoConsonante(String epApellidoConsonante) {
        this.epApellidoConsonante = epApellidoConsonante;
    }

    public int epGetIntegraExtremidad() {
        return epIntegraExtremidad;
    }

    public void epSetIntegraExtremidad(int epIntegraExtremidad) {
        this.epIntegraExtremidad = epIntegraExtremidad;
    }

    public abstract void epShow();
}
