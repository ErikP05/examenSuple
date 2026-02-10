package app.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/**
 * Modelo que representa un Biologo (EPBiologo segun UML).
 * //Refactorización: Renombrado a EPBiologo y eliminación de años de
 * experiencia.
 */
public class EPBiologo implements Serializable {
    private static final long serialVersionUID = 1L;

    @SerializedName("id")
    private String epCedula; // Uso cedula en lugar de ID segun UML

    @SerializedName("nombre")
    private String epNombre;

    @SerializedName("especialidad")
    private String epEspecialidad;

    @SerializedName("email")
    private String epEmail;

    @SerializedName("activo")
    private boolean epActivo;

    // Constructor vacío para Gson
    public EPBiologo() {
        this.epActivo = true;
    }

    // Constructor con parametros
    public EPBiologo(String epCedula, String epNombre, String epEspecialidad, String epEmail) {
        this.epCedula = epCedula;
        this.epNombre = epNombre;
        this.epEspecialidad = epEspecialidad;
        this.epEmail = epEmail;
        this.epActivo = true;
    }

    // Getters y Setters
    public String epGetCedula() {
        return epCedula;
    }

    public void epSetCedula(String epCedula) {
        this.epCedula = epCedula;
    }

    // Alias para compatibilidad parcial si es necesario
    public String epGetId() {
        return epCedula;
    }

    public void epSetId(String epId) {
        this.epCedula = epId;
    }

    public String epGetNombre() {
        return epNombre;
    }

    public void epSetNombre(String epNombre) {
        this.epNombre = epNombre;
    }

    public String epGetEspecialidad() {
        return epEspecialidad;
    }

    public void epSetEspecialidad(String epEspecialidad) {
        this.epEspecialidad = epEspecialidad;
    }

    public String epGetEmail() {
        return epEmail;
    }

    public void epSetEmail(String epEmail) {
        this.epEmail = epEmail;
    }

    public boolean epIsActivo() {
        return epActivo;
    }

    public void epSetActivo(boolean epActivo) {
        this.epActivo = epActivo;
    }

    /**
     * Autenticacion simulada segun UML.
     */
    public boolean epAutenticarConCedula(String epCedula) {
        return this.epCedula != null && this.epCedula.equals(epCedula);
    }

    @Override
    public String toString() {
        return "EPBiologo{" +
                "epCedula='" + epCedula + '\'' +
                ", epNombre='" + epNombre + '\'' +
                ", epEspecialidad='" + epEspecialidad + '\'' +
                ", epEmail='" + epEmail + '\'' +
                ", epActivo=" + epActivo +
                '}';
    }
}
