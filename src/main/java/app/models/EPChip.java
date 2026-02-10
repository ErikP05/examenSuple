package app.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/**
 * Clase de apoyo EPChip segun UML.
 */
public class EPChip implements Serializable {
    private static final long serialVersionUID = 1L;

    @SerializedName("epChip")
    private int epChip;

    @SerializedName("xx")
    private boolean epXx;

    public EPChip() {
    }

    public EPChip(int epChip, boolean epXx) {
        this.epChip = epChip;
        this.epXx = epXx;
    }

    public int epGetEpChip() {
        return epChip;
    }

    public void epSetEpChip(int epChip) {
        this.epChip = epChip;
    }

    public boolean epIsXx() {
        return epXx;
    }

    public void epSetXx(boolean epXx) {
        this.epXx = epXx;
    }
}
