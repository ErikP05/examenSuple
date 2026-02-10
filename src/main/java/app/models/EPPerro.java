package app.models;

import com.google.gson.annotations.SerializedName;

/**
 * Clase que representa un Perro (UML: EPPerro).
 */
public class EPPerro extends EPAnimal {
    private static final long serialVersionUID = 1L;

    @SerializedName("sexo")
    protected String epSexo;

    @SerializedName("estado")
    protected String epEstado;

    public EPPerro() {
        super();
        this.epEstado = "creado";
    }

    public EPPerro(String epId, String epNombre, String epSexo) {
        super(epId, epNombre);
        this.epSexo = epSexo;
        this.epEstado = "creado";
    }

    public String epGetSexo() {
        return epSexo;
    }

    public void epSetSexo(String epSexo) {
        this.epSexo = epSexo;
    }

    public String epGetEstado() {
        return epEstado;
    }

    public void epSetEstado(String epEstado) {
        this.epEstado = epEstado;
    }

    /**
     * Segun UML: dispararMutacion(animalId) : void
     */
    public void epDispararMutacion(String epAnimalId) {
        // Implementacion delegada al servicio
    }

    @Override
    public void epShow() {
        System.out.println("Perro: " + epNombre + " [" + epSexo + "]");
    }
}
