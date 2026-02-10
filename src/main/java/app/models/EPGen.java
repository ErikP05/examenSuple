package app.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/**
 * Clase de apoyo EPGen segun UML.
 */
public class EPGen implements Serializable {
    private static final long serialVersionUID = 1L;

    @SerializedName("x")
    private int epX;

    @SerializedName("y")
    private int epY;

    public EPGen() {
    }

    public EPGen(int epX, int epY) {
        this.epX = epX;
        this.epY = epY;
    }

    public int epGetX() {
        return epX;
    }

    public void epSetX(int epX) {
        this.epX = epX;
    }

    public int epGetY() {
        return epY;
    }

    public void epSetY(int epY) {
        this.epY = epY;
    }
}
