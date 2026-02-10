package app.models;

import java.io.Serializable;

/**
 * Modelo que representa un Biólogo.
 */
public class Biologo implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String nombre;
    private String especialidad;
    private String email;
    private int yearsExperience;
    private boolean activo;

    // Constructor vacío para Gson
    public Biologo() {
        this.activo = true;
    }

    // Constructor con parámetros
    public Biologo(String id, String nombre, String especialidad, String email, int yearsExperience) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.email = email;
        this.yearsExperience = yearsExperience;
        this.activo = true;
    }

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getYearsExperience() { return yearsExperience; }
    public void setYearsExperience(int yearsExperience) { this.yearsExperience = yearsExperience; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return "Biologo{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", especialidad='" + especialidad + '\'' +
                ", email='" + email + '\'' +
                ", yearsExperience=" + yearsExperience +
                ", activo=" + activo +
                '}';
    }
}
