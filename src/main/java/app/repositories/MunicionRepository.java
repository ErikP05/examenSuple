package app.repositories;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.ArrayList;

public class MunicionRepository {
    private static final String epAmmoFile = "storage/DataFiles/Municiones.txt";
    private List<String> epAmmoList;
    private int epCurrentIndex;

    public MunicionRepository() {
        this.epAmmoList = new ArrayList<>();
        this.epCurrentIndex = 0;
        epLoadAmmo();
    }

    private void epLoadAmmo() {
        try {
            Path epPath = Paths.get(epAmmoFile);
            if (Files.exists(epPath)) {
                epAmmoList = Files.readAllLines(epPath);
            } else {
                System.err.println("Ammo file not found: " + epAmmoFile);
            }
        } catch (IOException e) {
            System.err.println("Error reading ammo file: " + e.getMessage());
        }
    }

    public String epGetNextAmmo() {
        if (epAmmoList != null && epCurrentIndex < epAmmoList.size()) {
            return epAmmoList.get(epCurrentIndex++);
        }
        return null;
    }

    public boolean epHasAmmo() {
        return epAmmoList != null && epCurrentIndex < epAmmoList.size();
    }
}
