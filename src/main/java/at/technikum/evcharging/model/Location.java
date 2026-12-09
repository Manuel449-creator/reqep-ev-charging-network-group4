package at.technikum.evcharging.model;

import java.util.ArrayList;
import java.util.List;

/** A Location (charging station) with its Charging Points. */
public class Location {
    private final String name;
    private final List<ChargingPoint> chargingPoints = new ArrayList<>();

    Location(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public ChargingPoint addChargingPoint(String id, ChargingMode mode) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("A Charging Point needs an identifier");
        }
        if (mode == null) {
            throw new IllegalArgumentException("A Charging Point needs a Charging Mode");
        }
        if (findChargingPoint(id) != null) {
            throw new IllegalArgumentException("Charging Point " + id.strip() + " already exists at " + name);
        }
        ChargingPoint point = new ChargingPoint(id.strip(), mode, this);
        chargingPoints.add(point);
        return point;
    }

    public ChargingPoint getChargingPoint(String id) {
        ChargingPoint point = findChargingPoint(id);
        if (point == null) {
            throw new IllegalArgumentException("Unknown Charging Point: " + id);
        }
        return point;
    }

    public List<ChargingPoint> getChargingPoints() {
        return List.copyOf(chargingPoints);
    }

    private ChargingPoint findChargingPoint(String id) {
        for (ChargingPoint point : chargingPoints) {
            if (point.getId().equalsIgnoreCase(id.strip())) {
                return point;
            }
        }
        return null;
    }
}
