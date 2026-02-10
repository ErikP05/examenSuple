package app.models;

import com.google.gson.annotations.SerializedName;

/**
 * Clase concreta que representa un Perro Pilatuña (UML: EPPerroPilatuña).
 */
public class EPPerroPilatuña extends EPPerro {
    private static final long serialVersionUID = 1L;

    @SerializedName("epChip")
    private EPChip epChipObj;

    @SerializedName("epGen")
    private EPGen epGenObj;

    @SerializedName("integraArma")
    private int epIntegraArma;

    @SerializedName("integraEntrenamiento")
    private int epIntegraEntrenamiento;

    public EPPerroPilatuña() {
        super();
        this.epIntegraArma = 0;
        this.epIntegraEntrenamiento = 0;
    }

    public EPPerroPilatuña(String epId, String epNombre, String epSexo) {
        super(epId, epNombre, epSexo);
        this.epIntegraArma = 0;
        this.epIntegraEntrenamiento = 0;
    }

    public int epGetIntegraArma() {
        return epIntegraArma;
    }

    public void epSetIntegraArma(int epIntegraArma) {
        this.epIntegraArma = epIntegraArma;
    }

    public int epGetIntegraEntrenamiento() {
        return epIntegraEntrenamiento;
    }

    public void epSetIntegraEntrenamiento(int epIntegraEntrenamiento) {
        this.epIntegraEntrenamiento = epIntegraEntrenamiento;
    }

    public void epEntrenar() {
        this.epIntegraEntrenamiento++;
    }

    public EPChip epGetEpChip() {
        return epChipObj;
    }

    public void epSetEpChip(EPChip epChipObj) {
        this.epChipObj = epChipObj;
    }

    public EPGen epGetEpGen() {
        return epGenObj;
    }

    public void epSetEpGen(EPGen epGenObj) {
        this.epGenObj = epGenObj;
    }

    /**
     * Segun UML: determinarGenero() : String
     */
    public String epDeterminarGenero() {
        return this.epSexo;
    }

    @Override
    public void epShow() {
        System.out.println("EPPerroPilatuña: " + epNombre + " [" + epSexo + "] CI: 1752290591");
    }
}
