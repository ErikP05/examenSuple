package app.models;

import java.io.Serializable;

/**
 * Modelo que representa un Animal Mutado.
 */
public class AnimalMutado implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String nombre;
    private String especieOriginal;
    private String mutacionADN;
    private int tasaMortalidad;
    private String biologoAsignado;
    private boolean enExperimento;
    private String estado;

    // Constructor vacío para Gson
    public AnimalMutado() {
        this.enExperimento = false;
        this.estado = "creado";
    }

    // Constructor con parámetros
    public AnimalMutado(String id, String nombre, String especieOriginal, String mutacionADN, 
                       int tasaMortalidad, String biologoAsignado) {
        this.id = id;
        this.nombre = nombre;
        this.especieOriginal = especieOriginal;
        this.mutacionADN = mutacionADN;
        this.tasaMortalidad = tasaMortalidad;
        this.biologoAsignado = biologoAsignado;
        this.enExperimento = false;
        this.estado = "creado";
    }

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecieOriginal() { return especieOriginal; }
    public void setEspecieOriginal(String especieOriginal) { this.especieOriginal = especieOriginal; }

    public String getMutacionADN() { return mutacionADN; }
    public void setMutacionADN(String mutacionADN) { this.mutacionADN = mutacionADN; }

    public int getTasaMortalidad() { return tasaMortalidad; }
    public void setTasaMortalidad(int tasaMortalidad) { this.tasaMortalidad = tasaMortalidad; }

    public String getBiolocoAsignado() { return biologoAsignado; }
    public void setBiolocoAsignado(String biologoAsignado) { this.biologoAsignado = biologoAsignado; }

    public boolean isEnExperimento() { return enExperimento; }
    public void setEnExperimento(boolean enExperimento) { this.enExperimento = enExperimento; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "AnimalMutado{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", especieOriginal='" + especieOriginal + '\'' +
                ", mutacionADN='" + mutacionADN + '\'' +
                ", tasaMortalidad=" + tasaMortalidad +
                ", biologoAsignado='" + biologoAsignado + '\'' +
                ", enExperimento=" + enExperimento +
                ", estado='" + estado + '\'' +
                '}';
    }
}
