package com.parkinglot.models;


import com.parkinglot.enums.SpotType;
import java.util.EnumMap;
import java.util.List;

public class DisplayPanel {

    private final String panelId;
    private EnumMap<SpotType, Integer> freeSpotCount = new EnumMap<>(SpotType.class);

    public DisplayPanel(String panelId) {
        this.panelId = panelId;
    }

    // Called after any park/unpark action on this floor
    public void update(List<ParkingSpot> spots) {
        freeSpotCount.clear();

        for (ParkingSpot spot : spots) {
            if (!spot.isOccupied()) {
                freeSpotCount.put(
                        spot.getSpotType(),
                        freeSpotCount.getOrDefault(spot.getSpotType(), 0) + 1
                );
            }
        }
    }

    public void show() {
        System.out.println("=== DISPLAY PANEL: " + panelId + " ===");
        for (SpotType type : freeSpotCount.keySet()) {
            System.out.println(type + ": " + freeSpotCount.get(type));
        }
        System.out.println("=======================================");
    }
}

